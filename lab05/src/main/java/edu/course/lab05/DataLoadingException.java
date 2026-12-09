package edu.course.lab05;

// Ошибка загрузки всего файла; исходную причину сохраняем для диагностики.
public final class DataLoadingException extends RuntimeException {
    public DataLoadingException(String message, Throwable cause) {
        super(message, cause);
    }
}
