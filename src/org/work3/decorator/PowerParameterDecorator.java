package org.work3.decorator;

import org.work3.builder.Parameter;

/**
 * Create by dmitry on 11.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 11.11.2025
 * @project : astonworkhome
 * Class PowerParameterDecorator
 */
public class PowerParameterDecorator extends Parameter implements CalculatedParameter{
    private Parameter tempIn;   // Температура на входе (подача)
    private Parameter tempOut;  // Температура на выходе (обратка)
    private Parameter flow;     // Расход (м³/ч)

    // Константа для перевода в кВт
    private static final double COEFFICIENT = 1.163;

    /**
     * Конструктор декоратора.
     *
     * @param nameParameter имя параметра мощности (например, "Тепловая мощность")
     * @param tempIn параметр температуры на входе (подача)
     * @param tempOut параметр температуры на выходе (обратка)
     * @param flow параметр расхода (м³/ч)
     */
    public PowerParameterDecorator(String nameParameter,
                                   Parameter tempIn,
                                   Parameter tempOut,
                                   Parameter flow) {
        super(nameParameter, null, "кВт");  // Источник не нужен — это вычисляемый параметр
        this.tempIn = tempIn;
        this.tempOut = tempOut;
        this.flow = flow;
    }

    /**
     * Рассчитывает тепловую мощность по формуле:
     * P = (T_in - T_out) × G × 1.163
     *
     * @return мощность в кВт, или null, если хотя бы одно значение не доступно
     */
    @Override
    public double calculatePower() {
        Double tIn = tempIn.getValueParameter();
        Double tOut = tempOut.getValueParameter();
        Double g = flow.getValueParameter();

        if (tIn == null || tOut == null || g == null) {
            return 0.0; //возвращаем ноль, если хотя бы одно значение не доступно
        }

        double deltaT = tIn - tOut;
        return deltaT * g * COEFFICIENT;
    }

    /**
     * Переопределяем получение значения — теперь оно вычисляется.
     *
     * @return рассчитанное значение мощности
     */
    @Override
    public Double getValueParameter() {
        return calculatePower();
    }

    /**
     * Улучшенное строковое представление.
     *
     * @return строка с именем и значением мощности
     */
    @Override
    public String toString() {
        return "Parameter{" +
                "Имя параметра= '" + getNameParameter() + '\'' +
                ",\t Тип измерителя= " + "Вычисляемый" +
                ",\t Значение параметра= " + String.format("%.2f", getValueParameter()) +
                ",\t Единица измерения= " + getUnit() +
                '}';
    }
}
