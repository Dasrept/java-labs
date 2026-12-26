package edu.course.lab08;

import java.util.Objects;

/**
 * Независимая часть ИИ-набора для примера конкурентной обработки.
 * Каждый объект содержит метку и собственный массив числовых признаков.
 */
public final class DataSample {
    private final String label;
    private final double[] features;

    /** Проверяет данные и копирует признаки, чтобы задачи безопасно читали объект. */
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
        // Отделяем сохранённые признаки от массива, который передал вызывающий код.
        this.features = features.clone();
        for (double feature : this.features) {
            if (!Double.isFinite(feature)) {
                throw new IllegalArgumentException("features must be finite");
            }
        }
    }

    /** Возвращает метку части набора. */
    public String getLabel() {
        return label;
    }

    /** Возвращает копию признаков, не раскрывая изменяемый внутренний массив. */
    public double[] getFeatures() {
        return features.clone();
    }
}
