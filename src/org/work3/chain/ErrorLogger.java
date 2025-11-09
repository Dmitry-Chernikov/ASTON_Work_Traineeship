package org.work3.chain;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class ErrorLogger
 */

/**
 * Конкретный логгер, выводящий сообщения об ошибках.
 */
public class ErrorLogger extends Logger {
    /**
     * Конструктор инициализирует логгер с указанным уровнем.
     *
     * @param level уровень логирования для этого логгера
     */
    public ErrorLogger(int level) {
        this.level = level;
    }

    /**
     * Записывает сообщение в консоль с префиксом "Error:".
     *
     * @param message текст сообщения
     */
    protected void write(String message) {
        System.out.println("Error: " + message);
    }
}
