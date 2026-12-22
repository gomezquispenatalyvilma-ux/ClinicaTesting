package clinica;

import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.regex.*;
import java.util.stream.Collectors;

public class App {
    private static HttpServer servidor;

    public static void main(String[] args) throws IOException {
        iniciar();
        System.out.println("Clinica en http://localhost:8090  (usuario: admin, clave: 1234)");
    }

    public static void iniciar() throws IOException {
        BaseDatos.crear();
        servidor = HttpServer.create(new InetSocketAddress(8090), 0);
        servidor.createContext("/", App::atender);
        servidor.start();
    }

    public static void detener() {
        servidor.stop(0);
    }

    private static void atender(HttpExchange x) throws IOException {
        String ruta = x.getRequestURI().getPath();
        String metodo = x.getRequestMethod();
        String cuerpo = new String(x.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);

        if (ruta.equals("/")) {
            try (InputStream in = App.class.getResourceAsStream("/index.html")) {
                responder(x, 200, "text/html", new String(in.readAllBytes(), StandardCharsets.UTF_8));
            }
        } else if (ruta.equals("/api/login") && metodo.equals("POST")) {
            boolean ok = campo(cuerpo, "usuario").equals("admin") && campo(cuerpo, "clave").equals("1234");
            json(x, ok ? 200 : 401, mensaje(ok ? "Bienvenido" : "Credenciales incorrectas"));
        } else if (ruta.equals("/api/citas") && metodo.equals("GET")) {
            json(x, 200, BaseDatos.citas().stream()
                    .map(c -> "{\"id\":" + c[0] + ",\"paciente\":\"" + c[1] + "\",\"especialidad\":\"" + c[2]
                            + "\",\"fecha\":\"" + c[3] + "\"}")
                    .collect(Collectors.joining(",", "[", "]")));
        } else if (ruta.equals("/api/citas") && metodo.equals("POST")) {
            crearCita(x, cuerpo);
        } else if (ruta.matches("/api/citas/\\d{1,9}") && metodo.equals("DELETE")) {
            int filas = BaseDatos.ejecutar("DELETE FROM citas WHERE id=?",
                    Integer.parseInt(ruta.substring(ruta.lastIndexOf('/') + 1)));
            json(x, filas > 0 ? 200 : 404, mensaje(filas > 0 ? "Cita eliminada" : "No existe"));
        } else {
            json(x, 404, mensaje("No encontrado"));
        }
    }

    private static synchronized void crearCita(HttpExchange x, String cuerpo) throws IOException {
        String paciente = campo(cuerpo, "paciente").trim();
        String especialidad = campo(cuerpo, "especialidad");
        String fecha = campo(cuerpo, "fecha");
        String error = Validador.validar(paciente, especialidad, fecha);
        if (!error.isEmpty()) {
            json(x, 400, mensaje(error));
            return;
        }
        boolean ocupado = BaseDatos.citas().stream()
                .anyMatch(c -> c[2].equals(especialidad) && c[3].equals(fecha));
        if (ocupado) {
            json(x, 409, mensaje("Horario ocupado"));
            return;
        }
        BaseDatos.ejecutar("INSERT INTO citas(paciente,especialidad,fecha) VALUES(?,?,?)",
                paciente, especialidad, fecha);
        String id = BaseDatos.citas().get(BaseDatos.citas().size() - 1)[0];
        json(x, 201, "{\"id\":" + id + ",\"mensaje\":\"Cita registrada\"}");
    }

    private static String campo(String json, String nombre) {
        Matcher m = Pattern.compile("\"" + nombre + "\"\\s*:\\s*\"([^\"\\\\]*)\"").matcher(json);
        return m.find() ? m.group(1) : "";
    }

    private static String mensaje(String texto) {
        return "{\"mensaje\":\"" + texto + "\"}";
    }

    private static void json(HttpExchange x, int codigo, String texto) throws IOException {
        responder(x, codigo, "application/json", texto);
    }

    private static void responder(HttpExchange x, int codigo, String tipo, String texto) throws IOException {
        byte[] b = texto.getBytes(StandardCharsets.UTF_8);
        x.getResponseHeaders().set("Content-Type", tipo + "; charset=utf-8");
        x.sendResponseHeaders(codigo, b.length);
        try (OutputStream o = x.getResponseBody()) {
            o.write(b);
        }
    }
}
