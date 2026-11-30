package com.example.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Автотести для перевірки валідації та винятків у класі {@link Book}.
 */
public class BookTest  {
    private Book book;

    /** Перед кожним тестом створює нову коректну книгу. */
    @BeforeEach
    void setUp() {
        book = new Book("Kobzar", "Taras Shevchenko", 1840, 240, 150.0,
                "9786171234567", Genre.POETRY);
    }
    // ---------- Конструктор ----------
    @Test
    void shouldCreateBookWhenDataIsValid() {
        assertEquals("Kobzar", book.getTitle());
        assertEquals(1840, book.getYear());
        assertEquals("9786171234567", book.getIsbn());
        assertEquals(Genre.POETRY, book.getGenre());
    }

    @Test
    void shouldThrowExceptionWhenInvalidConstructorData() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("", "Author", -5, 0, -1.0, "123", null);
        });
    }

    @Test
    void shouldThrowExceptionWhenTitleIsEmptyInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("   ", "Author", 2000, 100, 10.0, "9786171234567", Genre.POETRY);
        });
    }

    @Test
    void shouldThrowExceptionWhenAuthorIsNullInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("Title", null, 2000, 100, 10.0, "9786171234567", Genre.POETRY);
        });
    }

    @Test
    void shouldThrowExceptionWhenYearOutOfRangeInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("Title", "Author", 3000, 100, 10.0, "9786171234567", Genre.POETRY);
        });
    }

    @Test
    void shouldThrowExceptionWhenIsbnInvalidInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("Title", "Author", 2000, 100, 10.0, "12345", Genre.POETRY);
        });
    }

    // ---------- Сетери ----------

    @Test
    void shouldThrowExceptionWhenInvalidValueInSetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            book.setPrice(-1);
        });
    }

    @Test
    void shouldThrowExceptionWhenPriceIsNaNInSetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            book.setPrice(Double.NaN);
        });
    }

    @Test
    void shouldThrowExceptionWhenPagesIsZeroInSetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            book.setPages(0);
        });
    }

    @Test
    void shouldThrowExceptionWhenGenreIsEmptyInSetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            book.setGenre(null);
        });
    }

    // ---------- Додаткові перевірки поведінки ----------

    @Test
    void shouldKeepOldValueWhenSetterThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            book.setYear(-100);
        });
        assertEquals(1840, book.getYear());
    }

    @Test
    void shouldNormalizeIsbnAndTrimTitleInSetters() {
        book.setIsbn("978-0-13-235088-4");
        book.setTitle("  Clean Code  ");
        assertEquals("9780132350884", book.getIsbn());
        assertEquals("Clean Code", book.getTitle());
    }

        // ---------- Конструктор копіювання ----------

    @Test
    void shouldCreateEqualButSeparateObjectWhenCopying() {
        Book copy = new Book(book);
        assertEquals(book, copy);
        assertNotSame(book, copy);
    }

    @Test
    void shouldNotChangeOriginalWhenCopyIsModified() {
        Book copy = new Book(book);
        copy.setPrice(500.0);
        assertEquals(150.0, book.getPrice(), 0.0001);
    }

    @Test
    void shouldThrowExceptionWhenCopyingNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Book((Book) null);
        });
    }

        // ---------- Статичний лічильник ----------

    @Test
    void shouldIncreaseCounterWhenBookIsCreated() {
        int before = Book.getCount();
        new Book("Title", "Author", 2000, 100, 10.0, "9786171234567", Genre.NOVEL);
        assertEquals(before + 1, Book.getCount());
    }

    @Test
    void shouldIncreaseCounterWhenBookIsCopied() {
        int before = Book.getCount();
        new Book(book);
        assertEquals(before + 1, Book.getCount());
    }

    @Test
    void shouldNotIncreaseCounterWhenConstructorThrowsException() {
        int before = Book.getCount();
        assertThrows(IllegalArgumentException.class, () -> {
            new Book("", "Author", 2000, 100, 10.0, "9786171234567", Genre.NOVEL);
        });
        assertEquals(before, Book.getCount());
    }
}
