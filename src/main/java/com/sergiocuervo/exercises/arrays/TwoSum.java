package com.sergiocuervo.exercises.arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Encuentra las posiciones de dos números que sumen un objetivo.
 * Ejemplo: [2, 7, 11, 15], objetivo 9 → (0, 1).
 *
 * <p>Fuerza bruta: dos ciclos, O(n²). Mejor: un HashMap con los números ya vistos;
 * para cada número se busca su complemento (objetivo - número) en O(1). Total O(n).
 */
public final class TwoSum {

    private TwoSum() {
    }

    public static Optional<Pair> find(int[] numbers, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            Integer complementIndex = seen.get(target - numbers[i]);
            if (complementIndex != null) {
                return Optional.of(new Pair(complementIndex, i));
            }
            seen.put(numbers[i], i);
        }
        return Optional.empty();
    }

    public record Pair(int first, int second) {
    }
}
