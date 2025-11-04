// src/org/work2/Main.java
package org.work2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.List;

/**
 * Класс Main является точкой входа в приложение, предназначенное для сбора, форматирования
 * и записи данных измерений в файл с последующей возможностью чтения записанных данных.
 * Реализует взаимодействие с пользователем через консоль.
 * Данные сохраняются в формате CSV. Для последующего чтения и анализа в Excel или LibreOffice Calc.
 */
public class Main {

    /**
     * Основной метод приложения, запускающий процесс:
     * 1. Запрос у пользователя имени файла и режима записи (дописать или перезаписать).
     * 2. Выполнение измерений с помощью объекта Measurement.
     * 3. Форматирование результатов с помощью MeasurementFormatter.
     * 4. Запись отформатированных данных в файл через FileIO.
     * 5. Предложение пользователю прочитать содержимое записанного файла.
     * Ресурсы ввода закрываются автоматически с использованием try-with-resources.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        // Создание экземпляра класса Measurement с параметрами:
        // 20 каналов, 10 циклов измерений, интервал 500 мс между циклами
        Measurement measurement = new Measurement(20, 10, 500);

        // Создание экземпляра форматировщика данных измерений
        MeasurementFormatter formatter = new MeasurementFormatter();

        // Создание экземпляра класса для работы с файлами
        FileIO fileIO = new FileIO();

        // Переменная для хранения имени файла, введённого пользователем
        String fileName = null;

        // Использование try-with-resources для автоматического закрытия BufferedReader
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {

            // Цикл повторяется до успешного ввода имени файла и режима записи
            while (true) {
                try {
                    // Запрос у пользователя имени файла
                    System.out.println("Введите имя файла:");
                    fileName = reader.readLine();

                    // Проверка корректности имени файла
                    if (isInvalidFileName(fileName)) {
                        System.out.println("Некорректное имя файла. Допускаются только буквы, цифры, _ и -.");
                        continue;
                    }

                    // Запрос режима записи: дополнение или перезапись
                    System.out.println("Хотите добавить данные в конец файла? (да/нет)");
                    String append = reader.readLine();

                    // Обработка выбора пользователя
                    if ("да".equalsIgnoreCase(append)) {
                        // Выполнение измерений
                        List<List<Double>> measurements = measurement.executeMeasurements();
                        // Форматирование данных без заголовка (false)
                        String formattedData = formatter.formatMeasurements(measurements, false);
                        // Запись в файл с режимом дополнения (true)
                        fileIO.writeToFile(formattedData, fileName, true);
                        break; // Выход из цикла при успешной записи
                    } else if ("нет".equalsIgnoreCase(append)) {
                        // Выполнение измерений
                        List<List<Double>> measurements = measurement.executeMeasurements();
                        // Форматирование данных с заголовком (true)
                        String formattedData = formatter.formatMeasurements(measurements, true);
                        // Запись в файл с режимом перезаписи (false)
                        fileIO.writeToFile(formattedData, fileName, false);
                        break; // Выход из цикла при успешной записи
                    } else {
                        // Сообщение о неверном вводе
                        System.out.println("Введите 'да' или 'нет'.");
                    }
                } catch (DataAcquisitionException e) {
                    // Обработка ошибок, связанных с получением данных измерений
                    System.out.println("Ошибка измерения: " + e.getMessage());
                } catch (FileException e) {
                    // Обработка ошибок ввода-вывода при записи файлов
                    System.out.println("Ошибка ввода-вывода: " + e.getMessage());
                }
            }

            // Блок чтения файла по запросу пользователя
            if (fileName != null) {
                System.out.println("Хотите прочитать данные из файла? (да/нет)");
                String readChoice = reader.readLine();
                if ("да".equalsIgnoreCase(readChoice)) {
                    try {
                        // Чтение содержимого файла
                        String content = fileIO.readFromFile(fileName);
                        // Вывод содержимого на экран
                        System.out.println("Содержимое файла:\r\n" + content);
                    } catch (FileException e) {
                        // Обработка ошибок при чтении файла
                        System.out.println("Ошибка чтения файла: " + e.getMessage());
                    }
                }
            }

        } catch (IOException e) {
            // Обработка ошибок ввода-вывода на уровне консоли
            System.out.println("Ошибка ввода/вывода: " + e.getMessage());
        }
        // Ресурс reader автоматически закрывается здесь благодаря try-with-resources
    }

    /**
     * Проверяет, является ли переданное имя файла недопустимым.
     * Недопустимыми считаются: пустые имена, имена, содержащие опасные символы
     * или последовательности (например, "..", "/", "\", специальные символы),
     * а также имена "." и "..".
     *
     * @param name имя файла для проверки
     * @return true, если имя недопустимо; иначе false
     */
    private static boolean isInvalidFileName(String name) {
        if (name == null || name.isEmpty()) return true;
        return name.contains("..") ||
                name.contains("/") ||
                name.contains("\\") ||
                name.matches(".*[<>:\"|?*].*") ||
                name.equals(".") || name.equals("..");
    }
}