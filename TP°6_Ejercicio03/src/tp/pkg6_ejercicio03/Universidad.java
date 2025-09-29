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
public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<Profesor>();
        this.cursos = new ArrayList<Curso>();
    }
    
    public List<Profesor> getProfesores() {
        return profesores;
    }
    
    public void agregarProfesor(Profesor p) {
        if(!this.profesores.contains(p)) {
            profesores.add(p);
        } else {
            System.out.println("El profesor ya está registrado");
        }
    }
    
    public void agregarCurso(Curso c) {
        if(!this.cursos.contains(c)) {
            cursos.add(c);
        } else {
            System.out.println("El curso ya está registrado");
        }
    }
    
    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profesor = buscarProfesorPorId(idProfesor);
        
        if(curso != null && profesor != null) {
            curso.setProfesor(profesor);
        } else {
            System.out.println("Curso o profesor no encontrados");
        }
    }
    
    public void listarProfesores() {
        for(Profesor p : profesores) {
            System.out.println(p.mostrarInfo());
        }
    }
    
    public void listarCursos() {
        for(Curso c : cursos) {
            System.out.println(c.mostrarInfo());
        }
    }
    
    public Profesor buscarProfesorPorId(String id) {
        Profesor profesorEncontrado = null; 
        for(Profesor p : profesores) {
            if(p.getId().equalsIgnoreCase(id)) {      // <- una manera
                profesorEncontrado = p;
            }
        }
        return profesorEncontrado;
    }
    
    public Curso buscarCursoPorCodigo(String codigo) {
        for(Curso c : cursos) {
            if(c.getCodigo().equalsIgnoreCase(codigo)) {    // <- otra manera
                return c;
            }
        }
        return null;
    }
    
    public void eliminarCurso(String codigo) {
        Curso cursoAEliminar = buscarCursoPorCodigo(codigo);
        if(cursoAEliminar != null) {
            if(cursoAEliminar.getProfesor() != null) {
                cursoAEliminar.getProfesor().eliminarCurso(cursoAEliminar);
            }
            cursos.remove(cursoAEliminar);
            System.out.println("Curso eliminado: " + cursoAEliminar.getNombre());
        } else {
            System.out.println("No se encontró un curso con el código " + codigo);
        }
    }
    
    public void eliminarProfesor(String id) {
        Profesor profesorAEliminar = buscarProfesorPorId(id);
        if(profesorAEliminar != null) {
            for(Curso c : new ArrayList<>(profesorAEliminar.getCursos())) {
                c.setProfesor(null);
            }
            profesores.remove(profesorAEliminar);
            System.out.println("Se eliminó el profesor: " + profesorAEliminar.getNombre());
        } else {
            System.out.println("No se encontró ningun profesor con ID: " + id);
        }
    }
    
}
