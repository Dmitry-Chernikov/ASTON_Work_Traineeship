package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class MeasuredParameter
 */

import org.work3.old.SimulationDataMeasurements;

/**
 * Класс MeasuredParameter реализует паттерн "Стратегия" и предназначен для выполнения измерений
 * с использованием различных источников данных. Позволяет динамически изменять способ
 * получения данных (стратегию) без изменения клиентского кода.
 */
public class MeasuredParameter {

    /**
     * Текущая стратегия сбора данных, определяющая способ получения измеряемого значения.
     * Может быть изменена во время выполнения программы с помощью метода setStrategyMeasure().
     */
    private DataAcquisition dataAcquisitionStrategy;

    /**
     * Экземпляр симулятора измерений, используемый для генерации тестовых данных.
     * Создаётся при первом обращении к методу getParameter(), если ещё не инициализирован.
     */
    private SimulationDataMeasurements simulationDataMeasurements;

    /**
     * Устанавливает стратегию сбора данных для выполнения измерений.
     * Позволяет изменять источник данных во время выполнения программы.
     *
     * @param dataAcquisitionStrategy объект, реализующий интерфейс DataAcquisition,
     *                                определяющий конкретный способ получения данных
     */
    public void setStrategyMeasure(DataAcquisition dataAcquisitionStrategy) {
        this.dataAcquisitionStrategy = dataAcquisitionStrategy;
    }

    /**
     * Выполняет измерение с использованием текущей стратегии сбора данных.
     * При первом вызове инициализирует симулятор измерений с параметрами:
     * 1 канал, 1 измерение, интервал 10 мс.
     *
     * @return значение типа Double, полученное от текущей стратегии сбора данных;
     *         может быть null, если стратегия или симулятор вернули null
     */
    public Double getParameter() {
        if (simulationDataMeasurements == null) {
            simulationDataMeasurements = new SimulationDataMeasurements(1, 1, 10);
        }
        return dataAcquisitionStrategy.collectData(simulationDataMeasurements);
    }
}
