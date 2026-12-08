package com.sergiocuervo.exercises.arrays;

/**
 * Suma máxima de un subarreglo contiguo (algoritmo de Kadane).
 * Ejemplo: [-2, 1, -3, 4, -1, 2, 1, -5, 4] → 6 (el tramo [4, -1, 2, 1]).
 *
 * <p>Uso real: el mejor periodo de ganancias seguidas en un reporte de ventas diarias.
 * Enfoque: en cada posición decidir si conviene seguir el tramo actual o empezar uno nuevo.
 * Tiempo O(n), memoria O(1).
 */
public final class MaxSubarray {

    private MaxSubarray() {
    }

    public static int maxSum(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("El arreglo no puede estar vacío");
        }
        int current = numbers[0];
        int best = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            current = Math.max(numbers[i], current + numbers[i]);
            best = Math.max(best, current);
        }
        return best;
    }
}
