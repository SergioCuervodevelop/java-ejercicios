package com.sergiocuervo.exercises.algorithms;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigInteger;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AlgorithmsTest {

    @ParameterizedTest
    @CsvSource({"0, 0", "1, 1", "2, 1", "10, 55", "20, 6765"})
    void allFibonacciVersionsAgree(int n, long expected) {
        assertThat(Fibonacci.recursive(n)).isEqualTo(expected);
        assertThat(Fibonacci.memoized(n)).isEqualTo(expected);
        assertThat(Fibonacci.iterative(n)).isEqualTo(BigInteger.valueOf(expected));
    }

    @Test
    void iterativeFibonacciHandlesNumbersBeyondLong() {
        assertThat(Fibonacci.iterative(100)).isEqualTo(new BigInteger("354224848179261915075"));
    }

    @Test
    void fibonacciRejectsNegative() {
        assertThatThrownBy(() -> Fibonacci.memoized(-1)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void sieveFindsPrimes() {
        assertThat(PrimeSieve.primesUpTo(30)).containsExactly(2, 3, 5, 7, 11, 13, 17, 19, 23, 29);
        assertThat(PrimeSieve.primesUpTo(1)).isEmpty();
        assertThat(PrimeSieve.primesUpTo(100_000)).hasSize(9592);
    }

    @Test
    void checksSinglePrime() {
        assertThat(PrimeSieve.isPrime(97)).isTrue();
        assertThat(PrimeSieve.isPrime(1)).isFalse();
        assertThat(PrimeSieve.isPrime(2_147_483_647L)).isTrue();
    }

    @Test
    void mergeSortSortsNumbers() {
        assertThat(MergeSort.sort(List.of(5, 2, 9, 1, 5, 6), Comparator.naturalOrder()))
                .containsExactly(1, 2, 5, 5, 6, 9);
        assertThat(MergeSort.sort(List.<Integer>of(), Comparator.naturalOrder())).isEmpty();
    }

    @Test
    void mergeSortIsStable() {
        record Person(String name, int age) {
        }
        List<Person> people = List.of(new Person("Ana", 30), new Person("Luis", 25),
                new Person("Sara", 30), new Person("Juan", 25));

        List<Person> sorted = MergeSort.sort(people, Comparator.comparingInt(Person::age));

        // Los de la misma edad conservan el orden original
        assertThat(sorted).extracting(Person::name).containsExactly("Luis", "Juan", "Ana", "Sara");
    }
}
