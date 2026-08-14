package utng.tienda.dao;

import utng.tienda.conexion.ConexionBD;
import utng.tienda.modelo.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class CategoriaDAO {

    

    public boolean eliminar(int idCategoria) {

        String sql = """
                DELETE FROM categorias
                WHERE id_categoria = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCategoria);

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar la categoría.");
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(Categoria categoria) {

        String sql = """
                UPDATE categorias
                SET nombre = ?, descripcion = ?
                WHERE id_categoria = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, categoria.getNombre());
            sentencia.setString(2, categoria.getDescripcion());
            sentencia.setInt(3, categoria.getIdCategoria());

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar la categoría.");
            e.printStackTrace();
            return false;
        }
    }

    public List<Categoria> listarTodos() {

        List<Categoria> categorias = new ArrayList<>();

        String sql = """
                SELECT id_categoria, nombre, descripcion
                FROM categorias
                ORDER BY id_categoria
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Categoria categoria = new Categoria(
                        resultado.getInt("id_categoria"),
                        resultado.getString("nombre"),
                        resultado.getString("descripcion")
                );

                categorias.add(categoria);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar las categorías.");
            e.printStackTrace();
        }

        return categorias;
    }

    public boolean guardar(Categoria categoria) {

        String sql = """
                INSERT INTO categorias (nombre, descripcion)
                VALUES (?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, categoria.getNombre());
            sentencia.setString(2, categoria.getDescripcion());

            sentencia.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.err.println("Error al guardar la categoría.");
            e.printStackTrace();
            return false;
        }
        
    }
    public Categoria buscarPorId(int idCategoria) {

        String sql = """
                SELECT id_categoria, nombre, descripcion
                FROM categorias
                WHERE id_categoria = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idCategoria);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {

                    return new Categoria(
                            resultado.getInt("id_categoria"),
                            resultado.getString("nombre"),
                            resultado.getString("descripcion")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar la categoría.");
            e.printStackTrace();
        }

        return null;
    }
}