package com.sergiocuervo.exercises.strings;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class StringExercisesTest {

    @ParameterizedTest
    @ValueSource(strings = {"Anita lava la tina", "Somos o no somos", "A mamá Roma le aviva el amor a papá y a papá Roma le aviva el amor a mamá", "", "x"})
    void detectsPalindromes(String text) {
        assertThat(Palindrome.isPalindrome(text)).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {"Hola mundo", "Java"})
    void detectsNonPalindromes(String text) {
        assertThat(Palindrome.isPalindrome(text)).isFalse();
    }

    @Test
    void nullIsNotPalindrome() {
        assertThat(Palindrome.isPalindrome(null)).isFalse();
    }

    @Test
    void groupsAnagramsKeepingOrder() {
        assertThat(AnagramGrouper.group(List.of("amor", "sol", "Roma", "mora", "los", "java")))
                .containsExactly(List.of("amor", "Roma", "mora"), List.of("sol", "los"), List.of("java"));
    }

    @Test
    void findsFirstUniqueCharacter() {
        assertThat(FirstUniqueCharacter.find("programacion")).contains('p');
        assertThat(FirstUniqueCharacter.find("aabbcc")).isEmpty();
    }

    @ParameterizedTest
    @CsvSource({
            "aaabccdddd, a3b1c2d4",
            "abc, abc",       // comprimido sería a1b1c1: más largo, se deja igual
            "aabb, aabb",     // a2b2 mide lo mismo: se deja igual
            "zzzzzz, z6"
    })
    void compressesRepeatedCharacters(String input, String expected) {
        assertThat(StringCompressor.compress(input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "'{[()]}', true",
            "'([)]', false",
            "'((', false",
            "'())', false",
            "'if (a[0] == b) { return; }', true",
            "'', true"
    })
    void validatesBrackets(String text, boolean expected) {
        assertThat(BalancedBrackets.isBalanced(text)).isEqualTo(expected);
    }
}
