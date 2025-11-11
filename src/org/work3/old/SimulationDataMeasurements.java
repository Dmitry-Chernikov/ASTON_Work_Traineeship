package org.work3.old;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;

/**
 * Create by dmitry on 03.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 03.11.2025
 * @project : astonworkhome
 * Class SimulationDataMeasurements
 */

/**
 * Класс SimulationDataMeasurements предназначен для моделирования процесса многоканальных измерений
 * с заданным количеством циклов и интервалом между ними. Генерирует случайные значения,
 * имитирующие показания датчиков (например, термопар), с контролем точности и логированием.
 */
public class SimulationDataMeasurements {

    /**
     * Максимальное значение температуры для термопары типа K (в градусах Цельсия).
     */
    private static final int MAX_THERMOCOUPLE_TYPE_K = 1300;

    /**
     * Количество каналов (датчиков), по которым проводятся измерения.
     * Определяет, сколько значений генерируется за один цикл измерения.
     */
    private final int numberOfChannels;

    /**
     * Общее количество циклов измерений, которое необходимо выполнить.
     * Каждый цикл включает измерения по всем каналам.
     */
    private final int numberOfMeasurements;

    /**
     * Интервал времени между циклами измерений, указанный в миллисекундах.
     * При значении 0 измерения выполняются подряд без задержек.
     */
    private final int intervalMeasurement;

    /**
     * Статический логгер для записи системных сообщений, связанных с работой класса,
     * включая предупреждения о прерывании процесса измерений.
     */
    private static final Logger logger = Logger.getLogger(SimulationDataMeasurements.class.getName());

    /**
     * Конструктор класса SimulationDataMeasurements, инициализирующий параметры измерений.
     *
     * @param numberOfChannels     количество каналов измерений; должно быть больше 0
     * @param numberOfMeasurements общее число циклов измерений; должно быть больше 0
     * @param intervalMeasurement  интервал между циклами в миллисекундах; не может быть отрицательным
     * @throws IllegalArgumentException если количество каналов или измерений не положительное,
     *                                  либо если интервал отрицательный
     */
    public SimulationDataMeasurements(int numberOfChannels, int numberOfMeasurements, int intervalMeasurement) {
        if (numberOfChannels <= 0 || numberOfMeasurements <= 0 || intervalMeasurement < 0) {
            throw new IllegalArgumentException("Invalid configuration");
        }
        this.numberOfChannels = numberOfChannels;
        this.numberOfMeasurements = numberOfMeasurements;
        this.intervalMeasurement = intervalMeasurement;
    }

    /**
     * Метод генерирует одно измеренное значение в диапазоне от 0 до максимального
     * значения термопары типа K (1300 °C). Результат округляется до двух знаков после запятой.
     *
     * @return значение типа double, представляющее собой симулированное показание датчика
     */
    private double getMeasure() {
        Double value = ThreadLocalRandom.current().nextDouble(0, MAX_THERMOCOUPLE_TYPE_K);
        return BigDecimal.valueOf(value)
                         .setScale(2, BigDecimal.ROUND_HALF_UP)
                         .doubleValue();
    }

    /**
     * Основной метод, выполняющий серию измерений в соответствии с заданными параметрами.
     * Для каждого измерения генерируется набор значений по всем каналам, результат
     * выводится в консоль и сохраняется в двумерный список. Между циклами выполняется
     * заданная пауза. При прерывании потока измерения завершаются досрочно.
     *
     * @return двумерный список значений типа List<List<Double>>, где внешний список
     *         соответствует циклам измерений, а внутренние — значениям по каналам.
     *         Возвращаются все успешно завершённые измерения на момент возврата.
     * @throws RuntimeException если возникает ошибка ввода-вывода (например, при работе с файлом)
     */
    public List<List<Double>> executeMeasurements() {
        List<List<Double>> measurements = new ArrayList<>();

        for (int i = 0; i < numberOfMeasurements; i++) {
            List<Double> measure = new ArrayList<>();
            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < numberOfChannels; j++) {
                double value = getMeasure();
                measure.add(value);
                sb.append(value).append("\t");
            }
            measurements.add(measure);
            System.out.println(sb); // Один вывод на цикл

            try {
                Thread.sleep(intervalMeasurement);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Восстанавливаем статус прерывания
                logger.warning("Измерения прерваны: " + e.getMessage());
                return measurements; // Прерываем выполнение и возвращаем частичные данные
            }
        }

        return measurements;
    }
}
