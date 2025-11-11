package org.work3.adapter;

/**
 * Create by dmitry on 11.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 11.11.2025
 * @project : astonworkhome
 * Interface ModernMeasure
 */


/**
 * Интерфейс ModernMeasure определяет контракт для классов, представляющих современные измерительные устройства.
 * Любой класс, реализующий этот интерфейс, должен предоставить метод для получения актуального значения измерения.
 */
public interface ModernMeasure {
    /**
     * Метод для получения значения измерения от современного устройства.
     *
     * @return значение типа Double, полученное в результате измерения; может возвращать null, если значение недоступно
     */
    Double getModernMeasure();
}
