package edu.course.lab08;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Демонстрирует обработку независимых наблюдений через общий BatchProcessor. */
public final class Main {
    private Main() { }

    public static void main(String[] args) throws InterruptedException {
        List<DataSample> samples = List.of(
                new DataSample("bird", new double[]{1.0, 2.0, 3.0}),
                new DataSample("tree", new double[]{4.0, 5.0}));
        BatchProcessor<DataSample, FeatureSummary> processor = new BatchProcessor<>();
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<FeatureSummary>> results = processor.processConcurrently(
                    samples, Main::summarize, executor);
            results.forEach(result -> {
                if (result.isSuccess()) {
                    System.out.println(samples.get(result.index()).getLabel()
                            + ": " + result.value());
                } else {
                    System.out.println("Failed item " + result.index()
                            + ": " + result.error().getMessage());
                }
            });
        } finally {
            executor.shutdown();
        }
    }

    private static FeatureSummary summarize(DataSample sample) {
        double sum = 0.0;
        for (double feature : sample.getFeatures()) {
            sum += feature;
        }
        return new FeatureSummary(sum, sum / sample.getFeatures().length);
    }
}
