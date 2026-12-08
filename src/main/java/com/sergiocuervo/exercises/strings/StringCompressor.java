package com.sergiocuervo.exercises.strings;

/**
 * Comprime letras repetidas seguidas: "aaabccdddd" → "a3b1c2d4".
 * Si el resultado no es más corto que el original, devuelve el original.
 *
 * <p>Enfoque: recorrer una vez contando repeticiones consecutivas con StringBuilder
 * (concatenar con + en un ciclo crea un String nuevo en cada vuelta). Tiempo O(n).
 */
public final class StringCompressor {

    private StringCompressor() {
    }

    public static String compress(String text) {
        if (text == null || text.length() < 2) {
            return text;
        }
        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 1; i <= text.length(); i++) {
            if (i < text.length() && text.charAt(i) == text.charAt(i - 1)) {
                count++;
            } else {
                result.append(text.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        return result.length() < text.length() ? result.toString() : text;
    }
}
