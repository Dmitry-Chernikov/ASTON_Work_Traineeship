package org.work3.chain;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class ConsoleLogger
 */

/**
 * Конкретный логгер, выводящий сообщения в консоль.
 */
public class ConsoleLogger extends Logger {
    /**
     * Конструктор инициализирует логгер с указанным уровнем.
     *
     * @param level уровень логирования для этого логгера
     */
    public ConsoleLogger(int level) {
        this.level = level;
    }

    /**
     * Записывает сообщение в консоль с префиксом "Console:".
     *
     * @param message текст сообщения
     */
    protected void write(String message) {
        System.out.println("Console: \n" + message);
    }
}