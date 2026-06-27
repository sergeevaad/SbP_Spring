package ru.sber.pract;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.sber.pract.config.AppConfig;
import ru.sber.pract.services.GreetingService;

public class Main {
    public static void main(String[] args){
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        GreetingService greetingService = context.getBean(GreetingService.class);
        greetingService.greet("Anastasia");
    }
}
