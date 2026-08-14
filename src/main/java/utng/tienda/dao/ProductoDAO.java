package utng.tienda.dao;

import utng.tienda.conexion.ConexionBD;
import utng.tienda.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class ProductoDAO {

    public boolean eliminar(int idProducto) {

        String sql = """
            DELETE FROM productos
            WHERE id_producto = ?
            """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idProducto);

            return sentencia.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto.");
            e.printStackTrace();
            return false;
        }
    }

    
    public boolean actualizar(Producto producto) {
        

        String sql = """
            UPDATE productos
            SET nombre = ?,
                descripcion = ?,
                precio = ?,
                stock = ?,
                id_categoria = ?
            WHERE id_producto = ?
            """;

        try (Connection con = ConexionBD.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setBigDecimal(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getIdCategoria());
            ps.setInt(6, producto.getIdProducto());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Producto buscarPorId(int idProducto) {

        String sql = """
                SELECT id_producto, nombre, descripcion,
                    precio, stock, id_categoria
                FROM productos
                WHERE id_producto = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setInt(1, idProducto);

            try (ResultSet resultado = sentencia.executeQuery()) {

                if (resultado.next()) {

                    return new Producto(
                            resultado.getInt("id_producto"),
                            resultado.getString("nombre"),
                            resultado.getString("descripcion"),
                            resultado.getBigDecimal("precio"),
                            resultado.getInt("stock"),
                            resultado.getInt("id_categoria")
                    );
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar el producto.");
            e.printStackTrace();
        }

        return null;
    }

    

    public List<Producto> listarTodos() {

        List<Producto> productos = new ArrayList<>();

        String sql = """
                SELECT id_producto, nombre, descripcion,
                    precio, stock, id_categoria
                FROM productos
                ORDER BY id_producto
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
            PreparedStatement sentencia = conexion.prepareStatement(sql);
            ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                Producto producto = new Producto(
                        resultado.getInt("id_producto"),
                        resultado.getString("nombre"),
                        resultado.getString("descripcion"),
                        resultado.getBigDecimal("precio"),
                        resultado.getInt("stock"),
                        resultado.getInt("id_categoria")
                );

                productos.add(producto);
                
            }

        } catch (SQLException e) {
            System.err.println("Error al listar los productos.");
            e.printStackTrace();
        }

        return productos;
    }

    public Producto guardar(Producto producto) {

            String sql = """
                    INSERT INTO productos
                        (nombre, descripcion, precio, stock, id_categoria)
                    VALUES
                        (?, ?, ?, ?, ?)
                    RETURNING id_producto
                    """;

            try (Connection conexion = ConexionBD.obtenerConexion();
                PreparedStatement sentencia = conexion.prepareStatement(sql)) {

                sentencia.setString(1, producto.getNombre());
                sentencia.setString(2, producto.getDescripcion());
                sentencia.setBigDecimal(3, producto.getPrecio());
                sentencia.setInt(4, producto.getStock());
                sentencia.setInt(5, producto.getIdCategoria());

                try (ResultSet resultado = sentencia.executeQuery()) {

                    if (resultado.next()) {
                        producto.setIdProducto(
                                resultado.getInt("id_producto")
                        );

                        return producto;
                    }
                }

            } catch (SQLException e) {
                System.err.println("Error al guardar el producto.");
                e.printStackTrace();
            }

            return null;
        }
}