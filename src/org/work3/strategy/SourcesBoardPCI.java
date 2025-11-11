package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class SourcesBoardPCI
 */

import org.work3.adapter.MeasureAdapter;
import org.work3.old.SimulationDataMeasurements;

/**
 * Класс SourcesBoardPCI реализует интерфейс DataAcquisition и представляет собой стратегию сбора данных
 * с измерительной платы, подключённой по шине PCI. Использует паттерн "Адаптер" для интеграции
 * устаревшего API (SimulationDataMeasurements) с современным интерфейсом измерений (ModernMeasure).
 */
public class SourcesBoardPCI implements DataAcquisition {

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
     * @return строка "PCI", обозначающая измерительную плату PCI
     */
    @Override
    public String toString() {
        return "PCI";
    }
}
