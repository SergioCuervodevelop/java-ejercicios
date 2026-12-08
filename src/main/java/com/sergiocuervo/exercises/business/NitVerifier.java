package com.sergiocuervo.exercises.business;

/**
 * Dígito de verificación del NIT colombiano (algoritmo de la DIAN, módulo 11).
 * Ejemplo: NIT 800197268 → dígito 4 (800.197.268-4).
 *
 * <p>Cada dígito, de derecha a izquierda, se multiplica por un peso (3, 7, 13, 17, 19, ...).
 * Se suma todo y se toma el residuo entre 11: si es 0 o 1 ese es el dígito; si no, 11 - residuo.
 */
public final class NitVerifier {

    private static final int[] WEIGHTS = {3, 7, 13, 17, 19, 23, 29, 37, 41, 43, 47, 53, 59, 67, 71};

    private NitVerifier() {
    }

    public static int checkDigit(String nit) {
        String digits = nit.replace(".", "").replace(" ", "");
        if (!digits.matches("\\d{1,15}")) {
            throw new IllegalArgumentException("El NIT debe tener entre 1 y 15 dígitos");
        }
        int sum = 0;
        for (int i = 0; i < digits.length(); i++) {
            int digit = digits.charAt(digits.length() - 1 - i) - '0';
            sum += digit * WEIGHTS[i];
        }
        int remainder = sum % 11;
        return remainder < 2 ? remainder : 11 - remainder;
    }

    /** Valida un NIT completo con guion, por ejemplo "800.197.268-4". */
    public static boolean isValid(String nitWithCheckDigit) {
        String[] parts = nitWithCheckDigit.trim().split("-");
        if (parts.length != 2 || !parts[1].matches("\\d")) {
            return false;
        }
        try {
            return checkDigit(parts[0]) == Integer.parseInt(parts[1]);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
