package ru.sber.pract.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalcController {

    /**
     * Выполняет арифметическую операцию над двумя числами.
     *
     * @param op тип операции (add, sub, mult, div), передаётся в пути URL
     * @param a  первое число (параметр запроса, обязательный)
     * @param b  второе число (параметр запроса, обязательный)
     * @return строка с результатом операции или сообщение об ошибке
     */
    @GetMapping("/calc/{op}")
    public String calc(@PathVariable String op, @RequestParam double a, @RequestParam double b) {
        return switch (op.toLowerCase()) {
            case "add" -> "%s + %s = %s".formatted(a, b, (a + b));
            case "sub" -> "%s - %s = %s".formatted(a, b, (a - b));
            case "mult" -> "%s * %s = %s".formatted(a, b, (a * b));
            case "div" -> {
                if (b == 0) {
                    yield "Ошибка: деление на ноль!";
                } else {
                    yield "%s : %s = %s".formatted(a, b, (a / b));
                }
            }
            default -> "Неизвестная операция: " + op;
        };
    }
}
