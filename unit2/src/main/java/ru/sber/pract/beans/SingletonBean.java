package ru.sber.pract.beans;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SingletonBean {

    @Value("${app.task-number}")
    private String taskNum;

    @Value("${app.author}")
    private String author;

    @Value("${app.message}")
    private String message;

    @PostConstruct
    public void init(){
        System.out.println(taskNum);
        System.out.println(message);
        System.out.printf("Dev: %s%n", author);
    }
}
