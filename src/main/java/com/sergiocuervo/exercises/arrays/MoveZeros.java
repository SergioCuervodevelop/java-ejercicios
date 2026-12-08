package com.sergiocuervo.exercises.arrays;

/**
 * Mueve los ceros al final conservando el orden del resto, sin crear otro arreglo.
 * Ejemplo: [0, 1, 0, 3, 12] → [1, 3, 12, 0, 0].
 *
 * <p>Enfoque: un índice de escritura que avanza solo con los no-cero; luego se rellena
 * con ceros. Tiempo O(n), memoria O(1) (modifica el arreglo recibido).
 */
public final class MoveZeros {

    private MoveZeros() {
    }

    public static void moveZeros(int[] numbers) {
        int write = 0;
        for (int number : numbers) {
            if (number != 0) {
                numbers[write++] = number;
            }
        }
        while (write < numbers.length) {
            numbers[write++] = 0;
        }
    }
}
