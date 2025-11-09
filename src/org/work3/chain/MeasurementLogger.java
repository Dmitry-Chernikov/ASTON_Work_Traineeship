package org.work3.chain;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class MeasurementLogger
 */

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 * Конкретный логгер, выводящий сообщения в консоль.
 */
public class MeasurementLogger extends Logger {
    /**
     * Конструктор инициализирует логгер с указанным уровнем.
     *
     * @param level уровень логирования для этого логгера
     */
    public MeasurementLogger(int level) {
        this.level = level;
    }

    /**
     * Записывает сообщение в консоль с префиксом "Console:".
     *
     * @param message текст сообщения
     */
    protected void write(String message) {
        try {
            Files.write(Paths.get(this.getClass().getSimpleName() + ".txt"), (message + "\n").getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }catch (FileNotFoundException e){
            System.out.println("File not found");
        }catch (FileAlreadyExistsException e) {
            System.out.println("File already exists");
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
