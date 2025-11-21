/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej3;

import java.util.ArrayList;

public class Universidad {

    private String nombre;
    private ArrayList<Profesor> profesores;
    private ArrayList<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
        this.cursos = new ArrayList<>();
    }

    public void agregarProfesor(Profesor p) {
        profesores.add(p);
    }

    public void agregarCurso(Curso c) {
        cursos.add(c);
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) {
            if (p.getId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) {
            if (c.getCodigo().equalsIgnoreCase(codigo)) {
                return c;
            }
        }
        return null;
    }

    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso c = buscarCursoPorCodigo(codigoCurso);
        Profesor p = buscarProfesorPorId(idProfesor);

        if (c != null && p != null) {
            c.setProfesor(p);
        }
    }

    public void listarProfesores() {
        System.out.println("Profesores de la universidad:");
        for (Profesor p : profesores) {
            System.out.println(p);
        }
    }

    public void listarCursos() {
        System.out.println("Cursos de la universidad:");
        for (Curso c : cursos) {
            c.mostrarInfo();
        }
    }

    public void eliminarCurso(String codigo) {
        Curso c = buscarCursoPorCodigo(codigo);
        if (c != null) {
            if (c.getProfesor() != null) {
                c.setProfesor(null);
            }
            cursos.remove(c);
        }
    }

    public void eliminarProfesor(String id) {
        Profesor p = buscarProfesorPorId(id);
        if (p != null) {
            // dejar cursos sin profesor
            ArrayList<Curso> copia = new ArrayList<>(cursos);
            for (Curso c : copia) {
                if (c.getProfesor() == p) {
                    c.setProfesor(null);
                }
            }
            profesores.remove(p);
        }
    }

    public void reporteCursosPorProfesor() {
        System.out.println("\n--- REPORTE CURSOS POR PROFESOR ---");
        for (Profesor p : profesores) {
            System.out.println(p.getNombre() + ": " + p.cantidadCursos() + " curso(s)");
        }
    }
}
