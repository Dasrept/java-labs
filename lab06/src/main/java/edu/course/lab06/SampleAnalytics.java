package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

// Аналитика показывает применение Map, Set, List и Comparator на AI-наблюдениях.
public final class SampleAnalytics {

    public Map<SampleStatus, Integer> countByStatus(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        Map<SampleStatus, Integer> counts = new EnumMap<>(SampleStatus.class);
        for (SampleStatus status : SampleStatus.values()) {
            counts.put(status, 0);
        }
        for (DataSample sample : samples) {
            Objects.requireNonNull(sample, "sample");
            counts.put(sample.getStatus(), counts.get(sample.getStatus()) + 1);
        }
        return counts;
    }

    public Set<String> uniqueSources(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        Set<String> sources = new LinkedHashSet<>();
        for (DataSample sample : samples) {
            Objects.requireNonNull(sample, "sample");
            sources.add(sample.getSource());
        }
        return sources;
    }

    public List<DataSample> sortedByFeatureCountAndId(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        List<DataSample> sorted = new ArrayList<>(samples);
        sorted.sort(Comparator.comparingInt(DataSample::getFeatureCount)
                .thenComparing(DataSample::getId));
        return sorted;
    }
}
