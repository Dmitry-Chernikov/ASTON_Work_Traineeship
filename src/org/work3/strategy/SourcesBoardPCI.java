package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class SourcesBoardPCI
 */

import org.work3.SimulationDataMeasurements;

/**
 * Класс SourcesBoardPCI реализует интерфейс DataAcquisition и предназначен для имитации сбора данных
 * с измерительной платы, подключённой по шине PCI.
 * Для симуляции измерений используется вспомогательный класс SimulationDataMeasurements.
 */
public class SourcesBoardPCI implements DataAcquisition {

    /**
     * Реализация метода collectData() интерфейса DataAcquisition.
     * Создаёт экземпляр SimulationDataMeasurements с параметрами (1 канал, 1 измерение, интервал 10 мс),
     * запускает выполнение измерений и возвращает первое (и единственное) значение результата.
     *
     * @return значение типа Double — результат симулированного измерения; может быть null
     */
    @Override
    public Double collectData() {
        SimulationDataMeasurements simulationMeasurements = new SimulationDataMeasurements(1, 1, 10);
        return simulationMeasurements.executeMeasurements().get(0).get(0);
    }

    /**
     * Возвращает строковое представление объекта, указывающее на источник данных.
     *
     * @return строка "Измерение с платы PCI", описывающая тип канала сбора данных
     */
    @Override
    public String toString() {
        return "PCI";
    }
}
