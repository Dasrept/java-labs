package edu.course.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class RepositoryTest {
    @Test
    void savesAndFindsTypedItems() {
        Repository<String, Integer> repository = new Repository<>();
        repository.save("answer", 42);

        assertEquals(42, repository.findById("answer"));
        assertTrue(repository.containsId("answer"));
    }

    @Test
    void keepsInsertionOrderAndReplacesExistingId() {
        Repository<Integer, String> repository = new Repository<>();
        repository.save(1, "one");
        repository.save(2, "two");
        repository.save(1, "updated");

        assertEquals(List.of("updated", "two"), repository.getAll());
        assertEquals(2, repository.size());
    }

    @Test
    void removesItemsAndReportsMissingId() {
        Repository<String, String> repository = new Repository<>();
        repository.save("a", "value");

        assertTrue(repository.removeById("a"));
        assertFalse(repository.containsId("a"));
        assertFalse(repository.removeById("missing"));
        assertThrows(NoSuchElementException.class, () -> repository.findById("missing"));
    }
}
