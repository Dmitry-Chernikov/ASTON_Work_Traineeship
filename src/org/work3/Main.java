package org.work3;

/**
 * Create by dmitry on 9.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 28.10.2025
 * @project : astonworkhome
 * Class Work1.MyArrayList
 */

import org.work3.chain.ConsoleLogger;
import org.work3.chain.ErrorLogger;
import org.work3.chain.Logger;
import org.work3.chain.MeasurementLogger;
import org.work3.strategy.DataAcquisition;
import org.work3.strategy.MeasuredParameter;
import org.work3.strategy.Parameter;
import org.work3.strategy.SourcesBoardPCI;
import org.work3.strategy.SourcesRS485;
import org.work3.strategy.SourcesUSB;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Реализовать паттерны: Стратегия, Цепочка обязанностей, Билдер, Прокси, Декоратор, Адаптер
 */

/**
 * Класс Main является точкой входа в приложение, демонстрирующим использование паттерна "Стратегия"
 * для сбора данных с различных измерительных устройств через единый интерфейс.
 * Программа создаёт параметры, связывает их с источниками данных, производит измерения
 * и выводит результаты в консоль.
 */
public class Main {

    /**
     * Основной метод программы, выполняющий следующие действия:
     * 1. Создаёт список параметров, каждый из которых привязан к определённому источнику данных
     *    (RS485, USB, PCI).
     * 2. Для каждого параметра устанавливает соответствующую стратегию сбора данных
     *    в объекте MeasuredParameter.
     * 3. Выполняет измерение значения с помощью текущей стратегии и сохраняет результат
     *    в объекте Parameter.
     * 4. Форматирует и выводит информацию обо всех измеренных параметрах в консоль.
     *
     * @param args массив аргументов командной строки (не используется)
     */
    public static void main(String[] args) {
        Logger dataLogger = new MeasurementLogger(Logger.DATA); // Создание первого логгера с уровнем DATA
        Logger infoLogger = new ConsoleLogger(Logger.INFO); // Создание второго логгера с уровнем INFO
        Logger errorLogger = new ErrorLogger(Logger.ERROR); // Создание третьего логгера с уровнем ERROR
        dataLogger.setNextLogger(infoLogger); // Установка следующего логгера после dataLogger, чтобы он обрабатывал сообщения с уровнем INFO
        infoLogger.setNextLogger(errorLogger); // Установка следующего логгера после infoLogger, чтобы он обрабатывал сообщения с уровнем ERROR

        // Создание списка для хранения измеряемых параметров
        List<Parameter> parameters = new ArrayList();

        // Создание экземпляров источников данных для разных интерфейсов подключения
        DataAcquisition sourcesRS485 = new SourcesRS485();
        DataAcquisition sourcesUSB = new SourcesUSB();
        DataAcquisition sourcesBoardPCI = new SourcesBoardPCI();

        // Добавление параметров с привязкой к конкретному источнику и указанием единицы измерения
        parameters.add(new Parameter("T203/1", sourcesRS485, "°C"));
        parameters.add(new Parameter("F506/1", sourcesUSB, "м3/ч"));
        parameters.add(new Parameter("P104/1", sourcesBoardPCI, "МПа"));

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