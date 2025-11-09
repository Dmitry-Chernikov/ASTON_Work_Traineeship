package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class SourcesRS485
 */

import org.work3.SimulationDataMeasurements;

/**
 * Класс SourcesRS485 реализует интерфейс DataAcquisition и предназначен для имитации сбора данных
 * с устройства или датчика, подключённого по линии связи RS485.
 * Для симуляции измерений используется вспомогательный класс SimulationDataMeasurements.
 */
public class SourcesRS485 implements DataAcquisition {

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
     * @return строка "Измерения по линии RS485", описывающая тип канала сбора данных
     */
    @Override
    public String toString() {
        return "RS485";
    }
}
