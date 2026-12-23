package edu.course.lab04;

import java.util.Objects;

// Неизменяемый ключ: имя набора данных и номер наблюдения.
public final class SampleId {
    private final String datasetName;
    private final int observationNumber;

    // Проверяет поля и создаёт корректный идентификатор.
    public SampleId(String datasetName, int observationNumber) {
        Objects.requireNonNull(datasetName, "datasetName");
        if (datasetName.isBlank()) {
            throw new IllegalArgumentException("Dataset name cannot be blank");
        }
        if (observationNumber <= 0) {
            throw new IllegalArgumentException("Observation number must be positive");
        }
        this.datasetName = datasetName;
        this.observationNumber = observationNumber;
    }

    // Getter: возвращает имя набора данных.
    public String getDatasetName() {
        return datasetName;
    }

    // Getter: возвращает номер наблюдения.
    public int getObservationNumber() {
        return observationNumber;
    }

    // Ключи равны, если совпадают оба поля идентификатора.
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        SampleId other = (SampleId) object;
        return observationNumber == other.observationNumber
                && datasetName.equals(other.datasetName);
    }

    // Равные ключи обязаны иметь одинаковый хеш-код для HashMap.
    @Override
    public int hashCode() {
        return Objects.hash(datasetName, observationNumber);
    }
}

