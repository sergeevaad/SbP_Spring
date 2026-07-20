package ru.sber.pract.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

    /**
     * Возвращает приветствие для указанного имени.
     * @param name имя пользователя (необязательный параметр запроса, по умолчанию — пустая строка)
     * @return строка с приветствием:
     * "Привет, {name}!" — если имя указано</li>
     * "Привет!" — если имя не указано</li>
     */
    @GetMapping("/greet")
    public String greet(@RequestParam(required = false,defaultValue = "") String name){

        String nm = name.trim();

        if (nm.isEmpty()) return "Привет!";

        return "Привет, %s!".formatted(nm);
    }
}
