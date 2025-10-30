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

public class MyArrayList<E> extends ArrayList<E> {
    private static final int CAPACITY_ARRAY = 16;

    private Object [] array;
    private int size;


    public MyArrayList() {
        this(CAPACITY_ARRAY);
    }

    public MyArrayList(int initialCapacity) {
        if (initialCapacity <= 0) throw new IllegalArgumentException("Illegal initial capacity");
        this.array = new Object[initialCapacity];
        this.size = 0;
    }

    @Override
    public boolean add(E e) {
        newCapacity(size + 1); // Увеличиваем размер массива при добавлении элемента если нужно
        System.out.println("Добавление элемента: " + e);
        array[size++] = e; // Добавление элемента в массив по строму индексу size и увеличение на 1 size, постфиксный инкремент
        return true;
    }

    @Override
    public E get(int index) {
        checkIndex(index); // Проверка на выход за границы массива
        System.out.println("Получение элемента по индексу: " + index);
        return (E) array[index]; // Сужение тиа Object в тип E
    }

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
        array[--size] = null; // Уменьшаем размер массива и присваиваем последнему элементу null, постфиксный декремент size, сначала уменьшаем size, потом присваиваем null
        return removedElement;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        if (array == null) throw new NullPointerException("Collection cannot be null");

        Object[] newElements = c.toArray();
        int numNew = newElements.length;

        if (numNew == 0) return false;

        ensureCapacity(size + numNew);
        System.out.println("Добавление коллекции: " + c);
        System.arraycopy(newElements, 0, array, size, numNew);
        size += numNew;

        return true;
    }

    private void newCapacity (int minCapacity){
        if (minCapacity < array.length) array = Arrays.copyOf(array, array.length * 2);
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}
