# Algoritmos de Búsqueda y Ordenamiento

Este proyecto implementa algoritmos de búsqueda y ordenamiento en Java, tanto de forma manual como utilizando métodos nativos del lenguaje.

## Estructura del Proyecto

```
src/
├── main/java/com/algoritmos/busqueda/ordenamiento/
│   ├── AlgoritmosBusqueda.java          # Algoritmos de búsqueda manuales
│   ├── AlgoritmosOrdenamiento.java      # Algoritmos de ordenamiento manuales
│   ├── AlgoritmosNativos.java           # Implementaciones usando métodos nativos
│   ├── AnalizadorCalificaciones.java    # Ejercicio 1: Analizador de Calificaciones
│   └── Main.java                        # Clase principal con demostraciones
└── test/java/com/algoritmos/busqueda/ordenamiento/
    ├── AlgoritmosBusquedaTest.java      # Pruebas para algoritmos de búsqueda
    ├── AlgoritmosOrdenamientoTest.java  # Pruebas para algoritmos de ordenamiento
    └── AnalizadorCalificacionesTest.java # Pruebas para el analizador
```

## Algoritmos Implementados

### Algoritmos de Búsqueda Manuales
- **Búsqueda Lineal**: O(n) - Busca elemento por elemento
- **Búsqueda Binaria**: O(log n) - Busca en arreglo ordenado
- **Búsqueda Binaria Recursiva**: O(log n) - Versión recursiva

### Algoritmos de Ordenamiento Manuales
- **Ordenamiento Burbuja**: O(n²) - Compara elementos adyacentes
- **Ordenamiento por Inserción**: O(n²) - Inserta elementos en posición correcta
- **QuickSort**: O(n log n) promedio - Divide y vencerás
- **MergeSort**: O(n log n) - Divide y fusiona

### Métodos Nativos de Java
- `Arrays.sort()` - Ordenamiento optimizado
- `Arrays.binarySearch()` - Búsqueda binaria nativa
- `Collections.binarySearch()` - Búsqueda binaria en colecciones
- `Stream.sorted()` - Ordenamiento funcional
- `Stream` operations - Búsquedas y operaciones funcionales

## Ejercicio Implementado: Analizador de Calificaciones

El proyecto incluye la implementación del **Ejercicio 1: Analizador de Calificaciones** que:

- Lee N calificaciones (0-100)
- Calcula promedio, mediana y moda
- Calcula porcentaje de aprobados y reprobados
- Muestra histograma de frecuencias usando texto
- Genera reporte completo de análisis

## Requisitos

- Java 11 o superior
- Maven 3.6 o superior
- JUnit 5 (incluido en las dependencias)

## Compilación y Ejecución

### Compilar el proyecto
```bash
mvn compile
```

### Ejecutar las pruebas
```bash
mvn test
```

### Ejecutar el programa principal
```bash
mvn exec:java -Dexec.mainClass="com.algoritmos.busqueda.ordenamiento.Main"
```

### Compilar y ejecutar en un solo paso
```bash
mvn clean compile exec:java -Dexec.mainClass="com.algoritmos.busqueda.ordenamiento.Main"
```

## Uso del Programa

1. **Ejecución automática**: El programa muestra demostraciones de todos los algoritmos con datos de ejemplo
2. **Entrada interactiva**: Permite ingresar calificaciones personalizadas para el analizador
3. **Reportes detallados**: Genera reportes completos con estadísticas y histogramas

## Ejemplo de Salida

```
=== ALGORITMOS DE BÚSQUEDA Y ORDENAMIENTO ===
============================================

Arreglo original: [64, 34, 25, 12, 22, 11, 90, 5, 77, 30]

--- ALGORITMOS DE ORDENAMIENTO MANUALES ---
Ordenamiento Burbuja: [5, 11, 12, 22, 25, 30, 34, 64, 77, 90]
Ordenamiento Inserción: [5, 11, 12, 22, 25, 30, 34, 64, 77, 90]
QuickSort: [5, 11, 12, 22, 25, 30, 34, 64, 77, 90]
MergeSort: [5, 11, 12, 22, 25, 30, 34, 64, 77, 90]

--- ALGORITMOS NATIVOS DE JAVA ---
Arrays.sort(): [5, 11, 12, 22, 25, 30, 34, 64, 77, 90]
Stream.sorted(): [5, 11, 12, 22, 25, 30, 34, 64, 77, 90]

--- ALGORITMOS DE BÚSQUEDA ---
Buscando elemento: 25
Búsqueda Lineal - Índice: 2
Búsqueda Binaria - Índice: 4
Arrays.binarySearch() - Índice: 4

--- ANALIZADOR DE CALIFICACIONES ---
=====================================
Calificaciones: [85, 92, 78, 96, 88, 73, 91, 67, 89, 94, 82, 76, 90, 87, 95]

REPORTE DE ANÁLISIS DE CALIFICACIONES
=====================================

Total de calificaciones: 15
Promedio: 85.47
Mediana: 88.00
Moda: 85
Aprobados: 93.33%
Reprobados: 6.67%

HISTOGRAMA DE FRECUENCIAS
==========================

0-9     : (0)
10-19   : (0)
20-29   : (0)
30-39   : (0)
40-49   : (0)
50-59   : (0)
60-69   : * (1)
70-79   : ** (2)
80-89   : ***** (5)
90-100  : ******* (7)
```

## Autor

Estudiante - Implementación de algoritmos de búsqueda y ordenamiento

## Versión

1.0.0
