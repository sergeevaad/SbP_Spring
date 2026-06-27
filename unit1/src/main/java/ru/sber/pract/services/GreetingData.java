package ru.sber.pract.services;

import org.springframework.stereotype.Repository;

@Repository
public class GreetingData implements Greeting {
    @Override
    public String greetWithName(String name) {
        return "Hello, %s!".formatted(name);
    }
}
