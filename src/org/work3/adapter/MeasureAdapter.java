package org.work3.adapter;

import org.work3.old.SimulationDataMeasurements;

/**
 * Create by dmitry on 11.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 11.11.2025
 * @project : astonworkhome
 * Class MeasureAdapter
 */

/**
 * Класс MeasureAdapter реализует паттерн "Адаптер", позволяющий интегрировать устаревший или несовместимый класс
 * SimulationDataMeasurements с современным интерфейсом ModernMeasure.
 * Адаптирует метод executeMeasurements() класса SimulationDataMeasurements к методу getModernMeasure() интерфейса ModernMeasure.
 */
public class MeasureAdapter implements ModernMeasure {
    /**
     * Экземпляр устаревшего класса, предоставляющего данные измерений.
     * Адаптер использует этот объект для получения результатов измерений.
     */
    SimulationDataMeasurements simulationMeasurements;

    /**
     * Конструктор адаптера, принимающий экземпляр класса SimulationDataMeasurements.
     *
     * @param simulationMeasurements объект, предоставляющий данные измерений, который необходимо адаптировать
     */
    public MeasureAdapter(SimulationDataMeasurements simulationMeasurements){
        this.simulationMeasurements = simulationMeasurements;
    }

    /**
     * Реализация метода интерфейса ModernMeasure.
     * Выполняет измерения с помощью объекта SimulationDataMeasurements и возвращает первое значение результата.
     * Адаптирует структуру данных (список списков) к простому значению Double.
     *
     * @return значение измерения в виде Double, извлекаемое из результата executeMeasurements();
     *         возвращает первое значение первого цикла измерений
     */
    public Double getModernMeasure() {
        return simulationMeasurements.executeMeasurements().get(0).get(0);
    }
}