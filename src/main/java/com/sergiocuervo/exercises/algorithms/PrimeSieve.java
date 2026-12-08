package com.sergiocuervo.exercises.algorithms;

import java.util.ArrayList;
import java.util.List;

/**
 * Números primos hasta un límite con la Criba de Eratóstenes.
 *
 * <p>En lugar de probar cada número, se tachan los múltiplos de cada primo empezando en p².
 * Tiempo O(n log log n), mucho más rápido que revisar uno por uno.
 */
public final class PrimeSieve {

    private PrimeSieve() {
    }

    public static List<Integer> primesUpTo(int limit) {
        List<Integer> primes = new ArrayList<>();
        if (limit < 2) {
            return primes;
        }
        boolean[] composite = new boolean[limit + 1];
        for (int p = 2; (long) p * p <= limit; p++) {
            if (!composite[p]) {
                for (int multiple = p * p; multiple <= limit; multiple += p) {
                    composite[multiple] = true;
                }
            }
        }
        for (int i = 2; i <= limit; i++) {
            if (!composite[i]) {
                primes.add(i);
            }
        }
        return primes;
    }

    /** Prueba individual: basta revisar divisores hasta la raíz cuadrada. O(√n). */
    public static boolean isPrime(long number) {
        if (number < 2) {
            return false;
        }
        for (long divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
