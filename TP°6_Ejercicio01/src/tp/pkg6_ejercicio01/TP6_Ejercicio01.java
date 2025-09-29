/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg6_ejercicio01;

import java.util.ArrayList;

/**
 *
 * @author tomas
 */
public class TP6_Ejercicio01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        
        // Tarea 1
        
        Producto p1 = new Producto("P001", "Manzana", 1000.0, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Celular", 120000.0, 10, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Remera", 7000.0, 30, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Silla", 2800.0, 20, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Notebook", 250000.0, 5, CategoriaProducto.ELECTRONICA);
        
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);
        System.out.println("===========================================");
        
        // Tarea 2
        
        System.out.println("Productos: ");
        inventario.listarProductos();
        System.out.println("===========================================");
        
        // Tarea 3
        
        System.out.println("Producto con ID P002: " + inventario.buscarProductoPorID("P002"));
        System.out.println("===========================================");
        
        // Tarea 4
        
        System.out.println("Productos con la categoría Ropa: " + inventario.filtrarPorCategoria(CategoriaProducto.ROPA));
        System.out.println("===========================================");
        
        // Tarea 5
        
        System.out.println("Se elimina el producto con ID P003: ");
        inventario.eliminarProducto("P003");
        inventario.listarProductos();
        System.out.println("===========================================");
        
        // Tarea 6
        
        System.out.println("Se actualiza el stock del producto con ID P001");
        inventario.actualizarStock("P001", 55);
        inventario.listarProductos();
        System.out.println("===========================================");
        
        // Tarea 7
        
        System.out.println("Total de stock: " + inventario.obtenerTotalStock() + " unidades sumando todos los productos.");
        System.out.println("===========================================");
        
        // Tarea 8
        
        System.out.println("El producto con mayor stock es:");
        System.out.println(inventario.obtenerProductoConMayorStock());
        System.out.println("===========================================");
        
        // Tarea 9
        
        System.out.println("Productos con precio entre $1000 y $3000: " + inventario.filtrarProductosPorPrecio(1000.0, 3000.0));
        System.out.println("===========================================");
        
        // Tarea 10
        
        System.out.println("Las categorías de estos productos son: ");
        System.out.println(inventario.mostrarCategoriasDisponibles());
    }
    
}
