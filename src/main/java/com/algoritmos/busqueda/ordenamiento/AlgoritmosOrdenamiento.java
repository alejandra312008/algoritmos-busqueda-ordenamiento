package com.algoritmos.busqueda.ordenamiento;

/**
 * Clase que implementa algoritmos de ordenamiento manuales
 * @author Estudiante
 * @version 1.0
 */
public class AlgoritmosOrdenamiento {

    /**
     * Algoritmo de ordenamiento por burbuja
     * @param arreglo Arreglo a ordenar
     */
    public static void ordenamientoBurbuja(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambiar elementos
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Algoritmo de ordenamiento por inserción
     * @param arreglo Arreglo a ordenar
     */
    public static void ordenamientoInsercion(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 1; i < n; i++) {
            int clave = arreglo[i];
            int j = i - 1;

            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j = j - 1;
            }
            arreglo[j + 1] = clave;
        }
    }

    /**
     * Algoritmo de ordenamiento QuickSort
     * @param arreglo Arreglo a ordenar
     * @param bajo Índice bajo
     * @param alto Índice alto
     */
    public static void quickSort(int[] arreglo, int bajo, int alto) {
        if (bajo < alto) {
            int indiceParticion = particionar(arreglo, bajo, alto);
            quickSort(arreglo, bajo, indiceParticion - 1);
            quickSort(arreglo, indiceParticion + 1, alto);
        }
    }

    /**
     * Método auxiliar para QuickSort - particiona el arreglo
     * @param arreglo Arreglo a particionar
     * @param bajo Índice bajo
     * @param alto Índice alto
     * @return Índice de partición
     */
    private static int particionar(int[] arreglo, int bajo, int alto) {
        int pivote = arreglo[alto];
        int i = (bajo - 1);

        for (int j = bajo; j < alto; j++) {
            if (arreglo[j] <= pivote) {
                i++;
                intercambiar(arreglo, i, j);
            }
        }
        intercambiar(arreglo, i + 1, alto);
        return i + 1;
    }

    /**
     * Algoritmo de ordenamiento MergeSort
     * @param arreglo Arreglo a ordenar
     * @param izquierda Índice izquierdo
     * @param derecha Índice derecho
     */
    public static void mergeSort(int[] arreglo, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            mergeSort(arreglo, izquierda, medio);
            mergeSort(arreglo, medio + 1, derecha);
            fusionar(arreglo, izquierda, medio, derecha);
        }
    }

    /**
     * Método auxiliar para MergeSort - fusiona dos subarreglos
     * @param arreglo Arreglo a fusionar
     * @param izquierda Índice izquierdo
     * @param medio Índice medio
     * @param derecha Índice derecho
     */
    private static void fusionar(int[] arreglo, int izquierda, int medio, int derecha) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arreglo[izquierda + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arreglo[medio + 1 + j];
        }

        int i = 0, j = 0;
        int k = izquierda;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arreglo[k] = L[i];
                i++;
            } else {
                arreglo[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arreglo[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arreglo[k] = R[j];
            j++;
            k++;
        }
    }

    /**
     * Método auxiliar para intercambiar elementos
     * @param arreglo Arreglo
     * @param i Primer índice
     * @param j Segundo índice
     */
    private static void intercambiar(int[] arreglo, int i, int j) {
        int temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }
}
