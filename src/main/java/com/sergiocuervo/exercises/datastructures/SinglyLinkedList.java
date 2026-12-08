package com.sergiocuervo.exercises.datastructures;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Lista enlazada simple con los ejercicios clásicos: invertir y encontrar el nodo del medio.
 */
public class SinglyLinkedList<T> {

    private static final class Node<T> {
        private final T value;
        private Node<T> next;

        private Node(T value) {
            this.value = value;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void add(T value) {
        Node<T> node = new Node<>(value);
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    /**
     * Invierte la lista cambiando los punteros, sin crear nodos nuevos. O(n) tiempo, O(1) memoria.
     */
    public void reverse() {
        Node<T> previous = null;
        Node<T> current = head;
        tail = head;
        while (current != null) {
            Node<T> next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    /**
     * Nodo del medio con dos punteros: "lento" avanza 1 y "rápido" avanza 2.
     * Cuando el rápido llega al final, el lento está en el medio. Una sola pasada.
     */
    public T middle() {
        if (head == null) {
            throw new NoSuchElementException("La lista está vacía");
        }
        Node<T> slow = head;
        Node<T> fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.value;
    }

    public List<T> toList() {
        List<T> values = new ArrayList<>(size);
        for (Node<T> node = head; node != null; node = node.next) {
            values.add(node.value);
        }
        return values;
    }

    public int size() {
        return size;
    }
}
