package org.work1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        /**
         * Создаем наборы книг для студентов.
         */
        List<Book> books1 = new MyArrayList<>();
        books1.add(new Book("book1.1", 1000, 1995));
        books1.add(new Book("book1.2", 300, 2004));
        books1.add(new Book("book1.3", 150, 1998));
        books1.add(new Book("book1.4", 950, 2010));
        books1.add(new Book("book1.5", 640, 2024));

        List<Book> books2 = new MyArrayList<>();
        books2.add(new Book("book2.1", 550, 1956));
        books2.add(new Book("book2.2", 356, 1967));
        books2.add(new Book("book2.3", 673, 2008));
        books2.add(new Book("book2.4", 100, 2003));
        books2.add(new Book("book2.5", 854, 1999));

        List<Book> books3 = new MyArrayList<>();
        books3.add(new Book("books3.1", 983, 2000));
        books3.add(new Book("books3.2", 344, 2016));
        books3.add(new Book("books3.3", 423, 1992));
        books3.add(new Book("books3.4", 656, 1986));
        books3.add(new Book("books3.5", 576, 2004));

        List<Book> books4 = new MyArrayList<>();
        books4.add(new Book("books4.1", 732, 2020));
        books4.add(new Book("books4.2", 255, 1976));
        books4.add(new Book("books4.3", 913, 2002));
        books4.add(new Book("books4.4", 290, 1884));
        books4.add(new Book("books4.5", 644, 2025));

        /**
         * Создаем список студентов, имена которых вводятся с клавиатуры.
         */
        List<Student> students = new MyArrayList<>();
        try {
            students.add(new Student(reader.readLine(), books1));
            students.add(new Student(reader.readLine(), books2));
            students.add(new Student(reader.readLine(), books3));
            students.add(new Student(reader.readLine(), books4));
            reader.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        /**
         * Обработка списка студентов:
         * 1. Вывод имен студентов в консоль.
         * 2. Получение всех книг из списков студентов.
         * 3. Сортировка книг по количеству страниц.
         * 4. Удаление дублирующихся книг.
         * 5. Фильтрация книг, выпущенных после 2000 года.
         * 6. Ограничение вывода до 3 первых книг.
         * 7. Получение года выпуска первой найденной книги.
         * 8. Вывод результата в консоль.
         */
        students.stream()
                // Вывод в консоль имён студентов
                .peek(System.out::println)
                // Получить для каждого студента набор книг
                .map(Student::getBooks)
                // Получить книги List<List<Book>> в Stream<Book>
                .flatMap(List::stream)
                // Сортировка книг по количеству страниц
                .sorted(Comparator.comparingInt(Book::getPages))
                // Оставить уникальные книги
                .distinct()
                // Отфильтровать книги, которые выпущены после 2000 года
                .filter(book -> book.getYear() > 2000)
                // Ограничить вывод до 3 книг
                .limit(3)
                // Получить из книг год выпуска
                .map(Book::getYear)
                // При помощи методов короткого замыкания вернуть Optional<Integer>
                .findFirst()
                // При помощи методов получения значения из Optional вывести результат
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Такая книга отсутствует")
                );
    }
}