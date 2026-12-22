package clinica;

import java.time.LocalDate;
import java.util.List;

public class Validador {
    public static final List<String> ESPECIALIDADES = List.of("Medicina", "Odontologia", "Pediatria");

    /** Devuelve "" si la cita es válida; si no, el mensaje de error. */
    public static String validar(String paciente, String especialidad, String fecha) {
        if (paciente == null || paciente.trim().length() < 3) return "Nombre de paciente invalido";
        if (especialidad == null || !ESPECIALIDADES.contains(especialidad)) return "Especialidad invalida";
        try {
            if (LocalDate.parse(fecha).isBefore(LocalDate.now())) return "La fecha ya paso";
        } catch (Exception e) {
            return "Fecha invalida";
        }
        return "";
    }
}
