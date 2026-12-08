package com.sergiocuervo.exercises.arrays;

/**
 * Rota un arreglo k posiciones a la derecha. Ejemplo: [1,2,3,4,5], k=2 → [4,5,1,2,3].
 *
 * <p>Enfoque de las tres inversiones: invertir todo, luego invertir los primeros k
 * y luego el resto. Tiempo O(n), memoria O(1).
 */
public final class RotateArray {

    private RotateArray() {
    }

    public static void rotateRight(int[] numbers, int k) {
        if (numbers.length == 0) {
            return;
        }
        int steps = k % numbers.length;
        reverse(numbers, 0, numbers.length - 1);
        reverse(numbers, 0, steps - 1);
        reverse(numbers, steps, numbers.length - 1);
    }

    private static void reverse(int[] numbers, int from, int to) {
        while (from < to) {
            int temp = numbers[from];
            numbers[from++] = numbers[to];
            numbers[to--] = temp;
        }
    }
}
