package edu.course.lab08;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/**
 * Обрабатывает набор входных элементов одним общим действием.
 * Тип T — вход элемента, тип R — результат обработки.
 * Класс собирает результаты, но executor остаётся во владении вызывающего кода.
 */
public final class BatchProcessor<T, R> {

    /**
     * Запускает действие по очереди для каждого элемента.
     * Ошибка сохраняется у своего индекса, поэтому обработка продолжается дальше.
     */
    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");
        List<TaskResult<R>> results = new ArrayList<>(inputs.size());
        for (int index = 0; index < inputs.size(); index++) {
            try {
                // Для успешного вызова записываем значение вместе с позицией исходного элемента.
                results.add(TaskResult.success(index, function.apply(inputs.get(index))));
            } catch (Exception error) {
                // Ошибка этого элемента становится результатом, а цикл идёт к следующему.
                results.add(TaskResult.failure(index, error));
            }
        }
        // Не отдаём вызывающему коду изменяемый внутренний список.
        return List.copyOf(results);
    }

    /**
     * Отправляет отдельную задачу для каждого входа и собирает ответы в исходном порядке.
     * Переданный executor здесь не закрывается: им управляет тот, кто его создал.
     */
    public List<TaskResult<R>> processConcurrently(
            List<T> inputs,
            TaskFunction<T, R> function,
            ExecutorService executor) throws InterruptedException {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");
        Objects.requireNonNull(executor, "executor");

        // Сохраняем Future в порядке входа, чтобы результат имел тот же порядок.
        List<Future<R>> futures = new ArrayList<>(inputs.size());
        for (T input : inputs) {
            // Callable возвращает значение; executor сам назначает задачу одному из потоков.
            Callable<R> task = () -> function.apply(input);
            futures.add(executor.submit(task));
        }

        List<TaskResult<R>> results = new ArrayList<>(futures.size());
        for (int index = 0; index < futures.size(); index++) {
            try {
                // Читаем Future по индексу отправки, а не по времени завершения задач.
                results.add(TaskResult.success(index, futures.get(index).get()));
            } catch (ExecutionException error) {
                // Future оборачивает ошибку задачи; сохраняем исходную причину в TaskResult.
                Throwable cause = error.getCause();
                Exception taskError = cause instanceof Exception exception
                        ? exception : new RuntimeException(cause);
                results.add(TaskResult.failure(index, taskError));
            }
        }
        return List.copyOf(results);
    }
}
