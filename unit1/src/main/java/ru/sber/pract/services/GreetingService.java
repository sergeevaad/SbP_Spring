package ru.sber.pract.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Сервисный класс, объединяющий логику приветствия и логирования.
 */
@Service
public class GreetingService {
    private Greeting greeting;
    private LoggingService loggingService;

    /**
     * Конструктор для внедрения зависимостей.
     *
     * @param greeting реализация интерфейса {@link Greeting}
     * @param loggingService  реализация {@link LoggingService}, явно указан бин с именем "upperLogger"
     */
    @Autowired
    public GreetingService(Greeting greeting,@Qualifier("upperLogger") LoggingService loggingService) {
        this.greeting = greeting;
        this.loggingService = loggingService;
    }


    /**
     * Основной метод сервиса:
     *   Логирует начало вызова с переданным именем
     *   Получает приветственное сообщение
     *   Выводит его в консоль
     *   Логирует завершение работы<
     *
     * @param name переданное имя
     */

    public void greet(String name){
        loggingService.log("Вызвано приветствие с именем: %s".formatted(name));
        String greet = greeting.greetWithName(name);
        System.out.println(greet);
        loggingService.log("Завершено");
    }
}
