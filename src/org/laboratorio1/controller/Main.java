package org.laboratorio1.controller;

import org.laboratorio1.model.Estudiante;
import org.laboratorio1.service.ServicioEvaluacion;

import java.util.Scanner;

/**
 * Clase principal que pide datos al usuario,
 * crea un estudiante, calcula su promedio y muestra el reporte.
 */

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedir datos básicos
        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese el carnet del estudiante: ");
        String carnet = sc.nextLine();

        // Crear el estudiante con los datos ingresados
        Estudiante estudiante = new Estudiante(nombre, carnet);

        // Pedir cuántas notas se van a ingresar
        System.out.print("¿Cuántas notas desea ingresar?: ");
        int cantidadNotas = sc.nextInt();

        // Ingresar cada nota
        for (int i = 0; i < cantidadNotas; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            double nota = sc.nextDouble();
            estudiante.agregarNota(nota);
        }

        // Crear servicio de evaluación
        ServicioEvaluacion servicio = new ServicioEvaluacion();

        // Calcular promedio y estado
        double promedio = servicio.calcularPromedio(estudiante);
        String estado = servicio.obtenerEstado(estudiante);

        // Mostrar reporte final
        System.out.println("\n===== REPORTE DEL ESTUDIANTE =====");
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Carnet: " + estudiante.getCarnet());
        System.out.println("Promedio: " + String.format("%.2f", promedio));
        System.out.println("Estado: " + estado);

        sc.close();
    }
}
