package com.sergiocuervo.exercises.strings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Agrupa palabras que son anagramas entre sí.
 * Ejemplo: ["amor", "roma", "mora", "sol", "los"] → [[amor, roma, mora], [sol, los]].
 *
 * <p>Enfoque: dos palabras son anagramas si al ordenar sus letras quedan iguales;
 * esa palabra ordenada es la clave de un mapa. Tiempo O(n · k log k), k = largo de palabra.
 */
public final class AnagramGrouper {

    private AnagramGrouper() {
    }

    public static List<List<String>> group(List<String> words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toLowerCase().toCharArray();
            Arrays.sort(letters);
            groups.computeIfAbsent(new String(letters), key -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }
}
