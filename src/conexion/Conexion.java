package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public Connection conectar() {
        Connection cn = null;

        try {
            cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/puntoventa", 
                "root", 
                ""
            );
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e);
        }

        return cn;
    }
}