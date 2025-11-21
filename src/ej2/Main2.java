/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej2;

public class Main2 {

    public static void main(String[] args) {

        // 1. Creamos una biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca UTN");

        // 2. Creamos al menos tres autores
        Autor a1 = new Autor("A01", "Gabriel García Márquez", "Colombiana");
        Autor a2 = new Autor("A02", "Julio Cortázar", "Argentina");
        Autor a3 = new Autor("A03", "J. K. Rowling", "Británica");

        // 3. Agregamos 5 libros de esos autores
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, a1);
        biblioteca.agregarLibro("ISBN002", "El amor en los tiempos del cólera", 1985, a1);
        biblioteca.agregarLibro("ISBN003", "Rayuela", 1963, a2);
        biblioteca.agregarLibro("ISBN004", "Harry Potter y la piedra filosofal", 1997, a3);
        biblioteca.agregarLibro("ISBN005", "Harry Potter y la cámara secreta", 1998, a3);

        // 4. Listar todos los libros con info y autor
        System.out.println("\n--- LISTA DE LIBROS ---");
        biblioteca.listarLibros();

        // 5. Buscar un libro por ISBN
        System.out.println("\n--- BUSCAR LIBRO ISBN003 ---");
        Libro buscado = biblioteca.buscarLibroPorIsbn("ISBN003");
        if (buscado != null) {
            buscado.mostrarInfo();
        } else {
            System.out.println("No se encontró el libro.");
        }

        // 6. Filtrar libros por año específico
        int anioFiltro = 1997;
        System.out.println("\n--- LIBROS PUBLICADOS EN " + anioFiltro + " ---");
        for (Libro l : biblioteca.filtrarLibrosPorAnio(anioFiltro)) {
            l.mostrarInfo();
        }

        // 7. Eliminar un libro por ISBN y listar los restantes
        biblioteca.eliminarLibro("ISBN002");
        System.out.println("\n--- LIBROS TRAS ELIMINAR ISBN002 ---");
        biblioteca.listarLibros();

        // 8. Mostrar cantidad total de libros
        System.out.println("\n--- CANTIDAD TOTAL DE LIBROS ---");
        System.out.println(biblioteca.obtenerCantidadLibros());

        // 9. Listar todos los autores de los libros disponibles
        System.out.println("\n--- AUTORES DISPONIBLES ---");
        biblioteca.mostrarAutoresDisponibles();
    }
}
