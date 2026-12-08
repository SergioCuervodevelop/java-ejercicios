package com.sergiocuervo.exercises.strings;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Devuelve el primer carácter que aparece una sola vez. Ejemplo: "programacion" → 'p'.
 *
 * <p>Enfoque: contar apariciones en un LinkedHashMap (conserva el orden de inserción)
 * y devolver el primero con conteo 1. Tiempo O(n), memoria O(k) caracteres distintos.
 */
public final class FirstUniqueCharacter {

    private FirstUniqueCharacter() {
    }

    public static Optional<Character> find(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char c : text.toCharArray()) {
            counts.merge(c, 1, Integer::sum);
        }
        return counts.entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst();
    }
}
