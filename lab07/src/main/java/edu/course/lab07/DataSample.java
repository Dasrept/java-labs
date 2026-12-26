package edu.course.lab07;

import java.util.Objects;

/**
 * Одно наблюдение из набора данных: источник, метка, статус и числовые признаки.
 * Массив копируется при создании и при чтении, чтобы его нельзя было изменить снаружи.
 */
public final class DataSample {
    private final String source;
    private final String label;
    private final SampleStatus status;
    private final double[] features;

    /** Проверяет поля наблюдения и сохраняет собственную копию массива признаков. */
    public DataSample(String source, String label, SampleStatus status, double[] features) {
        this.source = requireText(source, "source");
        this.label = requireText(label, "label");
        this.status = Objects.requireNonNull(status, "status");
        Objects.requireNonNull(features, "features");
        if (features.length == 0) {
            throw new IllegalArgumentException("Features cannot be empty");
        }
        // Копируем вход, чтобы последующие изменения исходного массива не меняли объект.
        this.features = features.clone();
        // В признаках допускаются только обычные конечные числа, без NaN и бесконечности.
        for (double feature : this.features) {
            if (!Double.isFinite(feature)) {
                throw new IllegalArgumentException("Features must be finite numbers");
            }
        }
    }

    /** Возвращает источник наблюдения. */
    public String getSource() {
        return source;
    }

    /** Возвращает категорию или метку наблюдения. */
    public String getLabel() {
        return label;
    }

    /** Возвращает текущее состояние наблюдения. */
    public SampleStatus getStatus() {
        return status;
    }

    /** Возвращает копию признаков, чтобы вызывающий код не менял внутренний массив. */
    public double[] getFeatures() {
        return features.clone();
    }

    /** Возвращает число признаков, используемое аналитикой как числовой показатель. */
    public int featureCount() {
        return features.length;
    }

    /** Общая проверка текстовых полей: значение должно существовать и содержать текст. */
    private static String requireText(String value, String name) {
        Objects.requireNonNull(value, name);
        if (value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be blank");
        }
        return value;
    }
}
