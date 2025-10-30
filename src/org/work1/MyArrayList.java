package org.work1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

/**
 * Create by dmitry on 28.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Work1.MyArrayList
 */

/**
 * Класс MyArrayList представляет собой пользовательскую реализацию динамического массива.
 * Реализует базовые операции добавления, получения, удаления элементов и добавления коллекции,
 * а также автоматическое увеличение ёмкости при необходимости.
 *
 * @param <E> тип элементов, хранящихся в списке
 */
public class MyArrayList<E> extends ArrayList<E> {
    /**
     * Стандартная начальная ёмкость массива по умолчанию.
     */
    private static final int CAPACITY_ARRAY = 16;

    /**
     * Внутренний массив для хранения элементов списка.
     */
    private Object[] array;

    /**
     * Текущее количество элементов в списке.
     */
    private int size;

    /**
     * Конструктор по умолчанию создаёт список с начальной ёмкостью, равной CAPACITY_ARRAY.
     */
    public MyArrayList() {
        this(CAPACITY_ARRAY);
    }

    /**
     * Конструктор, инициализирующий список с указанной начальной ёмкостью.
     *
     * @param initialCapacity начальная ёмкость массива
     * @throws IllegalArgumentException если initialCapacity меньше или равно нулю
     */
    public MyArrayList(int initialCapacity) {
        if (initialCapacity <= 0) throw new IllegalArgumentException("Illegal initial capacity");
        this.array = new Object[initialCapacity];
        this.size = 0;
    }

    /**
     * Добавляет указанный элемент в конец списка.
     * При необходимости увеличивает ёмкость массива в два раза.
     * Выводит сообщение о добавлении элемента в консоль.
     *
     * @param e элемент, который необходимо добавить
     * @return всегда возвращает true, так как добавление всегда успешно
     */
    @Override
    public boolean add(E e) {
        newCapacity(size + 1); // Увеличиваем размер массива при добавлении элемента если нужно
        System.out.println("Добавление элемента: " + e);
        array[size++] = e; // Добавление элемента в массив по строго определённому индексу size и увеличение на 1, постфиксный инкремент
        return true;
    }

    /**
     * Возвращает элемент по указанному индексу.
     * Перед возвратом проверяет корректность индекса.
     * Выводит сообщение о получении элемента в консоль.
     *
     * @param index индекс запрашиваемого элемента
     * @return элемент, находящийся по указанному индексу
     * @throws IndexOutOfBoundsException если индекс меньше 0 или больше/равен текущему размеру
     */
    @Override
    public E get(int index) {
        checkIndex(index); // Проверка на выход за границы массива
        System.out.println("Получение элемента по индексу: " + index);
        return (E) array[index]; // Сужение типа Object к типу E
    }

    /**
     * Удаляет элемент по указанному индексу.
     * Сдвигает все последующие элементы влево и уменьшает размер списка.
     * Выводит сообщение об удалении элемента в консоль.
     *
     * @param index индекс удаляемого элемента
     * @return удалённый элемент
     * @throws IndexOutOfBoundsException если индекс выходит за допустимые границы
     */
    @Override
    public E remove(int index) {
        checkIndex(index);
        E removedElement = (E) array[index];
        // Сдвигаем элементы влево
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.out.println("Удаление элемента по индексу: " + index);
            System.arraycopy(array, index + 1, array, index, numMoved);
        }
        array[--size] = null; // Уменьшаем размер массива и присваиваем последнему элементу значение null, постфиксный декремент size
        return removedElement;
    }

    /**
     * Добавляет все элементы из указанной коллекции в конец списка.
     * При необходимости увеличивает ёмкость массива.
     * Выводит сообщение о добавлении коллекции в консоль.
     *
     * @param c коллекция, элементы которой нужно добавить
     * @return true, если список был изменён; false, если коллекция пуста
     * @throws NullPointerException если переданная коллекция равна null
     */
    @Override
    public boolean addAll(Collection<? extends E> c) {
        if (c == null) throw new NullPointerException("Collection cannot be null");
        Object[] newElements = c.toArray();
        int numNew = newElements.length;
        if (numNew == 0) return false;
        ensureCapacity(size + numNew);
        System.out.println("Добавление коллекции: " + c);
        System.arraycopy(newElements, 0, array, size, numNew);
        size += numNew;
        return true;
    }

    /**
     * Увеличивает ёмкость внутреннего массива, если текущего размера недостаточно.
     * Новая ёмкость устанавливается в два раза больше текущей.
     *
     * @param minCapacity минимальная требуемая ёмкость
     */
    private void newCapacity(int minCapacity) {
        if (minCapacity >= array.length) {
            array = Arrays.copyOf(array, array.length * 2);
        }
    }

    /**
     * Проверяет корректность индекса.
     * Выбрасывает исключение, если индекс выходит за границы допустимого диапазона.
     *
     * @param index индекс для проверки
     * @throws IndexOutOfBoundsException если индекс некорректен
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}
