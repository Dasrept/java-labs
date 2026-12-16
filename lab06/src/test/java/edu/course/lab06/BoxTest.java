package edu.course.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BoxTest {
    @Test
    void storesAndChangesString() {
        Box<String> box = new Box<>("first");
        box.set("second");

        assertEquals("second", box.get());
    }

    @Test
    void storesInteger() {
        Box<Integer> box = new Box<>(42);

        assertEquals(42, box.get());
    }

    // Не компилируется специально: параметр типа не разрешает положить int в Box<String>.
    // Box<String> textBox = new Box<>("text");
    // textBox.set(42);
}
