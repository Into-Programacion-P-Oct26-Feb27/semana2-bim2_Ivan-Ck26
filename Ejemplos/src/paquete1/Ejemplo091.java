/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo091 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        double[] promedios = {8.1, 9, 9.5, 10, 9.9, 8.7};
        String[] estudiantes = {"Luis", "Ana", "Mónica", "José", "Juan", "Sofía"};
        String[] carreras = {
            "Computación",
            "Electrónica",
            "Economía",
            "Derecho",
            "Sistemas",
            "Administración"
        };
        String[] ciclos = {
            "Ciclo 1",
            "Ciclo 4",
            "Ciclo 2",
            "Ciclo 9",
            "Ciclo 5",
            "Ciclo 3"
        };

        String mensajeFinal = ""; // variable que acumula un reporte final

        // Se hace uso del ciclo repetitivo for para recorrer los arreglos
        // y presentar los valores de las posiciones
        for (int i = 0; i < promedios.length; i++) {
            mensajeFinal = String.format(
                    "%sEstudiante:%s - Carrera:%s - %s - promedio: %.4f\n",
                    mensajeFinal,
                    estudiantes[i].toUpperCase(),
                    carreras[i],
                    ciclos[i],
                    promedios[i]);
        }

        System.out.printf("%s\n", mensajeFinal);

        // --- Arreglos y sentencia de la pizarra ---
        String[] a = {"Luis", "María", "Ana", "Juan Carlos"};
        String[] b = {"Computación", "Electrónica", "Economía", "Derecho"};
        int[] c = {1520, 1320, 1100, 1530};
        String[] d = {"Ciclo 1", "Ciclo 4", "Ciclo 2", "Ciclo 9"};

        System.out.printf("%s-%s-%d-%s\n", a[3], b[3], c[3], d[3]);
    }

}
