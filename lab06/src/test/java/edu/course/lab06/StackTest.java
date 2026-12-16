package edu.course.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class StackTest {
    @Test
    void startsEmpty() {
        Stack<String> stack = new Stack<>();

        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void worksAsLastInFirstOutForStrings() {
        Stack<String> stack = new Stack<>();
        stack.push("first");
        stack.push("last");

        assertEquals("last", stack.pop());
        assertEquals("first", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void worksWithIntegerType() {
        Stack<Integer> stack = new Stack<>();
        stack.push(7);

        assertEquals(7, stack.pop());
    }

    @Test
    void peekDoesNotRemoveTopElement() {
        Stack<String> stack = new Stack<>();
        stack.push("top");

        assertEquals("top", stack.peek());
        assertEquals(1, stack.size());
        assertFalse(stack.isEmpty());
    }

    @Test
    void popAndPeekThrowOnEmptyStack() {
        Stack<String> stack = new Stack<>();

        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void rejectsNullValues() {
        Stack<String> stack = new Stack<>();

        assertThrows(NullPointerException.class, () -> stack.push(null));
        assertTrue(stack.isEmpty());
    }
}
