package edu.course.lab07;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Проверяет подготовительный конвейер и отсутствие изменения исходной коллекции. */
class PreparationStreamTest {
    @Test
    // Фильтруем пустую строку, меняем регистр и сортируем по длине, затем по алфавиту.
    void createsSortedUppercaseResultWithoutChangingInput() {
        List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> original = new ArrayList<>(words);

        List<String> result = words.stream()
                .filter(word -> !word.isEmpty())
                .map(String::toUpperCase)
                .sorted(java.util.Comparator.comparingInt(String::length)
                        .thenComparing(java.util.Comparator.naturalOrder()))
                .toList();

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(original, words);
    }
}
