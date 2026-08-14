package utng.tienda.conexion;

import java.sql.Connection;

public class PruebaConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            if (conexion != null) {
                System.out.println("Conexión exitosa a PostgreSQL.");
            }

        } catch (Exception e) {
            System.out.println("Error al conectar con PostgreSQL.");
            e.printStackTrace();
        }
    }
}