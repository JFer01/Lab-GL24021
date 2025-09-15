package org.laboratorio1.service;

import org.laboratorio1.model.Estudiante;

/**
 * Servicio encargado de calcular el promedio de un estudiante
 * y determinar si está aprobado o reprobado.
 */

public class ServicioEvaluacion {
    // Constante para la nota mínima de aprobación
    private static final double NOTA_MINIMA = 6.0;

    /**
     * Calcula el promedio de notas de un estudiante.
     * @param estudiante Objeto de tipo Estudiante
     * @return promedio de sus notas
     */

    public double calcularPromedio(Estudiante estudiante) {
        double suma = 0.0;

        // Recorre todas las notas del estudiante y las suma
        for (double nota : estudiante.getNotas()) {
            suma += nota;
        }

        // Si no hay notas, devuelve 0 para evitar división por cero
        if (estudiante.getNotas().isEmpty()) {
            return 0.0;
        }

        return suma / estudiante.getNotas().size();
    }

    /**
     * Devuelve el estado del estudiante según su promedio.
     * @param estudiante Objeto de tipo Estudiante
     * @return "Aprobado" o "Reprobado"
     */

    public String obtenerEstado(Estudiante estudiante) {
        double promedio = calcularPromedio(estudiante);

        if (promedio >= NOTA_MINIMA) {
            return "Aprobado";
        } else {
            return "Reprobado";
        }
    }
}
