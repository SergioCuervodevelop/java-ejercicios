package com.sergiocuervo.exercises.strings;

import java.text.Normalizer;

/**
 * Indica si un texto es palíndromo, ignorando espacios, signos, mayúsculas y tildes.
 * Ejemplo: "Anita lava la tina" → true.
 *
 * <p>Enfoque: dos índices que avanzan desde los extremos hacia el centro saltando
 * lo que no es letra o número. Tiempo O(n), memoria O(n) por la normalización de tildes.
 */
public final class Palindrome {

    private Palindrome() {
    }

    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        String clean = removeAccents(text).toLowerCase();
        int left = 0;
        int right = clean.length() - 1;
        while (left < right) {
            if (!Character.isLetterOrDigit(clean.charAt(left))) {
                left++;
            } else if (!Character.isLetterOrDigit(clean.charAt(right))) {
                right--;
            } else if (clean.charAt(left++) != clean.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    /** "canción" → "cancion": separa la tilde de la letra (NFD) y la elimina. */
    static String removeAccents(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD).replaceAll("\\p{M}", "");
    }
}
