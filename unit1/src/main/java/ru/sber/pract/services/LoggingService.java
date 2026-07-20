package ru.sber.pract.services;

/**
 * Интерфейс сервиса логгирования.
 */
public interface LoggingService {

    /**
     * Выполняет логгирование переданой строки.
     * @param s сообщение для логгирования.
     */
    void log(String s);
}
