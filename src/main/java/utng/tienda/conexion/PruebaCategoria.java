package utng.tienda.conexion;

import utng.tienda.dao.CategoriaDAO;
import utng.tienda.modelo.Categoria;

import java.util.List;

public class PruebaCategoria {

    public static void main(String[] args) {

        CategoriaDAO dao = new CategoriaDAO();

        // =====================================================
        // 1. GUARDAR
        // =====================================================

        /*
        Categoria nuevaCategoria = new Categoria(
                "Computación",
                "Productos relacionados con computadoras"
        );

        boolean resultadoGuardar = dao.guardar(nuevaCategoria);

        if (resultadoGuardar) {
            System.out.println("Categoría guardada correctamente.");
        } else {
            System.out.println("No se pudo guardar la categoría.");
        }
        */


        // =====================================================
        // 2. LISTAR TODAS LAS CATEGORÍAS
        // =====================================================

        System.out.println("\n--- LISTA DE CATEGORÍAS ---");

        List<Categoria> categorias = dao.listarTodos();

        for (Categoria categoria : categorias) {
            System.out.println(categoria);
        }


        // =====================================================
        // 3. BUSCAR CATEGORÍA POR ID
        // =====================================================

        System.out.println("\n--- BUSCAR CATEGORÍA ---");

        Categoria categoriaEncontrada = dao.buscarPorId(1);

        if (categoriaEncontrada != null) {
            System.out.println("Categoría encontrada:");
            System.out.println(categoriaEncontrada);
        } else {
            System.out.println("Categoría no encontrada.");
        }


        // =====================================================
        // 4. ACTUALIZAR CATEGORÍA
        // =====================================================

        System.out.println("\n--- ACTUALIZAR CATEGORÍA ---");

        Categoria categoriaActualizada = new Categoria(
                1,
                "Computación y Tecnología",
                "Productos de computación y tecnología"
        );

        boolean resultadoActualizar = dao.actualizar(categoriaActualizada);

        if (resultadoActualizar) {
            System.out.println("Categoría actualizada correctamente.");
        } else {
            System.out.println("No se pudo actualizar la categoría.");
        }


        // =====================================================
        // 5. COMPROBAR EL CAMBIO
        // =====================================================

        System.out.println("\n--- CATEGORÍA DESPUÉS DE ACTUALIZAR ---");

        Categoria categoriaComprobada = dao.buscarPorId(1);

        if (categoriaComprobada != null) {
            System.out.println(categoriaComprobada);
        } else {
            System.out.println("Categoría no encontrada.");
        }
    }
}