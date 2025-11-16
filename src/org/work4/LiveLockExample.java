package org.work4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Create by dmitry on 16.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 16.11.2025
 * @project : astonworkhome
 * Class LiveLockExample
 */

/**
 * Класс LiveLockExample демонстрирует ситуацию жизненной блокировки (livelock) в многопоточной среде.
 * Использует два объекта ReentrantLock и два потока, которые одновременно пытаются захватить замки
 * в противоположном порядке. При неудачной попытке захвата второго замка поток освобождает первый
 * и повторяет попытку. Из-за синхронных действий оба потока могут бесконечно повторять этот цикл,
 * не достигая прогресса — классический пример livelock.
 */
public class LiveLockExample {
    /**
     * Первый замок, используемый в демонстрации livelock.
     * Настроен как честный (fair), чтобы потоки получали замок в порядке запроса.
     */
    private Lock lock1 = new ReentrantLock(true);

    /**
     * Второй замок, используемый в демонстрации livelock.
     * Также настроен как честный.
     */
    private Lock lock2 = new ReentrantLock(true);

    /**
     * Точка входа в приложение.
     * Создаёт экземпляр LiveLockExample и запускает два потока,
     * выполняющих методы operation1 и operation2, что приводит к ситуации livelock.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LiveLockExample liveLock =  new LiveLockExample(); // Создаём экземпляр класса LiveLockExample.
        new Thread(liveLock::operation1, "T1").start(); // Запускаем поток T1, который выполняет метод operation1.
        new Thread(liveLock::operation2, "T2").start(); // Запускаем поток T2, который выполняет метод operation2.
    }

    /**
     * Метод, представляющий первую операцию, выполняемую потоком T1.
     * Поток сначала пытается захватить lock1, затем — lock2.
     * Если не удаётся захватить lock2, освобождает lock1 и повторяет попытку.
     * Из-за синхронных действий с методом operation2 может возникнуть livelock.
     */
    public void operation1 () {
        while (true) {
            try {
                lock1.tryLock(1000, TimeUnit.MILLISECONDS); // Попытка захвата замка с тайм-аутом 1 сек.
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("operation1 получила замок lock1, попробуем получить замок lock2.");
            try {
                Thread.sleep(1000); // Задержка для имитации работы.
            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (lock2.tryLock()) { // Попытка захвата второго замка.
                System.out.println("operation1 получила замок lock2.");
            } else {
                System.out.println("operation1 не может получить замок lock2, освобождаем замок lock1.");
                lock1.unlock(); // Освобождение первого замка.
                continue;
            }

            System.out.println("Выполнение operation1.");
            break;
        }
        lock2.unlock();
        lock1.unlock();
    }

    /**
     * Метод, представляющий вторую операцию, выполняемую потоком T2.
     * Поток сначала пытается захватить lock2, затем — lock1.
     * Если не удаётся захватить lock1, освобождает lock2 и повторяет попытку.
     * Из-за синхронных действий с методом operation1 может возникнуть livelock.
     *
     * Внимание: в условии if (lock2.tryLock()) ошибка — должен быть lock1.
     * Это приводит к логической ошибке: поток пытается повторно захватить уже захваченный lock2,
     * вместо попытки захвата lock1.
     */
    public void operation2 () {
        while (true) {
            try {
                lock2.tryLock(1000, TimeUnit.MILLISECONDS); // Попытка захвата замка с тайм-аутом 1 сек.
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("operation2 получила замок lock2, пробуем получить замок lock1.");
            try {
                Thread.sleep(1000); // Задержка для имитации работы.
            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (lock1.tryLock()) { // Попытка захвата второго замка.
                System.out.println("operation2 получила замок lock1.");
            } else {
                System.out.println("operation2 не может получить замок lock1, освобождаем замок lock2.");
                lock2.unlock();
                continue;
            }

            System.out.println("Выполнение operation2.");
            break;
        }
        lock1.unlock();
        lock2.unlock();
    }
}
