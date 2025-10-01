package com.algoritmos.busqueda.ordenamiento;

import java.util.*;

/**
 * Clase que implementa el Analizador de Calificaciones
 * Ejercicio 1: Leer N calificaciones (0–100), calcular promedio, mediana, moda,
 * porcentaje de aprobados y reprobados, y mostrar histograma de frecuencias
 * @author Estudiante
 * @version 1.0
 */
public class AnalizadorCalificaciones {
    
    private int[] calificaciones;
    private int totalCalificaciones;
    
    /**
     * Constructor
     * @param calificaciones Arreglo de calificaciones
     */
    public AnalizadorCalificaciones(int[] calificaciones) {
        this.calificaciones = calificaciones.clone();
        this.totalCalificaciones = calificaciones.length;
    }
    
    /**
     * Calcular el promedio de las calificaciones
     * @return Promedio de las calificaciones
     */
    public double calcularPromedio() {
        if (totalCalificaciones == 0) return 0.0;
        
        int suma = 0;
        for (int calificacion : calificaciones) {
            suma += calificacion;
        }
        return (double) suma / totalCalificaciones;
    }
    
    /**
     * Calcular la mediana de las calificaciones
     * @return Mediana de las calificaciones
     */
    public double calcularMediana() {
        if (totalCalificaciones == 0) return 0.0;
        
        int[] calificacionesOrdenadas = calificaciones.clone();
        Arrays.sort(calificacionesOrdenadas);
        
        if (totalCalificaciones % 2 == 0) {
            int medio1 = calificacionesOrdenadas[totalCalificaciones / 2 - 1];
            int medio2 = calificacionesOrdenadas[totalCalificaciones / 2];
            return (double) (medio1 + medio2) / 2;
        } else {
            return calificacionesOrdenadas[totalCalificaciones / 2];
        }
    }
    
    /**
     * Calcular la moda de las calificaciones
     * @return Moda de las calificaciones
     */
    public int calcularModa() {
        if (totalCalificaciones == 0) return 0;
        
        Map<Integer, Integer> frecuencia = new HashMap<>();
        
        // Contar frecuencias
        for (int calificacion : calificaciones) {
            frecuencia.put(calificacion, frecuencia.getOrDefault(calificacion, 0) + 1);
        }
        
        // Encontrar la moda
        int moda = calificaciones[0];
        int maxFrecuencia = 1;
        
        for (Map.Entry<Integer, Integer> entry : frecuencia.entrySet()) {
            if (entry.getValue() > maxFrecuencia) {
                maxFrecuencia = entry.getValue();
                moda = entry.getKey();
            }
        }
        
        return moda;
    }
    
    /**
     * Calcular el porcentaje de aprobados (calificaciones >= 60)
     * @return Porcentaje de aprobados
     */
    public double calcularPorcentajeAprobados() {
        if (totalCalificaciones == 0) return 0.0;
        
        int aprobados = 0;
        for (int calificacion : calificaciones) {
            if (calificacion >= 60) {
                aprobados++;
            }
        }
        
        return (double) aprobados / totalCalificaciones * 100;
    }
    
    /**
     * Calcular el porcentaje de reprobados (calificaciones < 60)
     * @return Porcentaje de reprobados
     */
    public double calcularPorcentajeReprobados() {
        return 100.0 - calcularPorcentajeAprobados();
    }
    
    /**
     * Generar histograma de frecuencias usando texto
     * @return String con el histograma
     */
    public String generarHistograma() {
        if (totalCalificaciones == 0) return "No hay calificaciones para mostrar.";
        
        StringBuilder histograma = new StringBuilder();
        histograma.append("HISTOGRAMA DE FRECUENCIAS\n");
        histograma.append("==========================\n\n");
        
        // Crear rangos de 10 puntos
        int[] rangos = {0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        String[] etiquetas = {"0-9", "10-19", "20-29", "30-39", "40-49", 
                             "50-59", "60-69", "70-79", "80-89", "90-100"};
        
        for (int i = 0; i < rangos.length - 1; i++) {
            int contador = 0;
            for (int calificacion : calificaciones) {
                if (calificacion >= rangos[i] && calificacion < rangos[i + 1]) {
                    contador++;
                }
            }
            
            histograma.append(String.format("%-8s: ", etiquetas[i]));
            for (int j = 0; j < contador; j++) {
                histograma.append("*");
            }
            histograma.append(" (").append(contador).append(")\n");
        }
        
        return histograma.toString();
    }
    
    /**
     * Generar reporte completo de análisis
     * @return String con el reporte completo
     */
    public String generarReporteCompleto() {
        StringBuilder reporte = new StringBuilder();
        reporte.append("REPORTE DE ANÁLISIS DE CALIFICACIONES\n");
        reporte.append("=====================================\n\n");
        
        reporte.append("Total de calificaciones: ").append(totalCalificaciones).append("\n");
        reporte.append("Promedio: ").append(String.format("%.2f", calcularPromedio())).append("\n");
        reporte.append("Mediana: ").append(String.format("%.2f", calcularMediana())).append("\n");
        reporte.append("Moda: ").append(calcularModa()).append("\n");
        reporte.append("Aprobados: ").append(String.format("%.2f", calcularPorcentajeAprobados())).append("%\n");
        reporte.append("Reprobados: ").append(String.format("%.2f", calcularPorcentajeReprobados())).append("%\n\n");
        
        reporte.append(generarHistograma());
        
        return reporte.toString();
    }
    
    /**
     * Obtener las calificaciones originales
     * @return Arreglo de calificaciones
     */
    public int[] getCalificaciones() {
        return calificaciones.clone();
    }
    
    /**
     * Obtener el total de calificaciones
     * @return Total de calificaciones
     */
    public int getTotalCalificaciones() {
        return totalCalificaciones;
    }
}
