package org.work4;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Create by dmitry on 16.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 16.11.2025
 * @project : astonworkhome
 * Class DeadLockExample
 */

/**
 * Класс DeadLockExample демонстрирует классическую ситуацию взаимной блокировки (deadlock)
 * в многопоточной среде Java. Два потока одновременно пытаются захватить два объекта ReentrantLock,
 * но в противоположном порядке, что приводит к тому, что каждый поток удерживает один замок
 * и ожидает другой, который удерживается вторым потоком — возникает deadlock.
 */
public class DeadLockExample {
    /**
     * Первый замок (lock1), используемый для синхронизации.
     * Настроен как честный (fair), чтобы потоки получали замок в порядке поступления запросов.
     */
    private Lock lock1 = new ReentrantLock(true);

    /**
     * Второй замок (lock2), используемый для синхронизации.
     * Также настроен как честный.
     */
    private Lock lock2 = new ReentrantLock(true);

    /**
     * Точка входа в приложение.
     * Создаёт экземпляр класса DeadLockExample и запускает два потока:
     * один выполняет метод operation1, другой — operation2.
     * Потоки захватывают замки в противоположном порядке, что приводит к deadlock.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        DeadLockExample deadLock =  new DeadLockExample(); // Создаём экземпляр класса DeadLockExample.
        new Thread(deadLock::operation1, "T1").start(); // Запускаем поток T1, который выполняет метод operation1.
        new Thread(deadLock::operation2, "T2").start(); // Запускаем поток T2, который выполняет метод operation2.
    }

    /**
     * Метод, выполняемый потоком T1.
     * Сначала захватывает lock1, затем, после паузы в 1 секунду, пытается захватить lock2.
     * Если в это время поток T2 уже захватил lock2 и ожидает lock1 — происходит deadlock.
     */
    public void operation1 () {
        lock1.lock(); // Захватываем lock1.
        System.out.println("operation1 захватил lock1, ждём 1 сек и захватываем lock2");
        try {
            Thread.sleep(1000); // Пауза в 1 секунду.
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lock2.lock(); // Попытка захватить lock2.
        System.out.println("operation1 захватил lock2");
        System.out.println("Вызов operation1 завершён");
        lock2.unlock(); // Освобождаем lock2.
        lock1.unlock(); // Освобождаем lock1.
    }

    /**
     * Метод, выполняемый потоком T2.
     * Сначала захватывает lock2, затем, после паузы в 1 секунду, пытается захватить lock1.
     * Если в это время поток T1 уже захватил lock1 и ожидает lock2 — происходит deadlock.
     */
    public void operation2 () {
        lock2.lock();
        System.out.println("operation2 захватил lock2, ждём 1 сек и захватываем lock1");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        lock1.lock();
        System.out.println("operation2 захватил lock1");
        System.out.println("Вызов operation2 завершён");
        lock1.unlock();
        lock2.unlock();
    }
}
