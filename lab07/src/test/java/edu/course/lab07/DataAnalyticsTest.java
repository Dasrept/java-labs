package edu.course.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Проверяет результат каждой stream-операции и сохранность исходного списка. */
class DataAnalyticsTest {
    private final DataAnalytics analytics = new DataAnalytics();

    @Test
    // Пустой вход проверяет, что операции корректно возвращают пустые результаты.
    void handlesEmptyInputAndMissingMaximum() {
        assertTrue(analytics.filterByStatus(List.of(), SampleStatus.READY).isEmpty());
        assertTrue(analytics.sortedNormalizedLabels(List.of()).isEmpty());
        assertTrue(analytics.countByLabel(List.of()).isEmpty());
        assertTrue(analytics.sampleWithMostFeatures(List.of()).isEmpty());
        assertTrue(analytics.sortedByFeatureCountThenSource(List.of()).isEmpty());
    }

    @Test
    // Несколько записей проверяют фильтрацию, группировку, максимум и оба ключа сортировки.
    void filtersGroupsNormalizesFindsMaximumAndSortsByTwoKeysWithoutChangingInput() {
        DataSample birdA = sample("camera-b", " Bird ", SampleStatus.READY, 2);
        DataSample birdB = sample("camera-a", "bird", SampleStatus.NEW, 3);
        DataSample tree = sample("sensor-c", "Tree", SampleStatus.READY, 1);
        List<DataSample> input = new ArrayList<>(List.of(birdA, birdB, tree));
        List<DataSample> original = new ArrayList<>(input);

        assertEquals(List.of(birdA, tree), analytics.filterByStatus(input, SampleStatus.READY));
        assertEquals(List.of("bird", "tree"), analytics.sortedNormalizedLabels(input));
        assertEquals(2L, analytics.countByLabel(input).get("bird"));
        assertEquals(1L, analytics.countByLabel(input).get("tree"));
        assertSame(birdB, analytics.sampleWithMostFeatures(input).orElseThrow());
        assertEquals(List.of(tree, birdA, birdB),
                analytics.sortedByFeatureCountThenSource(input));
        assertEquals(original, input);
    }

    @Test
    // Отдельно проверяем максимум для одного элемента и отсутствие максимума для пустого списка.
    void returnsOptionalMaximumForSingleElement() {
        DataSample only = sample("one", "label", SampleStatus.NEW, 1);
        assertTrue(analytics.sampleWithMostFeatures(List.of(only)).isPresent());
        assertSame(only, analytics.sampleWithMostFeatures(List.of(only)).orElseThrow());
        assertFalse(analytics.sampleWithMostFeatures(List.of()).isPresent());
    }

    private static DataSample sample(String source, String label,
                                     SampleStatus status, int featureCount) {
        double[] features = new double[featureCount];
        return new DataSample(source, label, status, features);
    }
}
