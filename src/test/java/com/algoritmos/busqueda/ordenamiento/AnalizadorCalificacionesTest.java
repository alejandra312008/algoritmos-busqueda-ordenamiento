package com.algoritmos.busqueda.ordenamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase AnalizadorCalificaciones
 */
public class AnalizadorCalificacionesTest {
    
    @Test
    public void testCalcularPromedio() {
        int[] calificaciones = {80, 90, 70, 85, 95};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(84.0, analizador.calcularPromedio(), 0.01);
    }
    
    @Test
    public void testCalcularMediana() {
        int[] calificaciones = {80, 90, 70, 85, 95};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(85.0, analizador.calcularMediana(), 0.01);
    }
    
    @Test
    public void testCalcularMedianaPar() {
        int[] calificaciones = {80, 90, 70, 85};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(82.5, analizador.calcularMediana(), 0.01);
    }
    
    @Test
    public void testCalcularModa() {
        int[] calificaciones = {80, 90, 80, 85, 80};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(80, analizador.calcularModa());
    }
    
    @Test
    public void testCalcularPorcentajeAprobados() {
        int[] calificaciones = {80, 90, 50, 85, 95, 45};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(66.67, analizador.calcularPorcentajeAprobados(), 0.01);
    }
    
    @Test
    public void testCalcularPorcentajeReprobados() {
        int[] calificaciones = {80, 90, 50, 85, 95, 45};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(33.33, analizador.calcularPorcentajeReprobados(), 0.01);
    }
    
    @Test
    public void testArregloVacio() {
        int[] calificaciones = {};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(0.0, analizador.calcularPromedio());
        assertEquals(0.0, analizador.calcularMediana());
        assertEquals(0, analizador.calcularModa());
        assertEquals(0.0, analizador.calcularPorcentajeAprobados());
        assertEquals(100.0, analizador.calcularPorcentajeReprobados());
    }
    
    @Test
    public void testUnElemento() {
        int[] calificaciones = {85};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        assertEquals(85.0, analizador.calcularPromedio());
        assertEquals(85.0, analizador.calcularMediana());
        assertEquals(85, analizador.calcularModa());
        assertEquals(100.0, analizador.calcularPorcentajeAprobados());
        assertEquals(0.0, analizador.calcularPorcentajeReprobados());
    }
    
    @Test
    public void testGenerarHistograma() {
        int[] calificaciones = {85, 92, 78, 96, 88};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        String histograma = analizador.generarHistograma();
        
        assertTrue(histograma.contains("HISTOGRAMA DE FRECUENCIAS"));
        assertTrue(histograma.contains("80-89"));
        assertTrue(histograma.contains("90-100"));
    }
    
    @Test
    public void testGenerarReporteCompleto() {
        int[] calificaciones = {85, 92, 78, 96, 88};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        String reporte = analizador.generarReporteCompleto();
        
        assertTrue(reporte.contains("REPORTE DE ANÁLISIS DE CALIFICACIONES"));
        assertTrue(reporte.contains("Promedio:"));
        assertTrue(reporte.contains("Mediana:"));
        assertTrue(reporte.contains("Moda:"));
        assertTrue(reporte.contains("Aprobados:"));
        assertTrue(reporte.contains("Reprobados:"));
    }
}
