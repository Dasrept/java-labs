package edu.course.lab06;

import java.util.Objects;

// Локальная модель наблюдения для аналитики этого независимого Maven-модуля.
public final class DataSample {
    private final String id;
    private final String label;
    private final String source;
    private final int featureCount;
    private final SampleStatus status;

    public DataSample(String id, String label, String source, int featureCount, SampleStatus status) {
        this.id = requireText(id, "id");
        this.label = requireText(label, "label");
        this.source = requireText(source, "source");
        if (featureCount <= 0) {
            throw new IllegalArgumentException("featureCount must be greater than zero");
        }
        this.featureCount = featureCount;
        this.status = Objects.requireNonNull(status, "status");
    }

    private static String requireText(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(name + " must not be blank");
        }
        return value;
    }

    public String getId() { return id; }
    public String getLabel() { return label; }
    public String getSource() { return source; }
    public int getFeatureCount() { return featureCount; }
    public SampleStatus getStatus() { return status; }

    @Override
    public String toString() {
        return "DataSample{id='" + id + "', label='" + label + "', source='" + source
                + "', featureCount=" + featureCount + ", status=" + status + "}";
    }
}
