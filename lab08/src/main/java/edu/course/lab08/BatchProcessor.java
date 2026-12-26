package edu.course.lab08;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/** Учебный каркас: оба метода реализует студент в ЛР 8. */
public final class BatchProcessor<T, R> {

    public List<TaskResult<R>> processSequentially(
            List<T> inputs,
            TaskFunction<T, R> function) {
        Objects.requireNonNull(inputs, "inputs");
        Objects.requireNonNull(function, "function");
        List<TaskResult<R>> results = new ArrayList<>(inputs.size());
        for (int index = 0; index < inputs.size(); index++) {
            try {
                results.add(TaskResult.success(index, function.apply(inputs.get(index))));
            } catch (Exception error) {
                results.add(TaskResult.failure(index, error));
            }
        }
        return List.copyOf(results);
    }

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
            Callable<R> task = () -> function.apply(input);
            futures.add(executor.submit(task));
        }

        List<TaskResult<R>> results = new ArrayList<>(futures.size());
        for (int index = 0; index < futures.size(); index++) {
            try {
                results.add(TaskResult.success(index, futures.get(index).get()));
            } catch (ExecutionException error) {
                Throwable cause = error.getCause();
                Exception taskError = cause instanceof Exception exception
                        ? exception : new RuntimeException(cause);
                results.add(TaskResult.failure(index, taskError));
            }
        }
        return List.copyOf(results);
    }
}
