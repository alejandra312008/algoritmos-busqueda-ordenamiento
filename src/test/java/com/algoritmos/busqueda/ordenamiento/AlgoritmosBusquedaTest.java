package com.algoritmos.busqueda.ordenamiento;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase AlgoritmosBusqueda
 */
public class AlgoritmosBusquedaTest {
    
    @Test
    public void testBusquedaLinealElementoExistente() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15};
        int elemento = 7;
        int resultado = AlgoritmosBusqueda.busquedaLineal(arreglo, elemento);
        assertEquals(3, resultado);
    }
    
    @Test
    public void testBusquedaLinealElementoNoExistente() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15};
        int elemento = 4;
        int resultado = AlgoritmosBusqueda.busquedaLineal(arreglo, elemento);
        assertEquals(-1, resultado);
    }
    
    @Test
    public void testBusquedaBinariaElementoExistente() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15};
        int elemento = 7;
        int resultado = AlgoritmosBusqueda.busquedaBinaria(arreglo, elemento);
        assertEquals(3, resultado);
    }
    
    @Test
    public void testBusquedaBinariaElementoNoExistente() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15};
        int elemento = 4;
        int resultado = AlgoritmosBusqueda.busquedaBinaria(arreglo, elemento);
        assertEquals(-1, resultado);
    }
    
    @Test
    public void testBusquedaBinariaRecursivaElementoExistente() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15};
        int elemento = 7;
        int resultado = AlgoritmosBusqueda.busquedaBinariaRecursiva(arreglo, elemento, 0, arreglo.length - 1);
        assertEquals(3, resultado);
    }
    
    @Test
    public void testBusquedaBinariaRecursivaElementoNoExistente() {
        int[] arreglo = {1, 3, 5, 7, 9, 11, 13, 15};
        int elemento = 4;
        int resultado = AlgoritmosBusqueda.busquedaBinariaRecursiva(arreglo, elemento, 0, arreglo.length - 1);
        assertEquals(-1, resultado);
    }
    
    @Test
    public void testBusquedaLinealArregloVacio() {
        int[] arreglo = {};
        int elemento = 5;
        int resultado = AlgoritmosBusqueda.busquedaLineal(arreglo, elemento);
        assertEquals(-1, resultado);
    }
    
    @Test
    public void testBusquedaBinariaArregloVacio() {
        int[] arreglo = {};
        int elemento = 5;
        int resultado = AlgoritmosBusqueda.busquedaBinaria(arreglo, elemento);
        assertEquals(-1, resultado);
    }
}
