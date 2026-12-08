package com.sergiocuervo.exercises.arrays;

/**
 * Búsqueda binaria en un arreglo ordenado: devuelve la posición o -1.
 *
 * <p>Enfoque: comparar con el elemento del medio y descartar la mitad que no sirve.
 * Tiempo O(log n): 1.000.000 de elementos se resuelven en unas 20 comparaciones.
 */
public final class BinarySearch {

    private BinarySearch() {
    }

    public static int indexOf(int[] sorted, int target) {
        int low = 0;
        int high = sorted.length - 1;
        while (low <= high) {
            // low + (high - low) / 2 evita el desbordamiento de (low + high) / 2 con números grandes
            int middle = low + (high - low) / 2;
            if (sorted[middle] == target) {
                return middle;
            }
            if (sorted[middle] < target) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }
}
