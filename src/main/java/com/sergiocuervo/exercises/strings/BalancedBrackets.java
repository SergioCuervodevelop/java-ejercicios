package com.sergiocuervo.exercises.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * Valida que (), [] y {} estén bien abiertos y cerrados. Ejemplo: "{[()]}" → true, "([)]" → false.
 *
 * <p>Enfoque: una pila. Cada apertura se apila; cada cierre debe coincidir con la cima.
 * Al final la pila debe quedar vacía. Tiempo O(n), memoria O(n).
 */
public final class BalancedBrackets {

    private static final Map<Character, Character> PAIRS = Map.of(')', '(', ']', '[', '}', '{');

    private BalancedBrackets() {
    }

    public static boolean isBalanced(String text) {
        // ArrayDeque es la pila recomendada en Java (Stack es antigua y sincronizada)
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (PAIRS.containsValue(c)) {
                stack.push(c);
            } else if (PAIRS.containsKey(c)) {
                if (stack.isEmpty() || stack.pop() != PAIRS.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
