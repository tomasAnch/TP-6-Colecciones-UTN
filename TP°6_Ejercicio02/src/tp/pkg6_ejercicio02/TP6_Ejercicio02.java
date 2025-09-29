/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg6_ejercicio02;

/**
 *
 * @author tomas
 */
public class TP6_Ejercicio02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Tarea 1
        
        Biblioteca biblioteca = new Biblioteca("El Ateneu");
        
        // Tarea 2
        
        Autor autor1 = new Autor("A001", "Miguel de Cervantes", "Española");
        Autor autor2 = new Autor("A002", "Gabriel García Márquez", "Colombiana");
        Autor autor3 = new Autor("A003", "J.K. Rowling", "Británica");
        
        // Tarea 3
        
        biblioteca.agregarLibro("L001", "Don Quijote", 1605, autor1);
        biblioteca.agregarLibro("L002", "La Galatea", 1585, autor1);
        biblioteca.agregarLibro("L003", "Cien años de soledad", 1967, autor2);
        biblioteca.agregarLibro("L004", "El amor en los tiempos del cólera", 1985, autor2);
        biblioteca.agregarLibro("L005", "Harry Potter y el prisionero de Azkaban", 1999, autor3);
            
        // Tarea 4
        
        biblioteca.listarLibros();
        System.out.println("==============================================");
        
        // Tarea 5
        
        System.out.println("Buscando un libro por su ISBN");
        System.out.println(biblioteca.buscarLibroPorIsbn("L005"));
        System.out.println("==============================================");
        
        // Tarea 6
        
        System.out.println("Filtrando libros del anio 1967");
        System.out.println(biblioteca.filtrarLibrosPorAnio(1967));
        System.out.println("==============================================");
        
        // Tarea 7
        System.out.println("Se elimina el libro con ISBN: L002");
        biblioteca.eliminarLibro("L002");
        System.out.println("Nueva lista sin dicho libro:");
        biblioteca.listarLibros();
        System.out.println("==============================================");
        
        // Tarea 8
        System.out.println("La cantidad de libros en la biblioteca son " + biblioteca.obtenerCantidadLibros());
        System.out.println("==============================================");
        
        // Tarea 9
        
        biblioteca.mostrarAutoresDisponibles();
    }
    
}
