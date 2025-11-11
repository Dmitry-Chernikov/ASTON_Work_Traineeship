package org.work3.proxy;

import org.work3.builder.Parameter;

import java.util.List;

/**
 * Create by dmitry on 11.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 11.11.2025
 * @project : astonworkhome
 * Class ProxyLoading
 */

/**
 * Класс ProxyLoading реализует паттерн "Прокси" для отложенной загрузки конфигурации из файла.
 * Объект этого класса выступает в роли посредника между клиентом и реальным объектом загрузки ConfigParameters.
 * Фактическая загрузка данных из файла происходит только при первом вызове метода getConfigParams(),
 * что позволяет избежать избыточного чтения с диска, если конфигурация не требуется.
 */
public class ProxyLoading implements Loading {
    /**
     * Имя файла конфигурации, из которого будут загружены параметры.
     * Передаётся в конструктор и используется при создании реального объекта загрузки.
     */
    private String fileName;

    /**
     * Ссылка на реальный объект загрузки конфигурации.
     * Инициализируется при первом запросе данных (ленивая инициализация).
     * Пока не понадобится, объект ConfigParameters не создаётся.
     */
    private ConfigParameters configParameters;

    /**
     * Конструктор класса ProxyLoading.
     * Принимает имя файла конфигурации, но не начинает загрузку данных немедленно.
     *
     * @param fileName имя файла с конфигурацией параметров
     */
    public ProxyLoading(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Возвращает список параметров измерений, загруженных из файла.
     * При первом вызове создаёт экземпляр ConfigParameters и загружает данные с диска.
     * При последующих вызовах возвращает уже загруженные данные из кэшированного объекта.
     *
     * @return список объектов Parameter, представляющих измеряемые параметры
     */
    public List<Parameter> getConfigParams() {
        if (configParameters == null) {
            configParameters = new ConfigParameters(fileName);
        }
        return configParameters.getConfigParams();
    }
}
