package org.work1;

import java.util.Objects;

/**
 * Create by dmitry on 28.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Work1.MyHashSet
 */

public class MyHashSet<E> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    private Node<E>[] table;
    private int size;
    private final float loadFactor;

    // Узел для разрешения коллизий методом цепочек
    private static class Node<E> {
        final E value;
        final int hash;
        Node<E> next;

        Node(E value, int hash, Node<E> next) {
            this.value = value;
            this.hash = hash;
            this.next = next;
        }
    }

    public MyHashSet() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    @SuppressWarnings("unchecked")
    public MyHashSet(int initialCapacity, float loadFactor) {
        if (initialCapacity <= 0) throw new IllegalArgumentException("Illegal initial capacity");
        if (loadFactor <= 0 || Float.isNaN(loadFactor)) throw new IllegalArgumentException("Illegal load factor");

        this.table = (Node<E>[]) new Node[initialCapacity];
        this.loadFactor = loadFactor;
        this.size = 0;
    }

    // Метод вставки
    public boolean add(E value) {
        if (value == null) throw new IllegalArgumentException("Null values not allowed");

        int hash = hash(value);
        int index = getIndex(hash, table.length);

        // Проверяем, существует ли уже элемент
        Node<E> current = table[index];
        while (current != null) {
            if (current.hash == hash && Objects.equals(current.value, value)) {
                return false; // Элемент уже существует
            }
            current = current.next;
        }

        // Добавляем новый элемент в начало цепочки
        table[index] = new Node<>(value, hash, table[index]);
        size++;

        // Проверяем необходимость расширения
        if (size > table.length * loadFactor) {
            resize();
        }

        return true;
    }

    // Метод удаления
    public boolean remove(Object value) {
        if (value == null) return false;

        int hash = hash(value);
        int index = getIndex(hash, table.length);

        Node<E> current = table[index];
        Node<E> previous = null;

        while (current != null) {
            if (current.hash == hash && Objects.equals(current.value, value)) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }

        return false;
    }

    // Вспомогательные методы
    private int hash(Object value) {
        return Math.abs(value.hashCode());
    }

    private int getIndex(int hash, int tableLength) {
        return hash % tableLength;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = table.length * 2;
        Node<E>[] newTable = (Node<E>[]) new Node[newCapacity];

        // Перехеширование всех элементов
        for (Node<E> node : table) {
            while (node != null) {
                Node<E> next = node.next;
                int newIndex = getIndex(node.hash, newCapacity);
                node.next = newTable[newIndex];
                newTable[newIndex] = node;
                node = next;
            }
        }

        table = newTable;
    }


    public int size() {
        return size;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;

        for (Node<E> node : table) {
            while (node != null) {
                if (!first) {
                    sb.append(", ");
                }
                sb.append(node.value);
                first = false;
                node = node.next;
            }
        }

        sb.append("]");
        return sb.toString();
    }
}