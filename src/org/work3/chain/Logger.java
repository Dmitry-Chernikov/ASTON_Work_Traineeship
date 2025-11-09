package org.work3.chain;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class Logger
 */

/**
 * Абстрактный класс Logger представляет базовый логгер в цепочке обязанностей.
 * Определяет уровни логирования и механизм передачи сообщений следующему логгеру.
 */
public abstract class Logger {
    /**
     * Уровень INFO для информационных сообщений.
     */
    public static int INFO = 1;

    /**
     * Уровень DATA для записи данных полученных в результате измерений.
     */
    public static int DATA = 2;

    /**
     * Уровень DEBUG для отладочных сообщений.
     */
    public static int DEBUG = 3;

    /**
     * Уровень ERROR для сообщений об ошибках.
     */
    public static int ERROR = 4;

    /**
     * Текущий уровень логирования, при котором данный логгер будет обрабатывать сообщение.
     */
    protected int level;

    /**
     * Ссылка на следующий логгер в цепочке.
     */
    protected Logger nextLogger;

    /**
     * Устанавливает следующий логгер в цепочке обязанностей.
     *
     * @param nextLogger следующий логгер
     */
    public void setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
    }

    /**
     * Обрабатывает сообщение лога. Если уровень сообщения соответствует или превышает
     * уровень текущего логгера, сообщение записывается. Затем сообщение передаётся
     * следующему логгеру в цепочке, если он существует.
     *
     * @param level   уровень сообщения
     * @param message текст сообщения
     */
    public void logMessage(int level, String message) {
        if (this.level <= level) {
            write(message);
        }
        if (nextLogger != null) {
            nextLogger.logMessage(level, message);
        }
    }

    /**
     * Абстрактный метод записи сообщения. Должен быть реализован в подклассах.
     *
     * @param message текст сообщения для записи
     */
    abstract protected void write(String message);
}
