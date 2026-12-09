package edu.course.lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// ГЛАВНАЯ ЧАСТЬ ЛАБОРАТОРНОЙ РАБОТЫ: читает файл, проверяет строки и собирает результат.
// Ошибка всего источника выбрасывается, ошибки отдельных строк возвращаются списком.
public final class SampleFileLoader {
    private static final List<String> HEADER = List.of("id", "label", "source", "featureCount", "status");
    private static final List<String> FIELDS = List.of("id", "label", "source", "featureCount", "status");

    // Читает UTF-8, проверяет заголовок и продолжает обработку после ошибки отдельной строки.
    public LoadResult load(Path path) {
        Objects.requireNonNull(path, "path");
        List<DataSample> samples = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            validateHeader(header);

            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                try {
                    samples.add(parseSample(line));
                } catch (RowValidationException exception) {
                    errors.add(new ValidationError(lineNumber, exception.getField(), exception.getMessage()));
                }
            }
        } catch (IOException exception) {
            throw new DataLoadingException("Cannot read " + path, exception);
        }
        return new LoadResult(samples, errors);
    }

    // Заголовок относится ко всему файлу: если он неверен, обработку начинать нельзя.
    private static void validateHeader(String header) {
        if (header == null) {
            throw new DataLoadingException("File is empty; expected a header", new IllegalArgumentException("Missing header"));
        }
        try {
            List<String> columns = parseFields(header);
            if (!columns.equals(HEADER)) {
                throw new IllegalArgumentException("Expected header: " + String.join(";", HEADER));
            }
        } catch (IllegalArgumentException exception) {
            throw new DataLoadingException("Invalid sample file header", exception);
        }
    }

    // Превращает одну строку в объект; некорректные поля помечаются именем поля.
    private static DataSample parseSample(String line) {
        List<String> values;
        try {
            values = parseFields(line);
        } catch (IllegalArgumentException exception) {
            throw new RowValidationException("row", exception.getMessage());
        }
        if (values.size() != FIELDS.size()) {
            throw new RowValidationException("row", "Expected 5 fields, got " + values.size());
        }

        String id = requireText(values.get(0), "id");
        String label = requireText(values.get(1), "label");
        String source = requireText(values.get(2), "source");
        int featureCount;
        try {
            featureCount = Integer.parseInt(values.get(3));
        } catch (NumberFormatException exception) {
            throw new RowValidationException("featureCount", "Expected an integer");
        }
        if (featureCount <= 0) {
            throw new RowValidationException("featureCount", "Must be greater than zero");
        }

        SampleStatus status;
        try {
            status = SampleStatus.valueOf(values.get(4));
        } catch (IllegalArgumentException exception) {
            throw new RowValidationException("status", "Unknown status: " + values.get(4));
        }
        return new DataSample(id, label, source, featureCount, status);
    }

    // Проверяет обязательные текстовые поля до создания DataSample.
    private static String requireText(String value, String field) {
        if (value.isBlank()) {
            throw new RowValidationException(field, "Field must not be blank");
        }
        return value;
    }

    // Дополнительная часть: разбирает разделитель внутри кавычек и удвоенные кавычки без regex.
    private static List<String> parseFields(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        boolean quoteClosed = false;

        for (int index = 0; index < line.length(); index++) {
            char current = line.charAt(index);
            if (quoted) {
                if (current == '"') {
                    if (index + 1 < line.length() && line.charAt(index + 1) == '"') {
                        field.append('"');
                        index++;
                    } else {
                        quoted = false;
                        quoteClosed = true;
                    }
                } else {
                    field.append(current);
                }
            } else if (current == ';') {
                values.add(field.toString().strip());
                field.setLength(0);
                quoteClosed = false;
            } else if (current == '"') {
                if (field.toString().isBlank() && !quoteClosed) {
                    field.setLength(0);
                    quoted = true;
                } else {
                    throw new IllegalArgumentException("Unexpected quote");
                }
            } else {
                if (quoteClosed && !Character.isWhitespace(current)) {
                    throw new IllegalArgumentException("Unexpected text after closing quote");
                }
                if (!quoteClosed) {
                    field.append(current);
                }
            }
        }
        if (quoted) {
            throw new IllegalArgumentException("Unclosed quoted field");
        }
        values.add(field.toString().strip());
        return values;
    }

    // Внутреннее исключение переносит имя ошибочного поля к месту, где создаётся ValidationError.
    private static final class RowValidationException extends IllegalArgumentException {
        private final String field;

        private RowValidationException(String field, String message) {
            super(message);
            this.field = field;
        }

        private String getField() { return field; }
    }
}
