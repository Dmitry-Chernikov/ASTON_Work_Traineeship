package org.work3.proxy;

import org.work3.builder.Parameter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Create by dmitry on 11.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 11.11.2025
 * @project : astonworkhome
 * Class ConfigParameters
 */

/**
 * Класс ConfigParameters реализует интерфейс Loading и предназначен для загрузки
 * конфигурации из текстового файла, содержащего параметры измерений.
 * Каждая строка файла представляет собой описание одного параметра, разделённое табуляцией.
 * При создании экземпляра класса автоматически выполняется загрузка данных с диска.
 */
public class ConfigParameters implements Loading {
    /**
     * Имя файла конфигурации, из которого будут загружаться параметры.
     */
    private String fileName;

    /**
     * Список параметров, загруженных из файла. Содержит объекты класса Parameter,
     * каждый из которых включает имя, источник данных, единицу измерения и стратегию сбора данных.
     */
    List<Parameter> params;

    /**
     * Конструктор класса ConfigParameters.
     * Принимает имя файла конфигурации и сразу инициирует загрузку данных с диска.
     *
     * @param fileName имя файла конфигурации (с путём, если необходимо)
     */
    public ConfigParameters(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    /**
     * Приватный метод, отвечающий за загрузку и парсинг файла конфигурации.
     * Читает все строки из файла, разбивает каждую строку по символу табуляции
     * и создаёт объекты Parameter с соответствующими параметрами.
     * Поддерживает источники данных: RS485, USB, PCI (через enum SourceType).
     * Обрабатывает возможные исключения, возникающие при чтении файла.
     */
    private void loadFromDisk() {
        List<Parameter> params = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Paths.get(fileName));
            for (String line : lines) {
                String[] fields = line.split("\t");
                SourceType sourcesType = SourceType.valueOf(fields[1].trim());
                params.add(new Parameter.Builder()
                            .setName(fields[0])
                            .setSources(sourcesType)
                            .setUnit(fields[2])
                            .build());
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Неизвестный тип источника");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        } catch (FileAlreadyExistsException e) {
            System.out.println("File already exists");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        this.params = params;
    }

    /**
     * Возвращает список загруженных параметров конфигурации.
     * Данный метод позволяет получить доступ к параметрам после их загрузки из файла.
     *
     * @return список объектов Parameter, представляющих измеряемые параметры
     */
    public List<Parameter> getConfigParams() {
        return this.params;
    }
}
