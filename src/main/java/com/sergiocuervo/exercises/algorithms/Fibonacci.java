package com.sergiocuervo.exercises.algorithms;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

/**
 * Tres formas de calcular Fibonacci (0, 1, 1, 2, 3, 5, 8, ...) para comparar su costo.
 */
public final class Fibonacci {

    private Fibonacci() {
    }

    /** Recursiva directa: O(2^n). Recalcula los mismos valores muchas veces; con n=45 ya tarda segundos. */
    public static long recursive(int n) {
        validate(n);
        return n < 2 ? n : recursive(n - 1) + recursive(n - 2);
    }

    /** Recursiva con memoización: guarda cada resultado la primera vez. O(n). */
    public static long memoized(int n) {
        validate(n);
        return memoized(n, new HashMap<>());
    }

    private static long memoized(int n, Map<Integer, Long> cache) {
        if (n < 2) {
            return n;
        }
        Long cached = cache.get(n);
        if (cached != null) {
            return cached;
        }
        long result = memoized(n - 1, cache) + memoized(n - 2, cache);
        cache.put(n, result);
        return result;
    }

    /** Iterativa: O(n) tiempo y O(1) memoria. BigInteger porque desde n=93 el resultado no cabe en long. */
    public static BigInteger iterative(int n) {
        validate(n);
        BigInteger previous = BigInteger.ZERO;
        BigInteger current = BigInteger.ONE;
        if (n == 0) {
            return previous;
        }
        for (int i = 2; i <= n; i++) {
            BigInteger next = previous.add(current);
            previous = current;
            current = next;
        }
        return current;
    }

    private static void validate(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n no puede ser negativo");
        }
    }
}
