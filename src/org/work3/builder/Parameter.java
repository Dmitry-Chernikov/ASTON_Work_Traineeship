package org.work3.builder;

/**
 * Create by dmitry on 09.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 09.11.2025
 * @project : astonworkhome
 * Class Parameter
 */

import org.work3.proxy.SourceType;
import org.work3.strategy.DataAcquisition;
import org.work3.strategy.SourcesBoardPCI;
import org.work3.strategy.SourcesRS485;
import org.work3.strategy.SourcesUSB;

/**
 * Класс Parameter представляет измеряемый параметр, включающий его имя, источник данных,
 * текущее значение и единицу измерения. Реализует паттерн "Строитель" (Builder) для
 * гибкого и безопасного создания объектов с множеством необязательных параметров.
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
     * Защищённый конструктор класса Parameter.
     * Используется напрямую только внутри пакета. Для создания объектов извне
     * рекомендуется использовать вложенный класс Builder.
     *
     * @param nameParameter название параметра
     * @param dataAcquisition объект, реализующий интерфейс DataAcquisition, отвечающий за сбор данных
     * @param unit единица измерения параметра
     */
    protected Parameter(String nameParameter, DataAcquisition dataAcquisition, String unit) {
        this.nameParameter = nameParameter;
        this.dataAcquisition = dataAcquisition;
        this.unit = unit;
    }

    /**
     * Конструктор, инициализирующий объект Parameter с помощью встроенного строителя.
     * Все поля копируются из экземпляра Builder.
     *
     * @param builder экземпляр вложенного класса Builder, содержащий сконфигурированные параметры
     */
    public Parameter(Builder builder) {
        this.nameParameter = builder.nameParameter;
        this.dataAcquisition = builder.dataAcquisition;
        this.unit = builder.unit;
    }

    /**
     * Вложенный статический класс Builder, реализующий паттерн "Строитель".
     * Позволяет пошагово конструировать объект Parameter с различными параметрами,
     * обеспечивая читаемость и контроль над созданием объекта.
     */
    public static class Builder {
        /**
         * Название параметра, устанавливаемое строителем.
         */
        private String nameParameter;

        /**
         * Источник данных для измерения, выбираемый на основе типа SourceType.
         */
        private DataAcquisition dataAcquisition;

        /**
         * Текущее значение параметра, устанавливаемое вручную (например, для вычисляемых параметров).
         */
        private Double valueParameter;

        /**
         * Единица измерения параметра.
         */
        private String unit;

        /**
         * Устанавливает имя измеряемого параметра.
         *
         * @param nameParameter строка с названием параметра
         * @return текущий экземпляр Builder для цепочки вызовов
         */
        public Builder setName(String nameParameter) {
            this.nameParameter = nameParameter;
            return this;
        }

        /**
         * Настраивает источник данных в зависимости от указанного типа.
         * Создаёт соответствующую реализацию DataAcquisition (RS485, USB, PCI)
         * или устанавливает null для вычисляемых параметров (CALCULATOR).
         *
         * @param type тип источника данных, определённый в перечислении SourceType
         * @return текущий экземпляр Builder для цепочки вызовов
         * @throws IllegalArgumentException если передан неизвестный тип источника
         */
        public Builder setSources(SourceType type) {
            switch (type) {
                case RS485:
                    this.dataAcquisition = new SourcesRS485();
                    break;
                case USB:
                    this.dataAcquisition = new SourcesUSB();
                    break;
                case PCI:
                    this.dataAcquisition = new SourcesBoardPCI();
                    break;
                case CALCULATOR:
                    this.dataAcquisition = null;
                    break;
                default: throw new IllegalArgumentException("Неизвестный тип источника данных: " + type);
            }
            return this;
        }

        /**
         * Устанавливает значение параметра вручную.
         * Используется, например, для параметров, значения которых вычисляются декораторами.
         *
         * @param valueParameter значение параметра в виде Double
         * @return текущий экземпляр Builder для цепочки вызовов
         */
        public Builder setValue(Double valueParameter) {
            this.valueParameter = valueParameter;
            return this;
        }

        /**
         * Устанавливает единицу измерения параметра.
         *
         * @param unit строка с единицей измерения (например, "°C", "м³/ч", "кВт")
         * @return текущий экземпляр Builder для цепочки вызовов
         */
        public Builder setUnit(String unit) {
            this.unit = unit;
            return this;
        }

        /**
         * Создаёт и возвращает новый объект Parameter на основе текущих настроек строителя.
         *
         * @return сконструированный объект Parameter
         */
        public Parameter build () {
            return new Parameter(this);
        }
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
