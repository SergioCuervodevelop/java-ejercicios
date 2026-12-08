package com.sergiocuervo.exercises.datastructures;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DataStructuresTest {

    @Test
    void stackIsLastInFirstOutAndGrows() {
        ArrayStack<Integer> stack = new ArrayStack<>();
        for (int i = 1; i <= 10; i++) {
            stack.push(i);
        }
        assertThat(stack.size()).isEqualTo(10);
        assertThat(stack.pop()).isEqualTo(10);
        assertThat(stack.peek()).isEqualTo(9);
    }

    @Test
    void emptyStackThrows() {
        assertThatThrownBy(() -> new ArrayStack<String>().pop()).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void queueIsFirstInFirstOut() {
        QueueWithTwoStacks<String> queue = new QueueWithTwoStacks<>();
        queue.enqueue("a");
        queue.enqueue("b");
        assertThat(queue.dequeue()).isEqualTo("a");
        queue.enqueue("c");
        assertThat(queue.dequeue()).isEqualTo("b");
        assertThat(queue.dequeue()).isEqualTo("c");
        assertThatThrownBy(queue::dequeue).isInstanceOf(NoSuchElementException.class);
    }

    @Test
    void linkedListReversesInPlace() {
        SinglyLinkedList<Integer> list = listOf(1, 2, 3, 4);
        list.reverse();
        assertThat(list.toList()).containsExactly(4, 3, 2, 1);

        list.add(0); // el tail debe quedar bien actualizado después de invertir
        assertThat(list.toList()).containsExactly(4, 3, 2, 1, 0);
    }

    @Test
    void linkedListFindsMiddle() {
        assertThat(listOf(1, 2, 3, 4, 5).middle()).isEqualTo(3);
        assertThat(listOf(1, 2, 3, 4).middle()).isEqualTo(2);
        assertThat(listOf(7).middle()).isEqualTo(7);
    }

    @Test
    void lruEvictsLeastRecentlyUsed() {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.get("a");          // "a" pasa a ser el más reciente
        cache.put("c", 3);       // se elimina "b"

        assertThat(cache.get("b")).isEmpty();
        assertThat(cache.get("a")).contains(1);
        assertThat(cache.get("c")).contains(3);
        assertThat(cache.size()).isEqualTo(2);
    }

    @Test
    void lruUpdatesExistingKeyWithoutEvicting() {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("a", 10);

        assertThat(cache.size()).isEqualTo(2);
        assertThat(cache.get("a")).contains(10);
        assertThat(cache.get("b")).contains(2);
    }

    @SafeVarargs
    private static <T> SinglyLinkedList<T> listOf(T... values) {
        SinglyLinkedList<T> list = new SinglyLinkedList<>();
        for (T value : values) {
            list.add(value);
        }
        return list;
    }
}
