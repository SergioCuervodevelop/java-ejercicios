package com.sergiocuervo.exercises.business;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Calcula cómo entregar las vueltas con la menor cantidad de billetes y monedas colombianos.
 * Ejemplo: 87.300 → 1 de 50.000, 1 de 20.000, 1 de 10.000, 1 de 5.000, 1 de 2.000, 1 moneda de 200 y 1 de 100.
 *
 * <p>Enfoque voraz (greedy): tomar siempre la denominación más grande posible. Funciona porque
 * las denominaciones del peso son "canónicas" (cada una es múltiplo cómodo de las menores);
 * con denominaciones arbitrarias haría falta programación dinámica.
 */
public final class CashChange {

    /** Billetes y monedas en circulación, de mayor a menor. */
    static final List<Integer> DENOMINATIONS =
            List.of(100_000, 50_000, 20_000, 10_000, 5_000, 2_000, 1_000, 500, 200, 100, 50);

    private CashChange() {
    }

    public static Map<Integer, Integer> breakdown(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("El valor no puede ser negativo");
        }
        if (amount % 50 != 0) {
            throw new IllegalArgumentException("El valor debe ser múltiplo de 50 (la moneda más pequeña)");
        }
        Map<Integer, Integer> result = new LinkedHashMap<>();
        int remaining = amount;
        for (int denomination : DENOMINATIONS) {
            int count = remaining / denomination;
            if (count > 0) {
                result.put(denomination, count);
                remaining -= count * denomination;
            }
        }
        return result;
    }
}
