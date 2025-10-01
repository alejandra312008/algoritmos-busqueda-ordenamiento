package com.algoritmos.busqueda.ordenamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

/**
 * Pruebas unitarias para la clase AlgoritmosOrdenamiento
 */
public class AlgoritmosOrdenamientoTest {
    
    @Test
    public void testOrdenamientoBurbuja() {
        int[] arreglo = {64, 34, 25, 12, 22, 11, 90, 5};
        int[] esperado = {5, 11, 12, 22, 25, 34, 64, 90};
        AlgoritmosOrdenamiento.ordenamientoBurbuja(arreglo);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testOrdenamientoInsercion() {
        int[] arreglo = {64, 34, 25, 12, 22, 11, 90, 5};
        int[] esperado = {5, 11, 12, 22, 25, 34, 64, 90};
        AlgoritmosOrdenamiento.ordenamientoInsercion(arreglo);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testQuickSort() {
        int[] arreglo = {64, 34, 25, 12, 22, 11, 90, 5};
        int[] esperado = {5, 11, 12, 22, 25, 34, 64, 90};
        AlgoritmosOrdenamiento.quickSort(arreglo, 0, arreglo.length - 1);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testMergeSort() {
        int[] arreglo = {64, 34, 25, 12, 22, 11, 90, 5};
        int[] esperado = {5, 11, 12, 22, 25, 34, 64, 90};
        AlgoritmosOrdenamiento.mergeSort(arreglo, 0, arreglo.length - 1);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testOrdenamientoArregloVacio() {
        int[] arreglo = {};
        int[] esperado = {};
        AlgoritmosOrdenamiento.ordenamientoBurbuja(arreglo);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testOrdenamientoUnElemento() {
        int[] arreglo = {42};
        int[] esperado = {42};
        AlgoritmosOrdenamiento.ordenamientoBurbuja(arreglo);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testOrdenamientoYaOrdenado() {
        int[] arreglo = {1, 2, 3, 4, 5};
        int[] esperado = {1, 2, 3, 4, 5};
        AlgoritmosOrdenamiento.ordenamientoBurbuja(arreglo);
        assertArrayEquals(esperado, arreglo);
    }
    
    @Test
    public void testOrdenamientoDescendente() {
        int[] arreglo = {5, 4, 3, 2, 1};
        int[] esperado = {1, 2, 3, 4, 5};
        AlgoritmosOrdenamiento.ordenamientoBurbuja(arreglo);
        assertArrayEquals(esperado, arreglo);
    }
}
