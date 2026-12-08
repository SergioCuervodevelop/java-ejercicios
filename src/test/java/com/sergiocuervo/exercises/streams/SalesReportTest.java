package com.sergiocuervo.exercises.streams;

import com.sergiocuervo.exercises.streams.SalesReport.Sale;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class SalesReportTest {

    private static final LocalDate MONDAY = LocalDate.of(2026, 3, 2);
    private static final LocalDate TUESDAY = MONDAY.plusDays(1);

    private final SalesReport report = new SalesReport(List.of(
            new Sale(MONDAY, "Arroz", "Granos", 3, new BigDecimal("3200")),
            new Sale(MONDAY, "Café", "Bebidas", 1, new BigDecimal("9800")),
            new Sale(TUESDAY, "Arroz", "Granos", 2, new BigDecimal("3200")),
            new Sale(TUESDAY, "Gaseosa", "Bebidas", 4, new BigDecimal("5500")),
            new Sale(TUESDAY, "Lentejas", "Granos", 1, new BigDecimal("4100"))));

    @Test
    void calculatesTotal() {
        assertThat(report.total()).isEqualByComparingTo("51900");
    }

    @Test
    void groupsTotalByCategory() {
        assertThat(report.totalByCategory())
                .containsExactly(
                        org.assertj.core.api.Assertions.entry("Bebidas", new BigDecimal("31800")),
                        org.assertj.core.api.Assertions.entry("Granos", new BigDecimal("20100")));
    }

    @Test
    void findsTopProductsByUnits() {
        assertThat(report.topProductsByQuantity(2)).containsExactly("Arroz", "Gaseosa");
    }

    @Test
    void findsBestDay() {
        assertThat(report.bestDay()).contains(TUESDAY);
    }

    @Test
    void calculatesAverage() {
        assertThat(report.averageSale()).isEqualByComparingTo("10380.00");
        assertThat(new SalesReport(List.of()).averageSale()).isEqualByComparingTo("0");
    }

    @Test
    void filtersCategorySortedByTotal() {
        assertThat(report.byCategorySortedByTotal("bebidas"))
                .extracting(Sale::product)
                .containsExactly("Gaseosa", "Café");
    }
}
