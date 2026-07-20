package ru.sber.pract.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Пустой класс конфигурации, вся настройка выполняется через аннотации.
 */
@Configuration
@ComponentScan(basePackages = "ru.sber.unit1")
public class AppConfig {

}
