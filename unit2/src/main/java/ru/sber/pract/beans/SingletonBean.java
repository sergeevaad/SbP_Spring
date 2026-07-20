package ru.sber.pract.beans;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Бин с областью видимости singleton.
 * Существует только один экземпляр этого бина в контексте Spring-приложения.
 */
@Component
public class SingletonBean {

    /**
     * Номер задания из properties.
     */
    @Value("${app.task-number}")
    private String taskNum;

    /**
     * Имя автора из properties.
     */
    @Value("${app.author}")
    private String author;

    /**
     * Сообщение из properties.
     */
    @Value("${app.message}")
    private String message;

    /**
     * Метод, вызываемый автоматически после создания бина.
     * Выводит в консоль значения всех трёх внедрённых свойств в следующем порядке.
     */
    @PostConstruct
    public void init(){
        System.out.println(taskNum);
        System.out.println(message);
        System.out.printf("Dev: %s%n", author);
    }
}
