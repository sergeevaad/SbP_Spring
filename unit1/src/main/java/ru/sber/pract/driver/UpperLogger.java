package ru.sber.pract.driver;

import org.springframework.stereotype.Component;
import ru.sber.pract.services.LoggingService;

/**
 * Реализация {@link LoggingService}, которая выводит сообщения в верхнем регистре.
 */
@Component
public class UpperLogger implements LoggingService {

    /**
     * Выводит переданную строку в консоль, преобразуя все символы в верхний регистр.
     * @param s сообщение для логгирования.
     */
    @Override
    public void log(String s) {
        System.out.println(s.toUpperCase());
    }
}
