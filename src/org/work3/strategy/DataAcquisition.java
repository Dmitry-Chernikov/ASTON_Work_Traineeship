package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Interface DataAcquisition
 */

import org.work3.old.SimulationDataMeasurements;

/**
 * Интерфейс DataAcquisition определяет контракт для классов, реализующих стратегию сбора данных
 * из различных источников измерений. Паттерн "Стратегия" позволяет динамически изменять
 * способ получения данных без изменения клиентского кода.
 */
public interface DataAcquisition {
    /**
     * Метод для выполнения сбора данных с использованием заданного симулятора измерений.
     * Реализующие классы определяют конкретную логику получения значения, например,
     * через определённый интерфейс подключения (RS485, USB, PCI) или алгоритм вычисления.
     *
     * @param simulationDataMeasurements объект симулятора, предоставляющий данные измерений
     * @return значение типа Double, полученное в результате выполнения измерения;
     *         может возвращать null, если значение недоступно или измерение не удалось
     */
    Double collectData(SimulationDataMeasurements simulationDataMeasurements);
}
