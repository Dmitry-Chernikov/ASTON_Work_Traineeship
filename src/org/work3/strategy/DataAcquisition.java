package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Interface DataAcquisition
 */

/**
 * Интерфейс DataAcquisition определяет контракт для классов, осуществляющих сбор данных.
 * Любой класс, реализующий этот интерфейс, должен предоставить реализацию метода collectData,
 * который отвечает за получение или генерацию одного значения данных.
 */
public interface DataAcquisition {
    /**
     * Метод для сбора одного значения данных.
     *
     * @return значение типа Double, полученное в результате измерения, опроса датчика
     *         или другой операции сбора данных; может возвращать null, если значение недоступно
     */
    Double collectData();
}
