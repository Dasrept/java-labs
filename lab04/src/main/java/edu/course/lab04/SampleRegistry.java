package edu.course.lab04;

import java.util.HashMap;
import java.util.Objects;

// Обёртка над стандартной HashMap для записей DataSample.
public final class SampleRegistry {
    private final HashMap<SampleId, DataSample> samples = new HashMap<>();

    // Добавляет запись или заменяет значение для существующего ключа.
    public DataSample put(SampleId id, DataSample sample) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(sample, "sample");
        return samples.put(id, sample);
    }

    // Получает запись по идентификатору.
    public DataSample get(SampleId id) {
        Objects.requireNonNull(id, "id");
        return samples.get(id);
    }

    // Удаляет запись и возвращает удалённое значение.
    public DataSample remove(SampleId id) {
        Objects.requireNonNull(id, "id");
        return samples.remove(id);
    }

    // Проверяет наличие идентификатора.
    public boolean containsKey(SampleId id) {
        Objects.requireNonNull(id, "id");
        return samples.containsKey(id);
    }

    // Возвращает количество записей в реестре.
    public int size() {
        return samples.size();
    }
}

