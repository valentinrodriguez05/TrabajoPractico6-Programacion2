/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

public class Main1 {

    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        // 1. Crear productos
        Producto p1 = new Producto("P01", "Arroz", 1500, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P02", "Televisor", 250000, 10, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P03", "Remera", 4500, 30, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P04", "Mesa", 30000, 12, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P05", "Galletas", 1200, 70, CategoriaProducto.ALIMENTOS);

        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);

        // 2. Listar productos
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        inventario.listarProductos();

        // 3. Buscar por ID
        System.out.println("\n--- BUSCAR PRODUCTO P03 ---");
        System.out.println(inventario.buscarProductoPorId("P03"));

        // 4. Filtrar por categoría
        System.out.println("\n--- PRODUCTOS ALIMENTOS ---");
        System.out.println(inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS));

        // 5. Eliminar producto
        inventario.eliminarProducto("P04");
        System.out.println("\n--- PRODUCTOS TRAS ELIMINAR P04 ---");
        inventario.listarProductos();

        // 6. Actualizar stock
        inventario.actualizarStock("P01", 100);
        System.out.println("\n--- STOCK ACTUALIZADO P01 ---");
        System.out.println(inventario.buscarProductoPorId("P01"));

        // 7. Total stock
        System.out.println("\n--- TOTAL DE STOCK ---");
        System.out.println(inventario.obtenerTotalStock());

        // 8. Producto con mayor stock
        System.out.println("\n--- PRODUCTO CON MAYOR STOCK ---");
        System.out.println(inventario.obtenerProductoConMayorStock());

        // 9. Filtrar productos por precio
        System.out.println("\n--- PRODUCTOS ENTRE $1000 Y $3000 ---");
        System.out.println(inventario.filtrarProductosPorPrecio(1000, 3000));

        // 10. Categorías disponibles
        System.out.println("\n--- CATEGORÍAS DISPONIBLES ---");
        inventario.mostrarCategoriasDisponibles();
    }
}
