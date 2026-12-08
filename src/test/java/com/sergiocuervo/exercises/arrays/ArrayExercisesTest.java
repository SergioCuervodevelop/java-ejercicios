package com.sergiocuervo.exercises.arrays;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ArrayExercisesTest {

    @Test
    void twoSumFindsPair() {
        assertThat(TwoSum.find(new int[]{2, 7, 11, 15}, 9)).contains(new TwoSum.Pair(0, 1));
        assertThat(TwoSum.find(new int[]{3, 2, 4}, 6)).contains(new TwoSum.Pair(1, 2));
        assertThat(TwoSum.find(new int[]{1, 2, 3}, 100)).isEmpty();
    }

    @Test
    void twoSumDoesNotUseSameElementTwice() {
        assertThat(TwoSum.find(new int[]{3, 5}, 6)).isEmpty();
        assertThat(TwoSum.find(new int[]{3, 3}, 6)).contains(new TwoSum.Pair(0, 1));
    }

    @Test
    void kadaneFindsMaximumSum() {
        assertThat(MaxSubarray.maxSum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4})).isEqualTo(6);
        assertThat(MaxSubarray.maxSum(new int[]{-3, -1, -2})).isEqualTo(-1);
        assertThatThrownBy(() -> MaxSubarray.maxSum(new int[0])).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void movesZerosToTheEnd() {
        int[] numbers = {0, 1, 0, 3, 12};
        MoveZeros.moveZeros(numbers);
        assertThat(numbers).containsExactly(1, 3, 12, 0, 0);
    }

    @ParameterizedTest
    @CsvSource({"1, 0", "7, 3", "13, 6", "4, -1", "0, -1", "20, -1"})
    void binarySearchFindsPosition(int target, int expected) {
        int[] sorted = {1, 3, 5, 7, 9, 11, 13};
        assertThat(BinarySearch.indexOf(sorted, target)).isEqualTo(expected);
    }

    @Test
    void rotatesRight() {
        int[] numbers = {1, 2, 3, 4, 5};
        RotateArray.rotateRight(numbers, 2);
        assertThat(numbers).containsExactly(4, 5, 1, 2, 3);
    }

    @Test
    void rotationLargerThanLengthWrapsAround() {
        int[] numbers = {1, 2, 3};
        RotateArray.rotateRight(numbers, 4);
        assertThat(numbers).containsExactly(3, 1, 2);
    }
}
