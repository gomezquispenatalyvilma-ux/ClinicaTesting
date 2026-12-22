package clinica;

import java.sql.*;
import java.util.*;

public class BaseDatos {
    private static final String URL = "jdbc:h2:mem:clinica;DB_CLOSE_DELAY=-1";

    public static void crear() {
        ejecutar("CREATE TABLE IF NOT EXISTS citas(id INT AUTO_INCREMENT PRIMARY KEY, "
                + "paciente VARCHAR(80), especialidad VARCHAR(30), fecha VARCHAR(10))");
    }

    public static int ejecutar(String sql, Object... datos) {
        try (Connection c = DriverManager.getConnection(URL);
             PreparedStatement p = c.prepareStatement(sql)) {
            for (int i = 0; i < datos.length; i++) p.setObject(i + 1, datos[i]);
            return p.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static List<String[]> citas() {
        List<String[]> lista = new ArrayList<>();
        try (Connection c = DriverManager.getConnection(URL);
             ResultSet r = c.createStatement().executeQuery("SELECT * FROM citas ORDER BY id")) {
            while (r.next()) lista.add(new String[]{r.getString(1), r.getString(2), r.getString(3), r.getString(4)});
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }
}
