/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej3;

public class Main4 {

    public static void main(String[] args) {

        Universidad utn = new Universidad("UTN");

        // 1. Crear profesores
        Profesor p1 = new Profesor("P01", "Ana Torres", "Matemática");
        Profesor p2 = new Profesor("P02", "Luis Fernández", "Programación");
        Profesor p3 = new Profesor("P03", "María Gómez", "Inglés");

        // 2. Agregar profesores a la universidad
        utn.agregarProfesor(p1);
        utn.agregarProfesor(p2);
        utn.agregarProfesor(p3);

        // Crear 5 cursos
        Curso c1 = new Curso("C01", "Álgebra");
        Curso c2 = new Curso("C02", "POO");
        Curso c3 = new Curso("C03", "Inglés Técnico");
        Curso c4 = new Curso("C04", "Base de Datos");
        Curso c5 = new Curso("C05", "Cálculo");

        // Agregar cursos
        utn.agregarCurso(c1);
        utn.agregarCurso(c2);
        utn.agregarCurso(c3);
        utn.agregarCurso(c4);
        utn.agregarCurso(c5);

        // 3. Asignar profesores a cursos
        utn.asignarProfesorACurso("C01", "P01");
        utn.asignarProfesorACurso("C02", "P02");
        utn.asignarProfesorACurso("C03", "P03");
        utn.asignarProfesorACurso("C04", "P02");
        utn.asignarProfesorACurso("C05", "P01");

        // 4. Listar cursos y profesores
        System.out.println("\n--- LISTADO DE CURSOS ---");
        utn.listarCursos();

        System.out.println("\n--- LISTADO DE PROFESORES ---");
        utn.listarProfesores();

        // 5. Cambiar profesor de un curso
        System.out.println("\n--- CAMBIANDO PROFESOR DE C04 A P03 ---");
        utn.asignarProfesorACurso("C04", "P03");

        // verificar sincronización
        utn.listarCursos();

        // 6. Remover un curso
        System.out.println("\n--- ELIMINANDO CURSO C02 ---");
        utn.eliminarCurso("C02");
        utn.listarCursos();

        // 7. Remover un profesor
        System.out.println("\n--- ELIMINANDO PROFESOR P01 ---");
        utn.eliminarProfesor("P01");
        utn.listarCursos();

        // 8. Reporte
        utn.reporteCursosPorProfesor();
    }
}
