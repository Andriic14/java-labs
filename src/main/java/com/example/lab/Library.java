package com.example.lab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Бібліотека: має назву й агрегує книги. Книги створюються окремо й передаються
 * в бібліотеку вже готовими, тому вони існують незалежно від неї (агрегація).
 */
public class Library {
    private String name;
    private final List<Book> books = new ArrayList<>();

    /**
     * Створює порожню бібліотеку.
     *
     * @param name назва бібліотеки
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public Library(String name) {
        this.name = validateName(name);
    }

    /**
     * Перевіряє назву бібліотеки.
     *
     * @param name назва
     * @return назва без пробілів по краях
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public static String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва бібліотеки не може бути порожньою");
        }
        return name.trim();
    }

    /** @return назва бібліотеки */
    public String getName(){
        return name;
    }

    /**
     * @param name нова назва бібліотеки
     * @throws IllegalArgumentException якщо назва null або порожня
     */
    public void setName(String name) {
        this.name = validateName(name);
    }


    /**
     * Додає книгу до бібліотеки. Зберігається саме переданий об'єкт, а не його копія.
     *
     * @param book книга
     * @throws IllegalArgumentException якщо книга null
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Книга не може бути null");
        }
        books.add(book);
    }

    /** @return кількість книг у бібліотеці */
    public int size() {
        return books.size();
    }

    /**
     * Повертає книгу за індексом.
     *
     * @param index індекс від 0 до size() - 1
     * @return книга
     * @throws IllegalArgumentException якщо індекс поза межами
     */
    public Book getBook(int index) {
        if (index < 0 || index >= books.size()) {
            throw new IllegalArgumentException("Індекс має бути від 0 до " + (books.size() - 1));
        }
        return books.get(index);
    }

    /** @return список книг лише для читання (змінити його ззовні не можна) */
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    /**
     * Знаходить усі книги заданого жанру.
     *
     * @param genre жанр
     * @return список книг цього жанру (може бути порожнім)
     * @throws IllegalArgumentException якщо жанр null
     */
    public List<Book> findByGenre(Genre genre) {
        Book.validateGenre(genre);
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getGenre() == genre) {
                result.add(book);
            }
        }
        return result;
    }

    /** @return сумарна вартість усіх книг */
    public double getTotalPrice() {
        double total = 0;
        for (Book book : books) {
            total+=book.getPrice();
        }
        return total;
    }

    /**
     * Повертає текстове подання бібліотеки.
     *
     * @return назва й кількість книг
     */
    @Override
    public String toString() {
        return "Library{name='" + name + "', books=" + books.size() + "}";
    }
}
