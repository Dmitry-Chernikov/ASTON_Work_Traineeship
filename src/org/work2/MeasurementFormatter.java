package org.work2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Create by dmitry on 03.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 03.11.2025
 * @project : astonworkhome
 * Class MeasurementFormatter
 */

/**
 * Класс MeasurementFormatter предназначен для преобразования двумерного списка измерений
 * в форматированную строку, пригодную для вывода или записи в файл. Поддерживает добавление
 * заголовков с названиями параметров и временных меток (дата и время) для каждой строки данных.
 * Предусмотрена обработка ошибок при отсутствии данных.
 */
public class MeasurementFormatter {

    /**
     * Форматтер для вывода даты в виде "день.месяц.год" (например, 13.06.2025).
     */
    private static final DateTimeFormatter FORMATTER_DATE = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Форматтер для вывода времени с миллисекундами в виде "часы:минуты:секунды.миллисекунды"
     * (например, 15:45:30.123).
     */
    private static final DateTimeFormatter FORMATTER_TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    /**
     * Поле для хранения текущего момента времени. Используется для согласованности временных меток
     * в пределах одного вызова форматирования. В текущей реализации не используется — время
     * запрашивается каждый раз при вставке в таблицу.
     */
    private LocalDateTime now;

    /**
     * Флаг, указывающий, нужно ли добавлять заголовок таблицы при форматировании.
     * Устанавливается при вызове метода formatMeasurements.
     */
    private boolean titleEnable = false;

    /**
     * Основной метод класса, преобразующий двумерный список измерений в строку с табличной структурой.
     * Поддерживает включение заголовка с названиями параметров. Проверяет корректность входных данных.
     *
     * @param data двумерный список значений типа Double, где каждая внутренняя строка — набор измерений
     *             по каналам в один момент времени
     * @param titleEnable флаг, указывающий, нужно ли включить строку заголовка в результат
     * @return строковое представление таблицы с измерениями, разделёнными табуляцией и переносами строк
     * @throws DataAcquisitionException если список данных null, пуст или содержит непрошитые каналы
     */
    public String formatMeasurements(List<List<Double>> data, boolean titleEnable) throws DataAcquisitionException {
        this.titleEnable = titleEnable;

        if (data == null || data.isEmpty()) {
            throw new DataAcquisitionException("Ошибка в измерениях");
        } else if (data.get(0).isEmpty()) {
            throw new DataAcquisitionException("Каналы не опрошены");
        }

        StringBuilder sb = new StringBuilder();
        if (titleEnable) {
            createTitleTable(sb, data);
        }
        createDataTable(sb, data);
        return sb.toString();
    }

    /**
     * Добавляет в StringBuilder строку заголовка таблицы.
     * Первые два столбца — "Дата" и "Время", далее — параметры каналов в формате "Parameter N °C".
     * Каждый заголовок отделён табуляцией, в конце строки добавляется перевод строки.
     *
     * @param sb   объект StringBuilder, в который добавляется заголовок
     * @param data двумерный список данных, используемый для определения количества каналов
     */
    private void createTitleTable(StringBuilder sb, List<List<Double>> data) {
        List<Double> channelList = data.get(0);
        sb.append("Дата").append("\t");
        sb.append("Время").append("\t");
        for (int i = 0; i < channelList.size(); i++) {
            sb.append("\"Parameter ").append(i + 1).append(" \n°C\"");
            if (i < channelList.size() - 1)  sb.append("\t");
        }
        sb.append(System.lineSeparator());
    }

    /**
     * Добавляет в StringBuilder строки с данными измерений.
     * Каждая строка начинается с временной метки (дата только в первой строке, время — в каждой),
     * далее следуют значения по каналам. Пропущенные значения заменяются на "---".
     * Столбцы разделяются табуляцией, строки — системным разделителем.
     *
     * @param sb   объект StringBuilder, в который добавляются строки данных
     * @param data двумерный список значений, которые необходимо вывести в виде таблицы
     */
    private void createDataTable(StringBuilder sb, List<List<Double>> data) {
        for (List<Double> row : data) {
            if (titleEnable) {
                sb.append(LocalDateTime.now().format(FORMATTER_DATE)).append("\t").append(LocalDateTime.now().format(FORMATTER_TIME)).append("\t");
                titleEnable = false;
            } else {
                sb.append(" ").append("\t").append(LocalDateTime.now().format(FORMATTER_TIME)).append("\t");
            }

            if (row == null) continue;

            for (int i = 0; i < row.size(); i++) {
                if (row.get(i) == null) {
                    sb.append("---");
                } else {
                    sb.append(Double.toString(row.get(i)));
                }
                if (i < row.size() - 1) {
                    sb.append("\t");
                } else {
                    sb.append(System.lineSeparator());
                }
            }
        }
    }
}