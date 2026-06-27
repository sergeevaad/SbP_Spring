package ru.sber.pract.driver;

import org.springframework.stereotype.Component;
import ru.sber.pract.services.LoggingService;

@Component
public class UpperLogger implements LoggingService {

    @Override
    public void log(String s) {
        System.out.println(s.toUpperCase());
    }
}
