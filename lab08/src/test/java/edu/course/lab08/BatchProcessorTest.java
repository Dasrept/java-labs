package edu.course.lab08;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

/** Проверяет порядок ответов, частичные ошибки и то, что пулом владеет вызывающий код. */
class BatchProcessorTest {
    private final BatchProcessor<String, String> processor = new BatchProcessor<>();

    @Test
    // Последовательная версия должна пережить ошибку элемента и продолжить обработку.
    void sequentialProcessingKeepsOrderCapturesFailuresAndDoesNotChangeInput() {
        List<String> inputs = new ArrayList<>(List.of("one", "bad", "three"));
        List<String> original = new ArrayList<>(inputs);

        List<TaskResult<String>> results = processor.processSequentially(inputs, value -> {
            if (value.equals("bad")) {
                throw new IllegalArgumentException("bad input");
            }
            return value.toUpperCase();
        });

        assertEquals(List.of(0, 1, 2), results.stream().map(TaskResult::index).toList());
        assertEquals("ONE", results.get(0).value());
        assertFalse(results.get(1).isSuccess());
        assertEquals("bad input", results.get(1).error().getMessage());
        assertEquals("THREE", results.get(2).value());
        assertEquals(original, inputs);
    }

    @Test
    // Сигнал между задачами задаёт завершение второй раньше первой без искусственной задержки.
    void concurrentResultsKeepInputOrderEvenWhenLaterTaskFinishesFirst() throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch laterTaskFinished = new CountDownLatch(1);
        try {
            List<TaskResult<String>> results = processor.processConcurrently(
                    List.of("wait", "release"), value -> {
                        if (value.equals("wait")) {
                            assertTrue(laterTaskFinished.await(2, TimeUnit.SECONDS));
                        } else {
                            laterTaskFinished.countDown();
                        }
                        return value.toUpperCase();
                    }, executor);

            assertEquals(List.of(0, 1), results.stream().map(TaskResult::index).toList());
            assertEquals("WAIT", results.get(0).value());
            assertEquals("RELEASE", results.get(1).value());
            assertFalse(executor.isShutdown());
        } finally {
            executor.shutdown();
        }
    }

    @Test
    // Ошибка сохраняется на позиции своего входа, а executor остаётся открытым.
    void concurrentFailureDoesNotRemoveOtherResultsAndProcessorKeepsExecutorOwnership() {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        List<String> inputs = new ArrayList<>(List.of("first", "bad", "last"));
        List<String> original = new ArrayList<>(inputs);
        try {
            List<TaskResult<String>> results = processor.processConcurrently(
                    inputs, value -> {
                        if (value.equals("bad")) {
                            throw new IllegalStateException("task failed");
                        }
                        return value;
                    }, executor);

            assertEquals(3, results.size());
            assertTrue(results.get(0).isSuccess());
            assertFalse(results.get(1).isSuccess());
            assertEquals("task failed", results.get(1).error().getMessage());
            assertTrue(results.get(2).isSuccess());
            assertEquals(original, inputs);
            assertFalse(executor.isShutdown());
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new AssertionError("Test was interrupted", error);
        } finally {
            executor.shutdown();
        }
    }

    @Test
    // Пустой вход не создаёт задач и не заставляет BatchProcessor закрывать пул.
    void emptyInputReturnsNoResults() throws InterruptedException {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        try {
            assertTrue(processor.processSequentially(List.of(), String::toUpperCase).isEmpty());
            assertTrue(processor.processConcurrently(List.of(), String::toUpperCase,
                    executor).isEmpty());
            assertFalse(executor.isShutdown());
        } finally {
            executor.shutdown();
        }
    }
}
