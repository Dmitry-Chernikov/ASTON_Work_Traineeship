package org.work3.strategy;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class Parameter
 */

/**
 * Класс Parameter представляет измеряемый параметр, включающий имя, единицу измерения,
 * источник данных (стратегию сбора) и текущее значение. Используется для моделирования
 * физических величин (например, температуры, давления), измеряемых с помощью различных устройств.
 */
public class Parameter {
    /**
     * Название измеряемого параметра (например, "Температура", "Давление").
     */
    private String nameParameter;

    /**
     * Стратегия сбора данных, определяющая способ получения значения параметра
     * (например, с платы PCI, по USB или RS485). Реализует интерфейс DataAcquisition.
     */
    private DataAcquisition dataAcquisition;

    /**
     * Текущее значение параметра, полученное в результате измерения.
     * Может быть null, если измерение ещё не проводилось или завершилось ошибкой.
     */
    private Double valueParameter;

    /**
     * Единица измерения параметра (например, "°C", "кПа", "В").
     */
    private String unit;

    /**
     * Конструктор класса Parameter.
     *
     * @param nameParameter название параметра
     * @param dataAcquisition объект, реализующий интерфейс DataAcquisition, отвечающий за сбор данных
     * @param unit единица измерения параметра
     */
    public Parameter(String nameParameter, DataAcquisition dataAcquisition, String unit) {
        this.nameParameter = nameParameter;
        this.dataAcquisition = dataAcquisition;
        this.unit = unit;
    }

    /**
     * Возвращает имя параметра.
     *
     * @return имя параметра в виде строки
     */
    public String getNameParameter() {
        return nameParameter;
    }

    /**
     * Устанавливает новое имя параметра.
     *
     * @param nameParameter новое имя параметра
     */
    public void setNameParameter(String nameParameter) {
        this.nameParameter = nameParameter;
    }

    /**
     * Возвращает текущую стратегию сбора данных.
     *
     * @return объект DataAcquisition, используемый для получения значений параметра
     */
    public DataAcquisition getDataAcquisition() {
        return dataAcquisition;
    }

    /**
     * Устанавливает новую стратегию сбора данных.
     *
     * @param dataAcquisition объект DataAcquisition, определяющий способ измерения
     */
    public void setDataAcquisition(DataAcquisition dataAcquisition) {
        this.dataAcquisition = dataAcquisition;
    }

    /**
     * Возвращает текущее значение параметра.
     *
     * @return значение параметра в виде Double или null, если значение не установлено
     */
    public Double getValueParameter() {
        return valueParameter;
    }

    /**
     * Устанавливает новое значение параметра.
     *
     * @param valueParameter новое значение параметра в виде Double
     */
    public void setValueParameter(Double valueParameter) {
        this.valueParameter = valueParameter;
    }

    /**
     * Возвращает единицу измерения параметра.
     *
     * @return единица измерения (например, "°C", "В") в виде строки
     */
    public String getUnit() {
        return unit;
    }

    /**
     * Возвращает строковое представление объекта Parameter.
     * Полезно для отладки и вывода информации о параметре в консоль.
     *
     * @return строка в формате:
     *         "Parameter{Имя параметра= '...', Тип измерителя= ..., Значение параметра= ..., Единица измерения= ...}"
     */
    @Override
    public String toString() {
        return "Parameter{" +
                "Имя параметра= '" + nameParameter + '\'' +
                ",\t Тип измерителя= " + dataAcquisition.toString() +
                ",\t Значение параметра= " + valueParameter +
                ",\t Единица измерения= " + unit +
                '}';
    }
}
