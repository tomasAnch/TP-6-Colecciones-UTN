/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp.pkg6_ejercicio03;

/**
 *
 * @author tomas
 */
public class TP6_Ejercicio03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
                
        // Tarea 1
        
        Profesor prof1 = new Profesor("P001", "Juan Pérez", "Matemáticas");
        Profesor prof2 = new Profesor("P002", "María Gómez", "Programación");
        Profesor prof3 = new Profesor("P003", "Carlos López", "Historia");
        
        Curso curso1 = new Curso("C001", "Álgebra", null);
        Curso curso2 = new Curso("C002", "Java Básico", null);
        Curso curso3 = new Curso("C003", "Historia Argentina", null);
        Curso curso4 = new Curso("C004", "Bases de Datos", null);
        Curso curso5 = new Curso("C005", "Geometría", null);
        
        // Tarea 2
        
        Universidad universidad = new Universidad("UTN");
        
        universidad.agregarProfesor(prof1);
        universidad.agregarProfesor(prof2);
        universidad.agregarProfesor(prof3);
        
        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);
        
        // Tarea 3
        
        universidad.asignarProfesorACurso("C002", "P002");
        universidad.asignarProfesorACurso("C001", "P001");
        universidad.asignarProfesorACurso("C003", "P003");
        
        // Tarea 4
        
        universidad.listarCursos();
        universidad.listarProfesores();
        System.out.println("============================================");
        
        // Tarea 5
        
        universidad.asignarProfesorACurso("C002", "P001");
        universidad.listarCursos();
        universidad.listarProfesores();
        System.out.println(("============================================"));
        
        // Tarea 6
        
        universidad.eliminarCurso("C005");
        universidad.listarCursos();
        System.out.println(("============================================"));
        
        // Tarea 7
        
        universidad.eliminarProfesor("P003");
        universidad.listarProfesores();
        System.out.println(("============================================"));
        
        // Tarea 8 
        
        System.out.println(universidad.getProfesores());
    }
    
}
