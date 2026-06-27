package ru.sber.pract.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalcController {

    @GetMapping("/calc/{op}")
    public String calc(@PathVariable String op, @RequestParam double a, @RequestParam double b){
        return switch (op.toLowerCase()) {
            case "add" -> "%s + %s = %s".formatted(a, b, (a + b));
            case "sub" -> "%s - %s = %s".formatted(a, b, (a - b));
            case "mult" -> "%s * %s = %s".formatted(a, b, (a * b));
            case "div" -> "%s : %s = %s".formatted(a, b, (a / b));
            default -> "Неизвестная операция: " + op;
        };
    }
}
