package com.algoritmos.busqueda.ordenamiento;

/**
 * Clase que implementa algoritmos de búsqueda manuales
 * @author Estudiante
 * @version 1.0
 */
public class AlgoritmosBusqueda {

    /**
     * Búsqueda lineal en un arreglo
     * @param arreglo Arreglo donde buscar
     * @param elemento Elemento a buscar
     * @return Índice del elemento si se encuentra, -1 si no existe
     */
    public static int busquedaLineal(int[] arreglo, int elemento) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == elemento) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Búsqueda binaria en un arreglo ordenado
     * @param arreglo Arreglo ordenado donde buscar
     * @param elemento Elemento a buscar
     * @return Índice del elemento si se encuentra, -1 si no existe
     */
    public static int busquedaBinaria(int[] arreglo, int elemento) {
        int izquierda = 0;
        int derecha = arreglo.length - 1;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;

            if (arreglo[medio] == elemento) {
                return medio;
            }

            if (arreglo[medio] < elemento) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return -1;
    }

    /**
     * Búsqueda binaria recursiva
     * @param arreglo Arreglo ordenado donde buscar
     * @param elemento Elemento a buscar
     * @param izquierda Índice izquierdo
     * @param derecha Índice derecho
     * @return Índice del elemento si se encuentra, -1 si no existe
     */
    public static int busquedaBinariaRecursiva(int[] arreglo, int elemento, int izquierda, int derecha) {
        if (izquierda > derecha) {
            return -1;
        }

        int medio = izquierda + (derecha - izquierda) / 2;

        if (arreglo[medio] == elemento) {
            return medio;
        }

        if (arreglo[medio] < elemento) {
            return busquedaBinariaRecursiva(arreglo, elemento, medio + 1, derecha);
        } else {
            return busquedaBinariaRecursiva(arreglo, elemento, izquierda, medio - 1);
        }
    }
}
