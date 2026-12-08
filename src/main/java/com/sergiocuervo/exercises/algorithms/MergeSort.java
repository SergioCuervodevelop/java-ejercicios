package com.sergiocuervo.exercises.algorithms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Ordenamiento por mezcla (divide y vencerás), genérico con Comparator.
 *
 * <p>Divide la lista en mitades, ordena cada una y las mezcla. Siempre O(n log n),
 * es estable (los iguales conservan su orden) y usa O(n) de memoria extra.
 */
public final class MergeSort {

    private MergeSort() {
    }

    public static <T> List<T> sort(List<T> items, Comparator<? super T> comparator) {
        if (items.size() <= 1) {
            return new ArrayList<>(items);
        }
        int middle = items.size() / 2;
        List<T> left = sort(items.subList(0, middle), comparator);
        List<T> right = sort(items.subList(middle, items.size()), comparator);
        return merge(left, right, comparator);
    }

    private static <T> List<T> merge(List<T> left, List<T> right, Comparator<? super T> comparator) {
        List<T> merged = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            // <= mantiene el orden original de los iguales (estabilidad)
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                merged.add(left.get(i++));
            } else {
                merged.add(right.get(j++));
            }
        }
        merged.addAll(left.subList(i, left.size()));
        merged.addAll(right.subList(j, right.size()));
        return merged;
    }
}
