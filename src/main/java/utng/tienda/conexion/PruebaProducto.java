package utng.tienda.conexion;

import utng.tienda.dao.ProductoDAO;
import utng.tienda.modelo.Producto;

import java.math.BigDecimal;
import java.util.List;

public class PruebaProducto {

    public static void main(String[] args) {

        ProductoDAO productoDAO = new ProductoDAO();

        // CREAR
        Producto producto = new Producto(
                "Mouse inalámbrico",
                "Mouse inalámbrico para computadora",
                new BigDecimal("450.00"),
                20,
                1
        );

        Producto guardado = productoDAO.guardar(producto);

        if (guardado == null) {
            System.out.println("Error al guardar el producto.");
            return;
        }

        System.out.println("=== PRODUCTO GUARDADO ===");
        System.out.println(guardado);

        // LEER POR ID
        int id = guardado.getIdProducto();

        Producto encontrado = productoDAO.buscarPorId(id);

        System.out.println("\n=== PRODUCTO ENCONTRADO ===");
        System.out.println(encontrado);

        // ACTUALIZAR
        encontrado.setPrecio(new BigDecimal("500.00"));
        encontrado.setStock(25);

        boolean actualizado = productoDAO.actualizar(encontrado);

        System.out.println("\n=== ACTUALIZACIÓN ===");
        System.out.println(
                actualizado
                        ? "Producto actualizado correctamente."
                        : "No se pudo actualizar el producto."
        );

        // LISTAR
        List<Producto> productos = productoDAO.listarTodos();

        System.out.println("\n=== PRODUCTOS REGISTRADOS ===");

        for (Producto p : productos) {
            System.out.println(p);
        }

        // ELIMINAR
        boolean eliminado = productoDAO.eliminar(id);

        System.out.println("\n=== ELIMINACIÓN ===");
        System.out.println(
                eliminado
                        ? "Producto eliminado correctamente."
                        : "No se pudo eliminar el producto."
        );

        // COMPROBAR ELIMINACIÓN
        Producto eliminadoConsulta = productoDAO.buscarPorId(id);

        System.out.println("\n=== COMPROBACIÓN FINAL ===");

        if (eliminadoConsulta == null) {
            System.out.println("Confirmado: el producto ya no existe.");
        } else {
            System.out.println("ERROR: el producto todavía existe.");
        }
    }
}