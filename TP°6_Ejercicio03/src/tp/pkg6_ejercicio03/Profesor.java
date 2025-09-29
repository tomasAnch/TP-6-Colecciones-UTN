/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkg6_ejercicio03;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author tomas
 */
public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos;

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = new ArrayList<Curso>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public List<Curso> getCursos() {
        return cursos;
    }
    
    public void agregarCurso(Curso c) {
        if(c == null) {
            System.out.println("No se puede agregar un curso nulo");
            return;
        }
        
        if(!cursos.contains(c)) {
            cursos.add(c);
            
            if(c.getProfesor() != this) {
                c.setProfesor(this);
            }
        } else {
            System.out.println("Este curso ya está en la lista");
        }
    }
    
    public void eliminarCurso(Curso c) {
        if(c == null) {
            System.out.println("No se puede eliminar un curso nulo");
            return;
        }
        
        if(cursos.contains(c)) {
            cursos.remove(c);
            if(c.getProfesor() == this) {
                c.setProfesor(null);
            }
        } else {
            System.out.println("El curso no está en la lista del profesor");
        }
    }
    
    public void listarCursos() {
        for(Curso c : cursos) {
            System.out.println(c.mostrarInfo());
        }
    }
    
    public String mostrarInfo() {
        return "ID del Profesor: " + id + "\nNombre: " + nombre + "\nEspecialidad: " + especialidad + "\nCantidad de cursos: " + cursos.size();
    }

    @Override
    public String toString() {
        return "Profesor{" + "id=" + id + ", nombre=" + nombre + 
            ", especialidad=" + especialidad + 
            ", cantidadCursos=" + cursos.size() + '}';
    }
    
}
