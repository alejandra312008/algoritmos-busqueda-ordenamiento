package com.algoritmos.busqueda.ordenamiento;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Clase principal que demuestra el uso de algoritmos de búsqueda y ordenamiento
 * @author Estudiante
 * @version 1.0
 */
public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== ALGORITMOS DE BÚSQUEDA Y ORDENAMIENTO ===");
        System.out.println("============================================\n");
        
        // Demostración con arreglo de ejemplo
        int[] arregloEjemplo = {64, 34, 25, 12, 22, 11, 90, 5, 77, 30};
        System.out.println("Arreglo original: " + Arrays.toString(arregloEjemplo));
        
        // Demostración de algoritmos de ordenamiento manuales
        System.out.println("\n--- ALGORITMOS DE ORDENAMIENTO MANUALES ---");
        
        // Burbuja
        int[] arregloBurbuja = arregloEjemplo.clone();
        AlgoritmosOrdenamiento.ordenamientoBurbuja(arregloBurbuja);
        System.out.println("Ordenamiento Burbuja: " + Arrays.toString(arregloBurbuja));
        
        // Inserción
        int[] arregloInsercion = arregloEjemplo.clone();
        AlgoritmosOrdenamiento.ordenamientoInsercion(arregloInsercion);
        System.out.println("Ordenamiento Inserción: " + Arrays.toString(arregloInsercion));
        
        // QuickSort
        int[] arregloQuickSort = arregloEjemplo.clone();
        AlgoritmosOrdenamiento.quickSort(arregloQuickSort, 0, arregloQuickSort.length - 1);
        System.out.println("QuickSort: " + Arrays.toString(arregloQuickSort));
        
        // MergeSort
        int[] arregloMergeSort = arregloEjemplo.clone();
        AlgoritmosOrdenamiento.mergeSort(arregloMergeSort, 0, arregloMergeSort.length - 1);
        System.out.println("MergeSort: " + Arrays.toString(arregloMergeSort));
        
        // Demostración de algoritmos nativos
        System.out.println("\n--- ALGORITMOS NATIVOS DE JAVA ---");
        
        int[] arregloNativo = arregloEjemplo.clone();
        int[] arregloOrdenadoNativo = AlgoritmosNativos.ordenarConArraysSort(arregloNativo);
        System.out.println("Arrays.sort(): " + Arrays.toString(arregloOrdenadoNativo));
        
        int[] arregloStream = arregloEjemplo.clone();
        int[] arregloOrdenadoStream = AlgoritmosNativos.ordenarConStream(arregloStream);
        System.out.println("Stream.sorted(): " + Arrays.toString(arregloOrdenadoStream));
        
        // Demostración de algoritmos de búsqueda
        System.out.println("\n--- ALGORITMOS DE BÚSQUEDA ---");
        
        int elementoBuscar = 25;
        System.out.println("Buscando elemento: " + elementoBuscar);
        
        int indiceLineal = AlgoritmosBusqueda.busquedaLineal(arregloEjemplo, elementoBuscar);
        System.out.println("Búsqueda Lineal - Índice: " + indiceLineal);
        
        int indiceBinaria = AlgoritmosBusqueda.busquedaBinaria(arregloOrdenadoNativo, elementoBuscar);
        System.out.println("Búsqueda Binaria - Índice: " + indiceBinaria);
        
        int indiceNativo = AlgoritmosNativos.busquedaBinariaNativa(arregloOrdenadoNativo, elementoBuscar);
        System.out.println("Arrays.binarySearch() - Índice: " + indiceNativo);
        
        // Demostración del Analizador de Calificaciones
        System.out.println("\n--- ANALIZADOR DE CALIFICACIONES ---");
        System.out.println("=====================================");
        
        // Crear calificaciones de ejemplo
        int[] calificaciones = {85, 92, 78, 96, 88, 73, 91, 67, 89, 94, 82, 76, 90, 87, 95};
        AnalizadorCalificaciones analizador = new AnalizadorCalificaciones(calificaciones);
        
        System.out.println("Calificaciones: " + Arrays.toString(calificaciones));
        System.out.println(analizador.generarReporteCompleto());
        
        // Demostración interactiva
        System.out.println("\n--- DEMOSTRACIÓN INTERACTIVA ---");
        System.out.println("Ingrese calificaciones separadas por comas (0-100):");
        System.out.print("Calificaciones: ");
        
        try {
            String input = scanner.nextLine();
            String[] calificacionesStr = input.split(",");
            int[] calificacionesUsuario = new int[calificacionesStr.length];
            
            for (int i = 0; i < calificacionesStr.length; i++) {
                calificacionesUsuario[i] = Integer.parseInt(calificacionesStr[i].trim());
            }
            
            AnalizadorCalificaciones analizadorUsuario = new AnalizadorCalificaciones(calificacionesUsuario);
            System.out.println("\n" + analizadorUsuario.generarReporteCompleto());
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Por favor ingrese números válidos separados por comas.");
        }
        
        scanner.close();
    }
}
