package edu.course.lab04;

import java.util.Objects;

// Модель наблюдения: подпись и массив числовых признаков.
public final class DataSample {
    private final String label;
    private final double[] features;

    // Проверяет данные и копирует массив, чтобы защитить внутреннее состояние.
    public DataSample(String label, double[] features) {
        Objects.requireNonNull(label, "label");
        if (label.isBlank()) {
            throw new IllegalArgumentException("Label cannot be blank");
        }
        Objects.requireNonNull(features, "features");
        if (features.length == 0) {
            throw new IllegalArgumentException("Features cannot be empty");
        }
        this.label = label;
        this.features = features.clone();
        for (double feature : this.features) {
            if (!Double.isFinite(feature)) {
                throw new IllegalArgumentException("Features must be finite numbers");
            }
        }
    }

    // Getter: возвращает подпись наблюдения.
    public String getLabel() {
        return label;
    }

    // Getter возвращает копию массива, чтобы его нельзя было изменить снаружи.
    public double[] getFeatures() {
        return features.clone();
    }
}

