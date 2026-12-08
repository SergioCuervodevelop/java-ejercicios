package com.sergiocuervo.exercises.streams;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/**
 * Reportes sobre una lista de ventas usando la API de Streams (groupingBy, reducing, sorted, limit).
 */
public final class SalesReport {

    private final List<Sale> sales;

    public SalesReport(List<Sale> sales) {
        this.sales = List.copyOf(sales);
    }

    public BigDecimal total() {
        return sales.stream().map(Sale::total).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Total vendido por categoría, ordenado alfabéticamente (TreeMap). */
    public Map<String, BigDecimal> totalByCategory() {
        return sales.stream().collect(Collectors.groupingBy(
                Sale::category,
                TreeMap::new,
                Collectors.reducing(BigDecimal.ZERO, Sale::total, BigDecimal::add)));
    }

    /** Los n productos con más unidades vendidas (en empate, por nombre). */
    public List<String> topProductsByQuantity(int n) {
        Map<String, Integer> units = sales.stream()
                .collect(Collectors.groupingBy(Sale::product, Collectors.summingInt(Sale::quantity)));
        return units.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(n)
                .map(Map.Entry::getKey)
                .toList();
    }

    /** Día con mayores ventas. */
    public Optional<LocalDate> bestDay() {
        return sales.stream()
                .collect(Collectors.groupingBy(Sale::date,
                        Collectors.reducing(BigDecimal.ZERO, Sale::total, BigDecimal::add)))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    /** Promedio por venta, redondeado a 2 decimales. */
    public BigDecimal averageSale() {
        if (sales.isEmpty()) {
            return BigDecimal.ZERO;
        }
        return total().divide(BigDecimal.valueOf(sales.size()), 2, RoundingMode.HALF_UP);
    }

    /** Ventas de una categoría, de mayor a menor valor. */
    public List<Sale> byCategorySortedByTotal(String category) {
        return sales.stream()
                .filter(sale -> sale.category().equalsIgnoreCase(category))
                .sorted(Comparator.comparing(Sale::total).reversed())
                .toList();
    }

    public record Sale(LocalDate date, String product, String category, int quantity, BigDecimal unitPrice) {

        public BigDecimal total() {
            return unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
    }
}
