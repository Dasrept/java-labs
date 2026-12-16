package edu.course.lab06;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

class SampleAnalyticsTest {
    private final SampleAnalytics analytics = new SampleAnalytics();

    @Test
    void countsSamplesByEveryStatus() {
        List<DataSample> samples = samples();

        assertEquals(Map.of(SampleStatus.NEW, 1, SampleStatus.READY, 2),
                analytics.countByStatus(samples));
    }

    @Test
    void returnsUniqueSourcesInFirstSeenOrder() {
        List<DataSample> samples = samples();

        assertEquals(new LinkedHashSet<>(List.of("camera-1", "camera-2")),
                analytics.uniqueSources(samples));
    }

    @Test
    void sortsByFeatureCountThenId() {
        List<DataSample> sorted = analytics.sortedByFeatureCountAndId(samples());

        assertEquals(List.of("S-102", "S-103", "S-101"),
                List.of(sorted.get(0).getId(), sorted.get(1).getId(), sorted.get(2).getId()));
    }

    @Test
    void sortingDoesNotChangeOriginalList() {
        List<DataSample> original = samples();

        analytics.sortedByFeatureCountAndId(original);

        assertEquals(List.of("S-101", "S-102", "S-103"),
                List.of(original.get(0).getId(), original.get(1).getId(), original.get(2).getId()));
    }

    @Test
    void handlesEmptyList() {
        assertEquals(Map.of(SampleStatus.NEW, 0, SampleStatus.READY, 0),
                analytics.countByStatus(List.of()));
        assertEquals(0, analytics.uniqueSources(List.of()).size());
        assertEquals(0, analytics.sortedByFeatureCountAndId(List.of()).size());
    }

    private static List<DataSample> samples() {
        return new ArrayList<>(List.of(
                new DataSample("S-101", "cat", "camera-1", 128, SampleStatus.READY),
                new DataSample("S-102", "dog", "camera-1", 64, SampleStatus.NEW),
                new DataSample("S-103", "bird", "camera-2", 64, SampleStatus.READY)
        ));
    }
}
