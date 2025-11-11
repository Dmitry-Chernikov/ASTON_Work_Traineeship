package org.work3.decorator;

/**
 * Create by dmitry on 11.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 11.11.2025
 * @project : astonworkhome
 * Interface CalculatedParameter
 */

/**
 * Интерфейс CalculatedParameter определяет контракт для объектов, способных выполнять вычисления
 * на основе значений других параметров. В данном случае интерфейс предназначен для расчёта
 * тепловой мощности по заданной физической формуле.
 */
public interface CalculatedParameter {
    /**
     * Метод для расчёта тепловой мощности.
     * Реализующие классы должны вычислить и вернуть значение мощности в киловаттах (кВт)
     * на основе разницы температур и расхода теплоносителя.
     *
     * @return значение рассчитанной мощности в кВт
     */
    double calculatePower();
}
