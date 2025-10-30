package org.work1;

import java.util.HashSet;

/**
 * Create by dmitry on 28.10.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Work1.MyHashSet
 */

/**
 * Класс MyHashSet представляет собой пользовательскую реализацию множества, наследующую функциональность HashSet.
 * Дополняет стандартные операции вставки и удаления выводом информации о выполняемых действиях в консоль.
 *
 * @param <E> тип элементов, хранящихся в множестве
 */
public class MyHashSet<E> extends HashSet<E> {

    /**
     * Метод добавляет указанный элемент в множество.
     * Перед вызовом родительского метода add() выводит сообщение о добавлении элемента.
     *
     * @param e элемент, который необходимо добавить в множество
     * @return true, если элемент был успешно добавлен, false, если элемент уже присутствовал в множестве
     */
    @Override
    public boolean add(E e) {
        System.out.println("Добавление элемента: " + e);
        return super.add(e);
    }

    /**
     * Метод удаляет указанный элемент из множества.
     * Перед вызовом родительского метода remove() выводит сообщение об удалении элемента.
     *
     * @param o элемент, который необходимо удалить из множества
     * @return true, если элемент был успешно удален, false, если элемент отсутствовал в множестве
     */
    @Override
    public boolean remove(Object o) {
        System.out.println("Удаление элемента: " + o);
        return super.remove(o);
    }
}
