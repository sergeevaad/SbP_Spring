package ru.sber.pract.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    private Greeting greeting;
    private LoggingService loggingService;

    @Autowired
    public GreetingService(Greeting greeting,@Qualifier("upperLogger") LoggingService loggingService) {
        this.greeting = greeting;
        this.loggingService = loggingService;
    }


    public void greet(String name){
        loggingService.log("Вызвано приветствие с именем: %s".formatted(name));
        String greet = greeting.greetWithName(name);
        System.out.println(greet);
        loggingService.log("Завершено");
    }
}
