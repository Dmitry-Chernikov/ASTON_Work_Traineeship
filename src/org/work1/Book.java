package org.work1;

import java.util.Objects;

/**
 * Create by dmitry on 28.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Book
 */

/**
 * Класс Book представляет собой модель книги, которая имеет название, количество страниц и год издания.
 * Класс реализует интерфейс Comparable<Book>, чтобы обеспечить возможность сравнения объектов Book по количеству страниц.
 */
public class Book implements Comparable<Book> {
    /**
     * Название книги.
     */
    private String name;

    /**
     * Количество страниц в книге.
     */
    private int pages;

    /**
     * Год издания книги.
     */
    private int year;

    /**
     * Конструктор класса Book.
     *
     * @param name  название книги
     * @param pages количество страниц
     * @param year  год издания
     */
    public Book(String name, int pages, int year) {
        this.name = name;
        this.pages = pages;
        this.year = year;
    }

    /**
     * Возвращает название книги.
     *
     * @return название книги
     */
    public String getName() {
        return name;
    }

    /**
     * Возвращает количество страниц в книге.
     *
     * @return количество страниц
     */
    public int getPages() {
        return pages;
    }

    /**
     * Возвращает год издания книги.
     *
     * @return год издания
     */
    public int getYear() {
        return year;
    }

    /**
     * Сравнивает текущую книгу с другой книгой по количеству страниц.
     *
     * @param o сравниваемая книга
     * @return отрицательное число, ноль или положительное число в зависимости от того,
     *         меньше ли, равно или больше количество страниц текущей книги по сравнению с книгой o
     */
    @Override
    public int compareTo(Book o) {
        return Integer.compare(this.pages, o.pages);
    }

    /**
     * Проверяет, является ли переданный объект экземпляром класса Book и равен ли он текущему объекту.
     *
     * @param o объект для сравнения
     * @return true, если объекты равны; иначе false
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return pages == book.pages && year == book.year && Objects.equals(name, book.name);
    }

    /**
     * Возвращает хэш-код объекта Book, основываясь на его полях.
     *
     * @return хэш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, pages, year);
    }

    /**
     * Возвращает строковое представление объекта Book.
     *
     * @return строка в формате "название, количество страниц, год издания"
     */
    @Override
    public String toString() {
        return String.format("%s, %d, %d", name, pages, year);
    }
}
