package com.sergiocuervo.exercises.datastructures;

import java.util.NoSuchElementException;

/**
 * Cola (FIFO) construida con dos pilas.
 *
 * <p>Se encola en "entrada". Al desencolar, si "salida" está vacía se pasan todos los
 * elementos de entrada a salida, lo que invierte el orden y deja el más antiguo arriba.
 * Cada elemento se mueve una sola vez, así que enqueue y dequeue son O(1) amortizado.
 */
public class QueueWithTwoStacks<T> {

    private final ArrayStack<T> inbox = new ArrayStack<>();
    private final ArrayStack<T> outbox = new ArrayStack<>();

    public void enqueue(T element) {
        inbox.push(element);
    }

    public T dequeue() {
        if (outbox.isEmpty()) {
            if (inbox.isEmpty()) {
                throw new NoSuchElementException("La cola está vacía");
            }
            while (!inbox.isEmpty()) {
                outbox.push(inbox.pop());
            }
        }
        return outbox.pop();
    }

    public int size() {
        return inbox.size() + outbox.size();
    }
}
