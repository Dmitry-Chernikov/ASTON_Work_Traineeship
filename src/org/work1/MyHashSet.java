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

/**
 * Класс MyHashSet представляет собой пользовательскую реализацию хэш-множества,
 * основанную на хэш-таблице с цепочками для разрешения коллизий.
 * Хранит уникальные элементы без допуска null-значений.
 *
 * @param <E> тип элементов, хранящихся в множестве
 */
public class MyHashSet<E> {
    /**
     * Стандартная начальная ёмкость хэш-таблицы по умолчанию.
     */
    private static final int DEFAULT_CAPACITY = 16;

    /**
     * Коэффициент заполнения по умолчанию, при превышении которого
     * происходит автоматическое расширение таблицы.
     */
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;

    /**
     * Массив узлов (цепочек) для хранения элементов.
     */
    private Node<E>[] table;

    /**
     * Текущее количество элементов в множестве.
     */
    private int size;

    /**
     * Коэффициент заполнения, определяющий момент расширения таблицы.
     */
    private final float loadFactor;

    /**
     * Внутренний класс, представляющий узел в цепочке коллизий.
     * Каждый узел содержит значение, его хэш-код и ссылку на следующий узел.
     *
     * @param <E> тип значения узла
     */
    private static class Node<E> {
        /**
         * Значение, хранящееся в узле.
         */
        final E value;

        /**
         * Хэш-код значения, сохранённый для оптимизации.
         */
        final int hash;

        /**
         * Ссылка на следующий узел в цепочке (для разрешения коллизий).
         */
        Node<E> next;

        /**
         * Конструктор узла.
         *
         * @param value значение узла
         * @param hash  хэш-код значения
         * @param next  следующий узел в цепочке
         */
        Node(E value, int hash, Node<E> next) {
            this.value = value;
            this.hash = hash;
            this.next = next;
        }
    }

    /**
     * Конструктор по умолчанию.
     * Создаёт множество с ёмкостью по умолчанию и коэффициентом заполнения 0.75.
     */
    public MyHashSet() {
        this(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    /**
     * Конструктор с заданием начальной ёмкости и коэффициента заполнения.
     *
     * @param initialCapacity начальная ёмкость таблицы
     * @param loadFactor      коэффициент заполнения
     * @throws IllegalArgumentException если initialCapacity <= 0 или loadFactor <= 0 или NaN
     */
    @SuppressWarnings("unchecked")
    public MyHashSet(int initialCapacity, float loadFactor) {
        if (initialCapacity <= 0) throw new IllegalArgumentException("Illegal initial capacity");
        if (loadFactor <= 0 || Float.isNaN(loadFactor)) throw new IllegalArgumentException("Illegal load factor");

        this.table = (Node<E>[]) new Node[initialCapacity];
        this.loadFactor = loadFactor;
        this.size = 0;
    }

    /**
     * Добавляет указанный элемент в множество, если его ещё нет.
     *
     * @param value элемент для добавления
     * @return true, если элемент был добавлен; false, если элемент уже присутствует
     * @throws IllegalArgumentException если значение равно null
     */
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

    /**
     * Удаляет указанный элемент из множества.
     *
     * @param value элемент для удаления
     * @return true, если элемент был найден и удалён; иначе false
     */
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

    /**
     * Вычисляет хэш-код для заданного значения.
     *
     * @param value объект, для которого вычисляется хэш-код
     * @return абсолютное значение хэш-кода
     */
    private int hash(Object value) {
        return Math.abs(value.hashCode());
    }

    /**
     * Определяет индекс в массиве таблицы на основе хэш-кода и длины массива.
     *
     * @param hash        хэш-код
     * @param tableLength длина массива таблицы
     * @return индекс в массиве
     */
    private int getIndex(int hash, int tableLength) {
        return hash % tableLength;
    }

    /**
     * Увеличивает ёмкость таблицы в два раза и перераспределяет все элементы.
     */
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

    /**
     * Возвращает текущее количество элементов в множестве.
     *
     * @return размер множества
     */
    public int size() {
        return size;
    }

    /**
     * Возвращает строковое представление множества в виде списка элементов.
     *
     * @return строка в формате "[элемент1, элемент2, ...]"
     */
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