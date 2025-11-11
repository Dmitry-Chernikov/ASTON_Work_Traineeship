package org.work3;

/**
 * Create by dmitry on 9.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Work1.MyArrayList
 */

import org.work3.builder.Parameter;
import org.work3.chain.ConsoleLogger;
import org.work3.chain.ErrorLogger;
import org.work3.chain.Logger;
import org.work3.chain.MeasurementLogger;
import org.work3.decorator.PowerParameterDecorator;
import org.work3.proxy.ProxyLoading;
import org.work3.strategy.MeasuredParameter;

import java.util.Iterator;
import java.util.List;

/**
 * Реализовать паттерны: Стратегия, Цепочка обязанностей, Билдер, Прокси, Декоратор, Адаптер
 */

public class Main {

    public static void main(String[] args) {
        Logger dataLogger = new MeasurementLogger(Logger.DATA); // Создание первого логгера с уровнем DATA
        Logger infoLogger = new ConsoleLogger(Logger.INFO); // Создание второго логгера с уровнем INFO
        Logger errorLogger = new ErrorLogger(Logger.ERROR); // Создание третьего логгера с уровнем ERROR
        dataLogger.setNextLogger(infoLogger); // Установка следующего логгера после dataLogger, чтобы он обрабатывал сообщения с уровнем INFO
        infoLogger.setNextLogger(errorLogger); // Установка следующего логгера после infoLogger, чтобы он обрабатывал сообщения с уровнем ERROR

        // Загрузка параметров из файла
        List<Parameter> parameters = new ProxyLoading("ConfigParameters.csv").getConfigParams();

        // Создание объекта для выполнения измерений с поддержкой смены стратегии
        MeasuredParameter measuredParameter = new MeasuredParameter();

        // Получение итератора для обхода всех параметров в списке
        Iterator iterator = parameters.iterator();
        // Параметра из списка
        Parameter parameter = null;

        try {
            // Цикл по всем параметрам для выполнения измерений
            while (iterator.hasNext()) {
                // Получение следующего параметра из списка
                parameter = (Parameter) iterator.next();
                // Установка стратегии измерения, соответствующей источнику данных параметра
                measuredParameter.setStrategyMeasure(parameter.getDataAcquisition());
                // Выполнение измерения и сохранение результата в параметре
                parameter.setValueParameter(measuredParameter.getParameter());
            }
        }catch (Exception e) {
            dataLogger.logMessage(Logger.ERROR, "Ошибка измерения параметра: " + parameter.getNameParameter() + "\n");
        }finally{
            dataLogger.logMessage(Logger.INFO, "Измерение параметра: " + parameter.getNameParameter() + "\n");
        }

        // Поиск нужных параметров по имени
        Parameter tempIn = parameters.stream()
                .filter(p -> p.getNameParameter().contains("T101/1"))
                .findFirst().orElse(null);

        Parameter tempOut = parameters.stream()
                .filter(p -> p.getNameParameter().contains("T203/1"))
                .findFirst().orElse(null);

        Parameter flow = parameters.stream()
                .filter(p -> p.getNameParameter().contains("F506/1"))
                .findFirst().orElse(null);

        // Создаём декоратор — добавляем "сверхспособность" вычислять мощность
        if (tempIn != null && tempOut != null && flow != null) {
            PowerParameterDecorator powerParam = new PowerParameterDecorator("Тепловая мощность W1", tempIn, tempOut, flow);
            parameters.add(powerParam); // Добавляем в список для вывода
        }

        // Создание строки для форматированного вывода результатов измерений
        StringBuilder sb = new StringBuilder();
        // Добавление строкового представления каждого параметра в буфер
        for (Parameter param : parameters) {
            sb.append(param.toString()).append("\n");
        }

        // Вывод всех результатов в консоль с использованием цепочки логгеров
        dataLogger.logMessage(Logger.DATA, sb.toString());
    }
}