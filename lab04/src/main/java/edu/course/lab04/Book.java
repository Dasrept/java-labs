package edu.course.lab04;

import java.util.Objects;

// Книга сравнивается по ISBN, который служит её ключом.
public final class Book {
    private final String isbn;
    private final String title;

    // Создаёт книгу после проверки ISBN и названия.
    public Book(String isbn, String title) {
        this.isbn = requireText(isbn, "isbn");
        this.title = requireText(title, "title");
    }

    // Getter: возвращает ISBN книги.
    public String getIsbn() {
        return isbn;
    }

    // Getter: возвращает название книги.
    public String getTitle() {
        return title;
    }

    // Две книги считаются равными при совпадении ISBN.
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Book other = (Book) object;
        return isbn.equals(other.isbn);
    }

    // Использует ISBN, согласованно с equals.
    @Override
    public int hashCode() {
        return isbn.hashCode();
    }

    // Проверяет, что текстовое поле не null и не пустое.
    private static String requireText(String value, String name) {
        Objects.requireNonNull(value, name);
        if (value.isBlank()) {
            throw new IllegalArgumentException(name + " cannot be blank");
        }
        return value;
    }
}

