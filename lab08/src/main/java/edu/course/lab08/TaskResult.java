package edu.course.lab08;

import java.util.Objects;

/**
 * Результат обработки одного входного элемента.
 * В объекте хранится его исходный индекс и либо значение, либо исключение.
 */
public final class TaskResult<R> {
    private final int index;
    private final R value;
    private final Exception error;

    /** Закрытый конструктор не позволяет создать результат с произвольным набором полей. */
    private TaskResult(int index, R value, Exception error) {
        if (index < 0) {
            throw new IllegalArgumentException("index must be non-negative");
        }
        this.index = index;
        this.value = value;
        this.error = error;
    }

    /** Создаёт результат успешной обработки. */
    public static <R> TaskResult<R> success(int index, R value) {
        return new TaskResult<>(index, value, null);
    }

    /** Создаёт результат неуспешной обработки и обязательно сохраняет исключение. */
    public static <R> TaskResult<R> failure(int index, Exception error) {
        return new TaskResult<>(index, null, Objects.requireNonNull(error, "error"));
    }

    /** Возвращает позицию элемента в исходном списке. */
    public int index() {
        return index;
    }

    /** Возвращает значение; оно заполнено для успешного результата. */
    public R value() {
        return value;
    }

    /** Возвращает исключение; оно заполнено для неуспешного результата. */
    public Exception error() {
        return error;
    }

    /** Позволяет проверить, заполнено ли значение, не анализируя исключение вручную. */
    public boolean isSuccess() {
        return error == null;
    }
}
