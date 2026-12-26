package edu.course.lab08;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.Test;

/** Проверяет подготовительное упражнение с тремя Callable и двумя рабочими потоками. */
class PreparationConcurrencyTest {
    @Test
    // Будущие результаты читаются в порядке отправки, а пул закрывает создавший его тест.
    void runsThreeCallablesAndCollectsFuturesInSubmissionOrder() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            List<Callable<Integer>> tasks = List.of(() -> 10, () -> 20, () -> 30);
            List<Future<Integer>> futures = new ArrayList<>();
            for (Callable<Integer> task : tasks) {
                futures.add(executor.submit(task));
            }
            List<Integer> values = new ArrayList<>();
            for (Future<Integer> future : futures) {
                values.add(future.get());
            }
            assertEquals(List.of(10, 20, 30), values);
        } finally {
            executor.shutdown();
        }
    }
}
