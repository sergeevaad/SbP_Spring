package ru.sber.pract.services;

import org.springframework.stereotype.Repository;

/**
 * Реализация {@link Greeting}, возвращающая стандартное приветствие "Hello, {name}!".
 */
@Repository
public class GreetingData implements Greeting {

    /**
     * Возвращает приветствие в формате "Hello, {name}!".
     *
     * @param name имя пользователя
     * @return строка вида "Hello, {name}!"
     */
    @Override
    public String greetWithName(String name) {
        return "Hello, %s!".formatted(name);
    }
}
