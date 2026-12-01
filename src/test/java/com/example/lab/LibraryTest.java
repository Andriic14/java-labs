package com.example.lab;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
/**
 * Автотести для класу {@link Library}.
 */
public class LibraryTest {
    private Library library;
    private Book poetry;
    private Book science;

    /** Перед кожним тестом створює порожню бібліотеку й дві книги. */
    @BeforeEach 
    void setUp() {
        library = new Library("Міська бібліотека");
        poetry = new Book("Kobzar", "Taras Shevchenko", 1840, 240, 150.0, "9786171234567", Genre.POETRY);
        science = new Book("Clean Code", "Robert Martin", 2008, 464, 899.0, "9780132350884", Genre.SCIENCE);
    }

    @Test
    void shouldTrimLibraryName() {
        assertEquals("Test", new Library("  Test  ").getName());
    }

    @Test
    void shouldThrowExceptionWhenNameIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Library("   ");
        });
    }

    @Test
    void shouldAddBookToLibrary() {
        library.addBook(poetry);
        assertEquals(1, library.size());
    }

    @Test
    void shouldThrowExceptionWhenAddingNullBook() {
        assertThrows(IllegalArgumentException.class, () -> {
            library.addBook(null);
        });
    }

    @Test
    void shouldFindOnlyBooksOfGivenGenre() {
        library.addBook(poetry);
        library.addBook(science);
        List<Book> result = library.findByGenre(Genre.POETRY);
        assertEquals(1, result.size());
        assertSame(poetry, result.get(0));
    }

    @Test
    void shouldThrowExceptionWhenSearchGenreIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            library.findByGenre(null);
        });
    }

    @Test
    void shouldCalculateTotalPrice() {
        library.addBook(poetry);
        library.addBook(science);
        assertEquals(1049.0, library.getTotalPrice(), 0.0001);
    }

    @Test
    void shouldReflectBookChangesInsideLibrary() {
        library.addBook(poetry);
        poetry.setPrice(500.0);
        assertEquals(500.0, library.getBook(0).getPrice(), 0.0001);
    }

    @Test
    void shouldThrowExceptionWhenIndexIsInvalid() {
        library.addBook(poetry);
        assertThrows(IllegalArgumentException.class, () -> {
            library.getBook(5);
        });
    }

    @Test
    void shouldNotAllowModifyingBooksListFromOutside() {
        assertThrows(UnsupportedOperationException.class, () -> {
            library.getBooks().add(poetry);
        });
    }
}
