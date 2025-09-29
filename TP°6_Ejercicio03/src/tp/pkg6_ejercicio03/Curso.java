/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg6_ejercicio03;

/**
 *
 * @author tomas
 */
public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre, Profesor profesor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = profesor;
    }
        
    public String mostrarInfo() {
        return "El codigo del curso es: " + codigo + "\nEl nombre es: " + nombre + " \nEl profesor a cargo es: " + profesor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }
    
    public void setProfesor(Profesor p) {
        if (this.profesor != null) {
            this.profesor.eliminarCurso(this);
        }

        this.profesor = p;

        if (p != null && !p.getCursos().contains(this)) {
            p.agregarCurso(this);
        }
    }


    @Override
    public String toString() {
        return "Curso{" + "codigo=" + codigo + ", nombre=" + nombre + 
            ", profesor=" + (profesor != null ? profesor.getNombre() : "Sin asignar") + '}';
    }
   
}
