package com.example.lab;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.Function;

/**
 * Драйвер програми: консольне меню для роботи зі списком книг.
 */
public class Main {

    private static final int MENU_CREATE = 1;
    private static final int MENU_PRINT = 2;
    private static final int MENU_COPY = 3;
    private static final int MENU_FIND_BY_GENRE = 4;
    private static final int MENU_STATISTICS = 5;
    private static final int MENU_EXIT = 6;
    
    /**
     * Точка входу програми. Показує шапку, демонструє статичний лічильник
     * і запускає меню, доки користувач не обере "Завершити".
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        printHeader();
        demonstrateStaticCounter();
        Library library = new Library("Міська бібліотека");
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readValue(scanner, "Ваш вибір: ", Main::parseMenuChoice);
                switch (choice) {
                    case MENU_CREATE -> {
                        library.addBook(readBook(scanner));
                        System.out.println("Книгу додано.");
                    }
                    case MENU_PRINT -> printBooks(library.getBooks());
                    case MENU_COPY -> copyBook(scanner, library);
                    case MENU_FIND_BY_GENRE -> findByGenre(scanner, library);
                    case MENU_STATISTICS -> printStatistics(library);
                    case MENU_EXIT -> running = false;
                }
            }
            System.out.println("Роботу завершено.");
        } catch  (NoSuchElementException e) {
            // введення закрито (наприклад, Ctrl+D / Ctrl+Z) - виходимо спокійно
            System.out.println();
            System.out.println("Введення завершено. Вихід з програми.");
        }
    }

    /** Виводить інформаційну шапку програми. */
    private static void printHeader() {
        System.out.println("==================================================");
        System.out.println(" Сумський державний університет");
        System.out.println(" Кафедра комп'ютерних наук");
        System.out.println(" Практична робота №6");
        System.out.println(" Дисципліна: Об'єктно-орієнтоване програмування на мові Java");
        System.out.println(" Тема: Класи, статичні члени, агрегація, перерахування (enum)");
        System.out.println(" Виконав: Гуменюк А. Е., група ІН-41/2");
        System.out.println(" Предметна область: Книга");
        System.out.println("==================================================");
        System.out.println();
    }

    /** Виводить пункти меню. */
    private static void printMenu() {
        System.out.println();
        System.out.println("=== Меню ===");
        System.out.println(MENU_CREATE + ". Створити нову книгу");
        System.out.println(MENU_PRINT + ". Вивести всі книги");
        System.out.println(MENU_COPY + ". Скопіювати книгу");
        System.out.println(MENU_FIND_BY_GENRE + ". Знайти книги за жанром");
        System.out.println(MENU_STATISTICS + ". Статистика");
        System.out.println(MENU_EXIT + ". Завершити роботу");
    }

    /** Демонструє роботу статичного лічильника книг. */
    private static void demonstrateStaticCounter() {
        System.out.println("--- Демонстрація статичного лічильника ---");
        System.out.println("Створено книг на початку: " + Book.getCount());

        Book first = new Book("Kobzar", "Taras Shevchenko", 1840, 240, 150.0, "9786171234567", Genre.POETRY);
        Book second = new Book("Clean Code", "Robert Martin", 2008, 464, 899.0, "9780132350884", Genre.SCIENCE);

        System.out.println("Після створення двох книг: " + Book.getCount());
        System.out.println("Друга книга: " + second);

        Book copy = new Book(first);
        System.out.println("Після копіювання першої книги: " + Book.getCount());
        System.out.println("Копія дорівнює оригіналу: " + first.equals(copy));

        try {
            new Book("", "Author", 2000, 100, 10.0, "9786171234567", Genre.NOVEL);
        } catch (IllegalArgumentException e) {
            System.out.println("Некоректну книгу не створено: " + e.getMessage());
        }
        System.out.println("Після невдалої спроби: " + Book.getCount());
        System.out.println("------------------------------------------");
    }

    /**
     * Перетворює введений рядок на номер пункту меню.
     *
     * @param line введений рядок
     * @return номер пункту меню
     * @throws NumberFormatException    якщо рядок не є цілим числом
     * @throws IllegalArgumentException якщо номер поза межами меню
     */
    private static int parseMenuChoice(String line) {
        int choice = Integer.parseInt(line.trim());
        if (choice < MENU_CREATE || choice > MENU_EXIT) {
            throw new IllegalArgumentException("Оберіть пункт від " + MENU_CREATE + " до " + MENU_EXIT);
        }
        return choice;
    }

