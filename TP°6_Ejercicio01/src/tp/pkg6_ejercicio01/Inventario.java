/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg6_ejercicio01;

import java.util.ArrayList;
import java.util.Iterator;

/**
 *
 * @author tomas
 */
public class Inventario {
    private ArrayList<Producto> productos;
    
    public Inventario() {
        this.productos = new ArrayList<>();
    }
    
    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }
    
    public void listarProductos() {
        for(Producto p : productos) {
            System.out.println(p);
        }
    }
    
    public Producto buscarProductoPorID(String id) {
        Producto productoEncontrado = null;
        Iterator<Producto> itPr = this.productos.iterator();
        while(itPr.hasNext() && productoEncontrado == null) {
            Producto p = itPr.next();
            if(p.getId().equalsIgnoreCase(id)) {
                productoEncontrado = p;
            }
        }
        return productoEncontrado;
    }
    
    public void eliminarProducto(String id) {
        Producto productoAEliminar = buscarProductoPorID(id);
        if(productoAEliminar != null) {
            this.productos.remove(productoAEliminar);
            System.out.println("Se eliminó el producto: " + productoAEliminar);
        } else {
            System.out.println("No se encontró ningun producto con ese ID");
        }
    }
    
    public void actualizarStock(String id, int nuevaCantidad) {
        Producto cantProd = buscarProductoPorID(id);
        if(cantProd != null) {
            cantProd.setCantidad(nuevaCantidad);
        } else {
            System.out.println("No se encontró el producto");
        }
    }
    
    public ArrayList<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        ArrayList<Producto> filtrados = new ArrayList<>();
        for(Producto p : productos) {
            if(p.getCategoria() == categoria) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }
    
    public int obtenerTotalStock() {
        int suma = 0;
        for(Producto p : productos) {
            suma += p.getCantidad();
        }
        return suma;
    }
    
    public Producto obtenerProductoConMayorStock() {
        Producto prodMayorStock = null;
        int mayorStock = -1;
        for(Producto p : productos) {
            if(p.getCantidad() > mayorStock) {
                mayorStock = p.getCantidad();
                prodMayorStock = p;
            }
        }
        return prodMayorStock;
    }
    
    public ArrayList<Producto> filtrarProductosPorPrecio(double min, double max) {
        ArrayList<Producto> filtrarPorPrecio = new ArrayList<>();
        for(Producto p : productos) {
            if(p.getPrecio() >= min && p.getPrecio() <= max) {
                filtrarPorPrecio.add(p);
            }
        }
        return filtrarPorPrecio;
    }
    
    public String mostrarCategoriasDisponibles() {
        String categorias = "";
        for(CategoriaProducto catProd : CategoriaProducto.values()) {
            categorias += catProd.name() + ", " + catProd.getDescripcion() + "\n";
        }
        return categorias;
    }
}
