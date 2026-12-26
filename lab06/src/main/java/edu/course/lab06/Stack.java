package edu.course.lab06;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Objects;

// ГЛАВНАЯ ЧАСТЬ ЛАБОРАТОРНОЙ РАБОТЫ: типизированный стек с правилом LIFO.
public final class Stack<T> {
    private final ArrayList<T> values = new ArrayList<>();

    public void push(T value) {
        values.add(Objects.requireNonNull(value, "value"));
    }

    public T pop() {
        ensureNotEmpty();
        return values.remove(values.size() - 1);
    }

    public T peek() {
        ensureNotEmpty();
        return values.get(values.size() - 1);
    }

    public int size() {
        return values.size();
    }

    public boolean isEmpty() {
        return values.isEmpty();
    }

    private void ensureNotEmpty() {
        if (values.isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
    }
}
