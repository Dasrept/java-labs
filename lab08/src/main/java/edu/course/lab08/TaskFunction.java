package edu.course.lab08;

/** Функция обработки одного элемента; может сообщить об ошибке через Exception. */
@FunctionalInterface
public interface TaskFunction<T, R> {
    /** Принимает один входной объект и возвращает его обработанный результат. */
    R apply(T input) throws Exception;
}
