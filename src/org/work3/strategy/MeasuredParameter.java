package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class MeasuredParameter
 */

/**
 * Класс MeasuredParameter представляет параметр, значение которого измеряется с использованием
 * стратегии сбора данных. Реализует паттерн "Стратегия", позволяя динамически изменять источник
 * данных (например, RS485, USB, PCI) без изменения логики получения значения.
 */
public class MeasuredParameter {
    /**
     * Стратегия сбора данных, определяющая, как и откуда будет получено значение параметра.
     * Может быть установлена через метод setStrategyMeasure().
     */
    private DataAcquisition dataAcquisitionStrategy;

    /**
     * Устанавливает стратегию сбора данных для измерения параметра.
     *
     * @param dataAcquisitionStrategy объект, реализующий интерфейс DataAcquisition,
     *                                определяющий способ получения данных
     */
    public void setStrategyMeasure(DataAcquisition dataAcquisitionStrategy) {
        this.dataAcquisitionStrategy = dataAcquisitionStrategy;
    }

    /**
     * Возвращает значение измеряемого параметра, собранное с использованием текущей стратегии.
     * Если стратегия не установлена (равна null), вызов приведёт к NullPointerException.
     *
     * @return значение типа Double, полученное от текущей стратегии сбора данных,
     *         или null, если стратегия вернула null
     */
    public Double getParameter() {
        return dataAcquisitionStrategy.collectData();
    }
}
