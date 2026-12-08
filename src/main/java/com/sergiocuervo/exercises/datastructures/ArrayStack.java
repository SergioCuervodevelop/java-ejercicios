package com.sergiocuervo.exercises.datastructures;

import java.util.Arrays;
import java.util.NoSuchElementException;

/**
 * Pila genérica (LIFO: el último en entrar es el primero en salir) sobre un arreglo que crece.
 *
 * <p>push y pop son O(1) amortizado: cuando el arreglo se llena se duplica su tamaño,
 * así el costo de copiar se reparte entre muchas inserciones.
 */
public class ArrayStack<T> {

    private Object[] elements = new Object[4];
    private int size;

    public void push(T element) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, size * 2);
        }
        elements[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        T top = peek();
        // Se borra la referencia para que el recolector de basura pueda liberar el objeto
        elements[--size] = null;
        return top;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("La pila está vacía");
        }
        return (T) elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
