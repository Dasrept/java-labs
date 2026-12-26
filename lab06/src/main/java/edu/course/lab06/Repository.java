package edu.course.lab06;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

// Дополнительная часть: generic-хранилище сохраняет порядок добавления записей.
public final class Repository<ID, T> {
    private final Map<ID, T> items = new LinkedHashMap<>();

    public void save(ID id, T item) {
        items.put(Objects.requireNonNull(id, "id"), Objects.requireNonNull(item, "item"));
    }

    public T findById(ID id) {
        Objects.requireNonNull(id, "id");
        T item = items.get(id);
        if (item == null) {
            throw new NoSuchElementException("No item found for id: " + id);
        }
        return item;
    }

    public boolean containsId(ID id) {
        return items.containsKey(Objects.requireNonNull(id, "id"));
    }

    public boolean removeById(ID id) {
        return items.remove(Objects.requireNonNull(id, "id")) != null;
    }

    public int size() {
        return items.size();
    }

    public List<T> getAll() {
        return List.copyOf(items.values());
    }
}
