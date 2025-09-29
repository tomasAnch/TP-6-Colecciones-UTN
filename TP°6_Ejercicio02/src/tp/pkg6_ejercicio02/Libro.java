/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg6_ejercicio02;

/**
 *
 * @author tomas
 */
public class Libro {
    private String isbn;
    private String titulo;
    private int anioPublicacion;
    private Autor autor;

    public Libro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }
    
    public String mostrarInfo() {
        return "El ISBN del libro es: " + isbn + "\nEl titulo del libro es: " + titulo + ", su año de publicacion fue en el " + anioPublicacion + " y su autor es " + autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public Autor getAutor() {
        return autor;
    }
    
    @Override
    public String toString() {
        return "Libro{" +
           "isbn='" + isbn + '\'' +
           ", titulo='" + titulo + '\'' +
           ", anioPublicacion=" + anioPublicacion +
           ", autor=" + autor +
           '}';
    }

    
}
