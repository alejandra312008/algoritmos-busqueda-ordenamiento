package com.algoritmos.busqueda.ordenamiento;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;

/**
 * Clase que implementa algoritmos de búsqueda y ordenamiento usando métodos nativos de Java
 * @author Estudiante
 * @version 1.0
 */
public class AlgoritmosNativos {

    /**
     * Ordenamiento usando Arrays.sort()
     * @param arreglo Arreglo a ordenar
     * @return Arreglo ordenado
     */
    public static int[] ordenarConArraysSort(int[] arreglo) {
        int[] arregloOrdenado = arreglo.clone();
        Arrays.sort(arregloOrdenado);
        return arregloOrdenado;
    }

    /**
     * Ordenamiento usando Stream.sorted()
     * @param arreglo Arreglo a ordenar
     * @return Arreglo ordenado
     */
    public static int[] ordenarConStream(int[] arreglo) {
        return IntStream.of(arreglo)
                .sorted()
                .toArray();
    }

    /**
     * Búsqueda binaria usando Collections.binarySearch()
     * @param arreglo Arreglo ordenado donde buscar
     * @param elemento Elemento a buscar
     * @return Índice del elemento si se encuentra, -(punto de inserción) - 1 si no existe
     */
    public static int busquedaBinariaNativa(int[] arreglo, int elemento) {
        return Arrays.binarySearch(arreglo, elemento);
    }

    /**
     * Búsqueda lineal usando Stream
     * @param arreglo Arreglo donde buscar
     * @param elemento Elemento a buscar
     * @return Índice del elemento si se encuentra, -1 si no existe
     */
    public static int busquedaLinealConStream(int[] arreglo, int elemento) {
        return IntStream.range(0, arreglo.length)
                .filter(i -> arreglo[i] == elemento)
                .findFirst()
                .orElse(-1);
    }

    /**
     * Ordenamiento descendente usando Collections.reverseOrder()
     * @param arreglo Arreglo a ordenar
     * @return Arreglo ordenado descendente
     */
    public static int[] ordenarDescendente(int[] arreglo) {
        Integer[] arregloWrapper = Arrays.stream(arreglo).boxed().toArray(Integer[]::new);
        Arrays.sort(arregloWrapper, Collections.reverseOrder());
        return Arrays.stream(arregloWrapper).mapToInt(Integer::intValue).toArray();
    }

    /**
     * Verificar si un arreglo contiene un elemento usando Arrays.binarySearch()
     * @param arreglo Arreglo ordenado donde buscar
     * @param elemento Elemento a buscar
     * @return true si contiene el elemento, false en caso contrario
     */
    public static boolean contieneElemento(int[] arreglo, int elemento) {
        return Arrays.binarySearch(arreglo, elemento) >= 0;
    }

    /**
     * Encontrar el elemento mínimo usando Stream
     * @param arreglo Arreglo donde buscar
     * @return Elemento mínimo
     */
    public static int encontrarMinimo(int[] arreglo) {
        return Arrays.stream(arreglo).min().orElse(Integer.MIN_VALUE);
    }

    /**
     * Encontrar el elemento máximo usando Stream
     * @param arreglo Arreglo donde buscar
     * @return Elemento máximo
     */
    public static int encontrarMaximo(int[] arreglo) {
        return Arrays.stream(arreglo).max().orElse(Integer.MAX_VALUE);
    }

    /**
     * Calcular promedio usando Stream
     * @param arreglo Arreglo de números
     * @return Promedio de los elementos
     */
    public static double calcularPromedio(int[] arreglo) {
        return Arrays.stream(arreglo).average().orElse(0.0);
    }
}
