package org.work4;

/**
 * Create by dmitry on 16.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 16.11.2025
 * @project : astonworkhome
 * Class TurnBasePrinting
 */

/**
 * Класс TurnBasedPrinting демонстрирует синхронизированное выполнение двух потоков,
 * которые по очереди выводят в консоль числа "1" и "2", начиная с "1".
 * Использует паттерн кооперации потоков через wait() и notify().
 */
public class TurnBasedPrinting {
    /**
     * Общий флаг, указывающий, какой поток должен выполняться следующим.
     * true — очередь потока, выводящего "1"; false — потока, выводящего "2".
     */
    private boolean turnForOne = true;

    /**
     * Объект монитора для синхронизации между потоками.
     * Оба потока используют его для вызова wait() и notify().
     */
    private final Object lock = new Object();

    /**
     * Точка входа в приложение.
     * Создаёт экземпляр TurnBasedPrinting и запускает два потока:
     * один для вывода "1", другой — для вывода "2".
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        TurnBasedPrinting printer = new TurnBasedPrinting();

        Thread thread1 = new Thread(printer::printOne, "Thread-1");
        Thread thread2 = new Thread(printer::printTwo, "Thread-2");

        thread1.start();
        thread2.start();
    }

    /**
     * Метод, выполняемый первым потоком.
     * Бесконечно выводит "1" в консоль, но только когда наступает его очередь.
     * После вывода передаёт ход второму потоку.
     */
    public void printOne() {
        while (true) {
            synchronized (lock) { // синхронизация по общему объекту lock
                while (!turnForOne) { // проверка очереди для первого потока (ожидание)
                    try {
                        lock.wait(); // ожидание, если очередь не для этого потока (1)
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt(); // обработка прерывания потока (1)
                        return;
                    }
                }
                System.out.print("1");
                turnForOne = false; // передача очереди второму потоку (2)
                lock.notify(); // уведомление второго потока о готовности
            }
        }
    }

    /**
     * Метод, выполняемый вторым потоком.
     * Бесконечно выводит "2" в консоль, но только когда наступает его очередь.
     * После вывода передаёт ход первому потоку.
     */
    public void printTwo() {
        while (true) {
            synchronized (lock) { // синхронизация по общему объекту lock
                while (turnForOne) { // проверка очереди для второго потока (ожидание)
                    try {
                        lock.wait(); // ожидание, если очередь не для этого потока (2)
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt(); // обработка прерывания потока (2)
                        return;
                    }
                }
                System.out.print("2");
                turnForOne = true; // передача очереди первому потоку (1)
                lock.notify(); // уведомление первого потока о готовности
            }
        }
    }
}
