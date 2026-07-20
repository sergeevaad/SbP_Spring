package ru.sber.pract.driver;
import org.springframework.stereotype.Component;
import ru.sber.pract.services.LoggingService;

/**
 * Реализация {@link LoggingService}, которая выводит сообщения в нижнем регистре.
 */
@Component
public class LowerLogger implements LoggingService {

    /**
     * Выводит переданную строку в консоль, преобразуя все символы в нижний регистр.
     * @param s сообщение для логгирования.
     */
    @Override
    public void log(String s) {
        System.out.println(s.toLowerCase());
    }
}
