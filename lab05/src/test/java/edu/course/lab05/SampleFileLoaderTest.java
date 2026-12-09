package edu.course.lab05;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

// Проверки загрузчика: корректные данные, граничные случаи и ошибки файла/строк.
class SampleFileLoaderTest {
    @TempDir
    Path tempDir;

    private final SampleFileLoader loader = new SampleFileLoader();

    @Test
    void loadsValidFileAndUnicodeText() throws IOException {
        Path file = writeFile("id;label;source;featureCount;status\nS-1;кошка;камера;128;READY\n");

        LoadResult result = loader.load(file);

        assertEquals(1, result.getSamples().size());
        assertEquals("кошка", result.getSamples().get(0).getLabel());
        assertEquals("камера", result.getSamples().get(0).getSource());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void reportsEmptyField() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\nS-1;;cam;8;READY\n"));

        assertEquals(0, result.getSamples().size());
        assertEquals("label", result.getErrors().get(0).getField());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void reportsMalformedNumber() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\nS-1;cat;cam;bad;READY\n"));

        assertEquals("featureCount", result.getErrors().get(0).getField());
    }

    @Test
    void reportsUnknownStatus() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\nS-1;cat;cam;8;UNKNOWN\n"));

        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void reportsWrongNumberOfColumns() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\nS-1;cat;cam;8\n"));

        assertEquals("row", result.getErrors().get(0).getField());
        assertTrue(result.getErrors().get(0).getMessage().contains("Expected 5"));
    }

    @Test
    void returnsValidRowsAndErrorsTogether() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\n"
                + "S-1;cat;cam;8;READY\nS-2;dog;cam;bad;NEW\nS-3;bird;cam;16;NEW\n"));

        assertEquals(2, result.getSamples().size());
        assertEquals(1, result.getErrors().size());
        assertEquals(3, result.getErrors().get(0).getLineNumber());
    }

    @Test
    void reportsNonPositiveFeatureCount() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\nS-1;cat;cam;0;READY\n"));

        assertEquals("featureCount", result.getErrors().get(0).getField());
    }

    @Test
    void readsQuotedDelimiterAndEscapedQuote() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\n"
                + "S-1;\"cat; \"\"domestic\"\"\";cam;8;READY\n"));

        assertEquals("cat; \"domestic\"", result.getSamples().get(0).getLabel());
    }

    @Test
    void malformedQuotedFieldBecomesRowError() throws IOException {
        LoadResult result = loader.load(writeFile("id;label;source;featureCount;status\nS-1;\"cat;cam;8;READY\n"));

        assertEquals("row", result.getErrors().get(0).getField());
    }

    @Test
    void missingFileThrowsDataLoadingExceptionWithCause() {
        Path missing = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(DataLoadingException.class, () -> loader.load(missing));

        assertNotNull(exception.getCause());
        assertFalse(exception.getMessage().isBlank());
    }

    @Test
    void invalidHeaderIsAFileLevelErrorWithCause() throws IOException {
        Path file = writeFile("id;name;source;featureCount;status\n");

        DataLoadingException exception = assertThrows(DataLoadingException.class, () -> loader.load(file));

        assertNotNull(exception.getCause());
    }

    private Path writeFile(String content) throws IOException {
        Path file = tempDir.resolve("samples-" + System.nanoTime() + ".txt");
        Files.writeString(file, content, StandardCharsets.UTF_8);
        return file;
    }
}