    /**
     * Виводить усі книги зі списку.
     *
     * @param books список книг
     */
    private static void printBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("Список книг:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println((i + 1) + ". " + books.get(i));
        }
    }

    /**
     * Створює копію обраної книги (конструктор копіювання) і додає її до бібліотеки.
     *
     * @param scanner Scanner, прив'язаний до System.in
     * @param library бібліотека
     */
    private static void copyBook(Scanner scanner, Library library) {
        if (library.size() == 0) {
            System.out.println("Бібліотека порожня, копіювати нічого.");
            return;
        }
        printBooks(library.getBooks());
        int number = readValue(scanner, "Номер книги для копіювання (1-" + library.size() + "): ", 
            line -> {
                int value = Integer.parseInt(line.trim());
                if (value < 1 || value > library.size()) {
                    throw new IllegalArgumentException("Оберіть номер від 1 до " + library.size());
                }
                return value;
            });
        Book copy = new Book(library.getBook(number - 1));
        library.addBook(copy);
        System.out.println("Копію додано: " + copy);
    }

    /**
     * Зчитує жанр і виводить усі книги бібліотеки цього жанру.
     *
     * @param scanner Scanner, прив'язаний до System.in
     * @param library бібліотека
     */
    private static void findByGenre(Scanner scanner, Library library) {
        Genre genre = readGenre(scanner);
        List<Book> found = library.findByGenre(genre);
        if (found.isEmpty()) {
            System.out.println("Книг жанру \"" + genre + "\" не знайдено.");
            return;
        }
        System.out.println("Знайдено книг: " + found.size());
        printBooks(found);
    }

    /**
     * Виводить статистику: дані бібліотеки та значення статичного лічильника.
     *
     * @param library бібліотека
     */
    private static void printStatistics(Library library) {
        System.out.println("Бібліотека: " + library);
        System.out.println("Книг у бібліотеці: " + library.size());
        System.out.printf("Загальна вартість книг: %.2f%n", library.getTotalPrice());
        System.out.println("Усього створено об'єктів Book: " + Book.getCount());
    }

    /**
     * Зчитує всі поля книги з клавіатури. Кожне поле перевіряється окремо,
     * тому при помилці перепитується лише воно.
     *
     * @param scanner Scanner, прив'язаний до System.in
     * @return створена книга
     */
    private static Book readBook(Scanner scanner) {
        String title = readValue(scanner, "Назва: ", Book::validateTitle);
        String author = readValue(scanner, "Автор: ", Book::validateAuthor);
        int year = readValue(scanner, 
            "Рік видання (" + Book.MIN_YEAR + "-" + Book.MAX_YEAR + "): ",
            line -> Book.validateYear(Integer.parseInt(line.trim())));
        int pages = readValue(scanner,
            "Кількість сторінок (" + Book.MIN_PAGES + "-" + Book.MAX_PAGES + "): ",
            line -> Book.validatePages(Integer.parseInt(line.trim())));
        double price = readValue(scanner, "Ціна (не менше 0): ",
            line -> Book.validatePrice(Double.parseDouble(line.trim().replace(',', '.'))));
        String isbn = readValue(scanner, "ISBN (10 або 13 цифр): ", Book::validateIsbn);
        Genre genre = readGenre(scanner);
        return new Book(title, author, year, pages, price, isbn, genre);
    }

    /**
     * Показує список жанрів і зчитує вибір користувача за номером.
     *
     * @param scanner Scanner, прив'язаний до System.in
     * @return обраний жанр
     */
    private static Genre readGenre(Scanner scanner) {
        Genre[] genres = Genre.values();
        System.out.println("Жанри:");
        for(int i = 0; i < genres.length; i++){
            System.out.println((i + 1) + ". " + genres[i].getDisplayName());
        }
        return readValue(scanner, "Оберіть жанр (1-" + genres.length + "): ", line -> {
            int number = Integer.parseInt(line.trim());
            if (number < 1 || number > genres.length) {
                throw new IllegalArgumentException("Оберіть номер від 1 до " + genres.length);
            }
            return genres[number - 1];
        });
    }

    /**
     * Універсальне зчитування значення з перевіркою. Запит повторюється,
     * доки парсер не поверне коректне значення.
     *
     * @param scanner Scanner, прив'язаний до System.in
     * @param prompt  запрошення до введення
     * @param parser  правило перетворення рядка у значення; кидає виняток, якщо рядок некоректний
     * @param <T>     тип результату
     * @return коректне значення
     */
    private static <T> T readValue(Scanner scanner, String prompt, Function<String, T> parser) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return parser.apply(line);
            } catch (NumberFormatException e) {
                System.out.println("Помилка: потрібно ввести число у правильному форматі.");
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }
    }
}
