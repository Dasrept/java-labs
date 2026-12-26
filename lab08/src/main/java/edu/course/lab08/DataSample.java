package edu.course.lab08;

import java.util.Objects;

/** Независимая часть набора данных для примера конкурентной обработки. */
public final class DataSample {
    private final String label;
    private final double[] features;

    public DataSample(String label, double[] features) {
        Objects.requireNonNull(label, "label");
        if (label.isBlank()) {
            throw new IllegalArgumentException("label cannot be blank");
        }
        Objects.requireNonNull(features, "features");
        if (features.length == 0) {
            throw new IllegalArgumentException("features cannot be empty");
        }
        this.label = label;
        this.features = features.clone();
        for (double feature : this.features) {
            if (!Double.isFinite(feature)) {
                throw new IllegalArgumentException("features must be finite");
            }
        }
    }

    public String getLabel() {
        return label;
    }

    public double[] getFeatures() {
        return features.clone();
    }
}
