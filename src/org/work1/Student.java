package org.work1;

import java.util.List;

/**
 * Create by dmitry on 28.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Studet
 */

/**
 * Класс Student представляет собой модель студента, который имеет имя и список книг.
 */
public class Student {
    /**
     * Имя студента.
     */
    private String name;

    /**
     * Список книг, которые имеет студент.
     */
    private List<Book> books;

    /**
     * Конструктор класса Student.
     *
     * @param name  имя студента
     * @param books список книг студента
     */
    public Student(String name, List<Book> books) {
        this.name = name;
        this.books = books;
    }

    /**
     * Возвращает имя студента.
     *
     * @return имя студента
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает список книг студента.
     *
     * @return список книг
     */
    public List<Book> getBooks() {
        return books;
    }

    /**
     * Возвращает строковое представление объекта Student.
     *
     * @return строка в формате "Studet name: [имя], books: [список книг]"
     */
    @Override
    public String toString() {
        return String.format("Studet name: %s, books: %s", name, books);
    }
}
