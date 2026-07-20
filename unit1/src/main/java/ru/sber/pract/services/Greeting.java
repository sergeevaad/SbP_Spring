package ru.sber.pract.services;

/**
 * Интерфейс сервиса приветствия
 */
public interface Greeting {
    /**
     * Формирует приветственное сообщение для указанного имени.
     *
     * @param name имя пользователя
     * @return строка с приветствием, содержащая переданное имя
     */
    String greetWithName(String name);
}
