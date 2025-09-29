/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg6_ejercicio02;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tomas
 */
public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<Libro>();
    }
    
    
   public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
       Libro libro = new Libro(isbn, titulo, anioPublicacion, autor);
       libros.add(libro);
   }
   
   public void listarLibros() {
       for(Libro l : libros) {
           System.out.println(l.mostrarInfo());
       }
   }
   
   public Libro buscarLibroPorIsbn(String isbn) {
       Libro libroPorIsbn = null;
       for(Libro l : libros) {
           if(l.getIsbn().equalsIgnoreCase(isbn)) {
               libroPorIsbn = l;
           }
       }
       return libroPorIsbn;
   }
   
   public void eliminarLibro(String isbn) {
       Libro libroAEliminar = buscarLibroPorIsbn(isbn);
       if(libroAEliminar != null) {
           this.libros.remove(libroAEliminar);
           System.out.println("Se eliminó el libro " + libroAEliminar);
       } else {
           System.out.println("No se encontró el libro con el siguiente isbn: " + isbn);
       }
   }
   
   public int obtenerCantidadLibros() {
       return libros.size();
   }
   
   public List<Libro> filtrarLibrosPorAnio(int anio) {
       List<Libro> filtrarPorAnio = new ArrayList<>();
       for(Libro l : libros) {
           if(l.getAnioPublicacion() == anio) {
               filtrarPorAnio.add(l);
           }
       }
       return filtrarPorAnio;
   }
   
   public void mostrarAutoresDisponibles() {
       for(Libro l : libros) {
           System.out.println("Lista de autores: " + l.getAutor().mostrarInfo());
       }
   }
}
