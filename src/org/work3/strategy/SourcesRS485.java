package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class SourcesRS485
 */

import org.work3.adapter.MeasureAdapter;
import org.work3.old.SimulationDataMeasurements;

/**
 * Класс SourcesRS485 реализует интерфейс DataAcquisition и представляет собой стратегию сбора данных
 * с устройства, подключённого по последовательной шине RS485. Использует паттерн "Адаптер" для интеграции
 * устаревшего API (SimulationDataMeasurements) с современным интерфейсом измерений (ModernMeasure).
 */
public class SourcesRS485 implements DataAcquisition {

    /**
     * Реализация метода collectData интерфейса DataAcquisition.
     * Использует адаптер (MeasureAdapter) для преобразования результата работы SimulationDataMeasurements
     * в формат, совместимый с современным интерфейсом измерений.
     *
     * @param simulationDataMeasurements объект, предоставляющий симулированные данные измерений
     * @return значение типа Double — результат измерения, полученный через адаптер;
     *         может быть null, если симулятор вернул null
     */
    @Override
    public Double collectData(SimulationDataMeasurements simulationDataMeasurements) {
        return new MeasureAdapter(simulationDataMeasurements).getModernMeasure();
    }

    /**
     * Возвращает строковое представление объекта, указывающее тип источника данных.
     * Используется для идентификации источника в логах и отладке.
     *
     * @return строка "RS485", обозначающая интерфейс подключения устройства
     */
    @Override
    public String toString() {
        return "RS485";
    }
}
