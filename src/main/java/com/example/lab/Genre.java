package com.example.lab;

/**
 * Жанр книги. Задає фіксований набір допустимих значень.
 * 
 */
public enum Genre {
    /** Поезія. */
    POETRY("Поезія"),
    /** Роман. */
    NOVEL("Роман"),
    /** Фентезі. */
    FANTASY("Фентезі"),
    /** Наукова фантастика. */
    SCIENCE_FICTION("Наукова фантастика"),
    /** Детектив. */
    DETECTIVE("Детектив"),
    /** Історична література. */
    HISTORY("Історія"),
    /** Наукова література. */
    SCIENCE("Наукова література"),
    /** Інший жанр. */
    OTHER("Інше");

    private final String displayName;

    /**
     * Створює жанр із назвою для відображення.
     *
     * @param displayName назва жанру українською
     */
    Genre(String displayName) {
        this.displayName = displayName;
    }

    /** @return назва жанру для відображення користувачу */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Повертає назву жанру для відображення.
     *
     * @return назва жанру українською
     */
    @Override
    public String toString() {
        return displayName;
    }
}
