package edu.course.lab08;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Демонстрирует обработку независимых наблюдений через общий BatchProcessor. */
public final class Main {
    private Main() { }

    public static void main(String[] args) throws InterruptedException {
        // Каждая запись обрабатывается независимо: считаем сумму и среднее её признаков.
        List<DataSample> samples = List.of(
                new DataSample("bird", new double[]{1.0, 2.0, 3.0}),
                new DataSample("tree", new double[]{4.0, 5.0}));
        BatchProcessor<DataSample, FeatureSummary> processor = new BatchProcessor<>();
        // Главный метод создаёт пул потоков и потому сам отвечает за его завершение.
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<TaskResult<FeatureSummary>> results = processor.processConcurrently(
                    samples, Main::summarize, executor);
            // Индекс из результата связывает ответ с исходным наблюдением.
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
            // finally гарантирует завершение пула даже при ошибке обработки или вывода.
            executor.shutdown();
        }
    }

    /** Суммирует признаки одного наблюдения и вычисляет среднее значение. */
    private static FeatureSummary summarize(DataSample sample) {
        double sum = 0.0;
        for (double feature : sample.getFeatures()) {
            sum += feature;
        }
        return new FeatureSummary(sum, sum / sample.getFeatures().length);
    }
}
