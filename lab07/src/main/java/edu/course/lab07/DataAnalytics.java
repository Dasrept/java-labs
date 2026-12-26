package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Аналитические операции над наблюдениями ИИ-набора.
 * Каждый метод строит новый результат через последовательный stream-конвейер
 * и не меняет список, который передан на вход.
 */
public final class DataAnalytics {

    /** Оставляет только наблюдения с указанным статусом. */
    public List<DataSample> filterByStatus(List<DataSample> samples, SampleStatus status) {
        Objects.requireNonNull(samples, "samples");
        Objects.requireNonNull(status, "status");
        return samples.stream()
                .filter(sample -> sample.getStatus() == status)
                .toList();
    }

    /** Нормализует метки, убирает повторы и возвращает их по алфавиту. */
    public List<String> sortedNormalizedLabels(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .map(DataSample::getLabel)
                .map(String::trim)
                .map(label -> label.toLowerCase(Locale.ROOT))
                .distinct()
                .sorted()
                .toList();
    }

    /** Группирует наблюдения по нормализованной метке и считает элементы в группах. */
    public Map<String, Long> countByLabel(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .map(DataSample::getLabel)
                .map(String::trim)
                .map(label -> label.toLowerCase(Locale.ROOT))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    /** Находит наблюдение с самым большим числом признаков; для пустого списка вернёт Optional.empty(). */
    public Optional<DataSample> sampleWithMostFeatures(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .max(Comparator.comparingInt(DataSample::featureCount));
    }

    /** Сортирует копию результата сначала по числу признаков, затем по источнику. */
    public List<DataSample> sortedByFeatureCountThenSource(List<DataSample> samples) {
        Objects.requireNonNull(samples, "samples");
        return samples.stream()
                .sorted(Comparator.comparingInt(DataSample::featureCount)
                        .thenComparing(DataSample::getSource))
                .toList();
    }
}
