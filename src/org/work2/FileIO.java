package org.work2;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;

/**
 * Create by dmitry on 04.11.2025
 *
 * @author : Dmitry Chernikov
 * @date : 04.11.2025
 * @project : astonworkhome
 * Class FileIO
 */

/**
 * Класс FileIO предназначен для работы с файлами: чтения и записи данных.
 * Инкапсулирует операции ввода-вывода, обеспечивая удобный интерфейс для взаимодействия с файловой системой.
 * Использует потоки ввода-вывода Java (InputStream, OutputStream) и обрабатывает исключения,
 * выбрасывая пользовательское исключение FileException при ошибках.
 */
public class FileIO {
    /**
     * Создаёт поток вывода (OutputStream) для записи в указанный файл.
     * Поддерживает режим добавления данных (append), если файл уже существует.
     *
     * @param fileName имя файла, в который будет производиться запись
     * @param append   флаг, определяющий режим записи: true — данные будут дописаны в конец файла,
     *                 false — файл будет перезаписан с начала
     * @return экземпляр OutputStream, готовый к записи данных
     * @throws IOException если не удалось создать поток вывода (например, нет прав доступа к файлу)
     */
    public OutputStream getOutputStream(String fileName, boolean append) throws IOException {
        return new FileOutputStream(fileName, append);
    }

    /**
     * Создаёт поток ввода (InputStream) для чтения данных из указанного файла.
     *
     * @param fileName имя файла, из которого будет производиться чтение
     * @return экземпляр InputStream, готовый к чтению данных
     * @throws FileNotFoundException если указанный файл не существует или недоступен
     */
    public InputStream getInputStream(String fileName) throws FileNotFoundException {
        return new FileInputStream(fileName);
    }

    /**
     * Записывает строку данных в файл.
     * Использует внутренний метод getOutputStream для получения потока записи.
     * Данные преобразуются в байты с использованием системной кодировки.
     * Ресурсы автоматически закрываются после выполнения операции.
     *
     * @param data     строка, которую необходимо записать в файл
     * @param fileName имя файла для записи
     * @param append   флаг режима записи: true — добавить в конец, false — перезаписать файл
     * @throws FileException если произошла ошибка ввода-вывода при записи в файл
     */
    public void writeToFile(String data, String fileName, boolean append) throws FileException {
        try (OutputStream out = getOutputStream(fileName, append)) {
            out.write(data.getBytes());
        } catch (IOException e) {
            throw new FileException("Ошибка записи в файл", e);
        }
    }

    /**
     * Считывает содержимое файла построчно и возвращает его в виде строки.
     * Использует внутренний метод getInputStream для открытия файла.
     * Каждая прочитанная строка добавляется в результат с разделителем строк,
     * соответствующим операционной системе.
     * Ресурсы автоматически закрываются после чтения.
     *
     * @param fileName имя файла, который необходимо прочитать
     * @return строка, содержащая всё содержимое файла, или пустая строка, если файл пуст
     * @throws FileException если файл не найден или произошла ошибка при чтении
     */
    public String readFromFile(String fileName) throws FileException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(getInputStream(fileName)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append(System.lineSeparator());
            }
        } catch (FileNotFoundException e) {
            throw new FileException("Файл не найден", e);
        } catch (IOException e) {
            throw new FileException("Ошибка чтения файла", e);
        }
        return sb.toString();
    }
}