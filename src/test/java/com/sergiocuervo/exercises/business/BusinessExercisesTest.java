package com.sergiocuervo.exercises.business;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BusinessExercisesTest {

    @Test
    void breaksChangeIntoFewestBillsAndCoins() {
        assertThat(CashChange.breakdown(87_300)).containsExactly(
                Map.entry(50_000, 1), Map.entry(20_000, 1), Map.entry(10_000, 1),
                Map.entry(5_000, 1), Map.entry(2_000, 1), Map.entry(200, 1), Map.entry(100, 1));
    }

    @Test
    void usesSeveralOfTheSameDenomination() {
        assertThat(CashChange.breakdown(300_150)).containsExactly(
                Map.entry(100_000, 3), Map.entry(100, 1), Map.entry(50, 1));
        assertThat(CashChange.breakdown(0)).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(ints = {-100, 75})
    void rejectsInvalidAmounts(int amount) {
        assertThatThrownBy(() -> CashChange.breakdown(amount)).isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @CsvSource({
            "800197268, 4",     // DIAN
            "890903938, 8",
            "860034313, 7",
            "899.999.034, 1"
    })
    void calculatesNitCheckDigit(String nit, int expected) {
        assertThat(NitVerifier.checkDigit(nit)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "800.197.268-4, true",
            "800197268-5, false",
            "800197268, false",
            "abc-1, false"
    })
    void validatesFullNit(String nit, boolean expected) {
        assertThat(NitVerifier.isValid(nit)).isEqualTo(expected);
    }
}
