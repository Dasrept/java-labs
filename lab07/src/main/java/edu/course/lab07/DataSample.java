package edu.course.lab07;

import java.util.Objects;

/** Наблюдение с источником, меткой, статусом и числовыми признаками. */
public final class DataSample {
    private final String source;
    private final String label;
    private final SampleStatus status;
    private final double[] features;

    public DataSample(String source, String label, SampleStatus status, double[] features) {
        this.source = requireText(source, "source");
        this.label = requireText(label, "label");
        this.status = Objects.requireNonNull(status, "status");
        Objects.requireNonNull(features, "features");
        if (features.length == 0) {
            throw new IllegalArgumentException("Features cannot be empty");
        }
        this.features = features.clone();
        for (double feature : this.features) {
            if (!Double.isFinite(feature)) {
                throw new IllegalArgumentException("Features must be finite numbers");
            }
        }
    }

    public String getSource() {
        return source;
    }

    public String getLabel() {
        return label;
    }

    public SampleStatus getStatus() {
        return status;
    }

    public double[] getFeatures() {
        return features.clone();
    }

    public int featureCount() {
        return features.length;
    }

    private static String requireText(String value, String name) {
        Objects.requireNonNull(value, name);
        if (value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be blank");
        }
        return value;
    }
}
