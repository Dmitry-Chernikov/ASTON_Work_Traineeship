package org.work2;

import java.io.IOException;

/**
 * Create by dmitry on 04.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 04.11.2025
 * @project : astonworkhome
 * Class FileException
 */

/**
 * Исключение FileException наследует IOException и используется для обработки ошибок,
 * связанных с операциями ввода-вывода в файловую систему. Применяется в классе FileIO
 * для централизованного выброса исключений при ошибках чтения или записи файлов.
 * Позволяет передавать детализированное сообщение об ошибке и включать исходное исключение.
 */
public class FileException extends IOException {
    /**
     * Конструктор с сообщением об ошибке.
     *
     * @param message текстовое описание ошибки
     */
    public FileException(String message) {
        super(message);
    }

    /**
     * Конструктор с сообщением и вызывающим исключением.
     * Объединяет сообщение и сообщение исходного исключения.
     *
     * @param message текстовое описание ошибки
     * @param e исходное исключение IOException, которое вызвало данную ошибку
     */
    public FileException(String message, IOException e) {
        super(message + e.getMessage());
    }
}