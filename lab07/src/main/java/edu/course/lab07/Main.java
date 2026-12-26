package edu.course.lab07;

import java.util.List;

/** Небольшой запускной пример аналитики наблюдений. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        // Готовим несколько объектов с разными статусами, источниками и метками.
        List<DataSample> samples = List.of(
                new DataSample("camera-a", "Bird", SampleStatus.READY,
                        new double[]{0.2, 0.8}),
                new DataSample("camera-b", "bird", SampleStatus.NEW,
                        new double[]{0.1, 0.3, 0.5}),
                new DataSample("sensor-c", "Tree", SampleStatus.READY,
                        new double[]{0.4}));

        // Вызываем независимые аналитические операции и показываем их результаты.
        DataAnalytics analytics = new DataAnalytics();
        System.out.println("Ready samples: "
                + analytics.filterByStatus(samples, SampleStatus.READY).size());
        System.out.println("Labels: " + analytics.sortedNormalizedLabels(samples));
        System.out.println("Counts: " + analytics.countByLabel(samples));
        System.out.println("Maximum feature count: "
                + analytics.sampleWithMostFeatures(samples)
                        .map(DataSample::featureCount).orElse(0));
    }
}
