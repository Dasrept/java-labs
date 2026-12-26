package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/** Аналитические операции над наблюдениями, реализованные последовательными stream-конвейерами. */
public final class DataAnalytics {

    public List<DataSample> filterByStatus(List<DataSample> samples, SampleStatus status) {
        Objects.requireNonNull(samples, "samples");
        Objects.requireNonNull(status, "status");
        return samples.stream()
                .filter(sample -> sample.getStatus() == status)
                .toList();
    }

    public List<String> sortedNormalizedLabels(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .map(DataSample::getLabel)
                .map(String::trim)
                .map(label -> label.toLowerCase(Locale.ROOT))
                .distinct()
                .sorted()
                .toList();
    }

    public Map<String, Long> countByLabel(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .map(DataSample::getLabel)
                .map(String::trim)
                .map(label -> label.toLowerCase(Locale.ROOT))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    public Optional<DataSample> sampleWithMostFeatures(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .max(Comparator.comparingInt(DataSample::featureCount));
    }

    public List<DataSample> sortedByFeatureCountThenSource(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .sorted(Comparator.comparingInt(DataSample::featureCount)
                        .thenComparing(DataSample::getSource))
                .toList();
    }
}
