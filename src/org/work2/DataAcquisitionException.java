package org.work2;

/**
 * Create by dmitry on 04.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 04.11.2025
 * @project : astonworkhome
 * Class MyException
 */

/**
 * Исключение DataAcquisitionException наследует Exception и используется для сигнализации
 * о проблемах, возникающих в процессе сбора данных (например, при измерениях).
 * Может быть выброшено при отсутствии данных, сбое в работе датчиков или других ошибках,
 * связанных с получением информации. Содержит текстовое описание ошибки.
 */
public class DataAcquisitionException extends Exception {
    /**
     * Конструктор исключения с текстовым сообщением об ошибке.
     *
     * @param message описание причины исключения
     */
    public DataAcquisitionException(String message) {
        super(message);
    }
}