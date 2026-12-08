package com.sergiocuervo.exercises.datastructures;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Caché LRU (Least Recently Used) de capacidad fija: al llenarse elimina el elemento
 * que lleva más tiempo sin usarse.
 *
 * <p>Combina un HashMap (buscar en O(1)) con una lista doblemente enlazada (mover y quitar
 * en O(1)). El más reciente queda al inicio y el menos usado al final.
 * (En código real se puede usar LinkedHashMap con accessOrder=true; aquí se construye
 * a mano para mostrar cómo funciona.)
 */
public class LruCache<K, V> {

    private final class Node {
        private final K key;
        private V value;
        private Node previous;
        private Node next;

        private Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<K, Node> index = new HashMap<>();
    private final Node head = new Node(null, null); // nodos centinela: evitan revisar nulls
    private final Node tail = new Node(null, null);

    public LruCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero");
        }
        this.capacity = capacity;
        head.next = tail;
        tail.previous = head;
    }

    public Optional<V> get(K key) {
        Node node = index.get(key);
        if (node == null) {
            return Optional.empty();
        }
        moveToFront(node);
        return Optional.of(node.value);
    }

    public void put(K key, V value) {
        Node node = index.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }
        if (index.size() == capacity) {
            Node leastUsed = tail.previous;
            unlink(leastUsed);
            index.remove(leastUsed.key);
        }
        node = new Node(key, value);
        index.put(key, node);
        addFirst(node);
    }

    public int size() {
        return index.size();
    }

    private void moveToFront(Node node) {
        unlink(node);
        addFirst(node);
    }

    private void addFirst(Node node) {
        node.previous = head;
        node.next = head.next;
        head.next.previous = node;
        head.next = node;
    }

    private void unlink(Node node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
    }
}
