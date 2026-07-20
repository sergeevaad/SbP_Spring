package ru.sber.pract.beans;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Бин с областью видимости prototype.
 * Каждый запрос на получение этого бина создает новый экземпляр.
 */
@Component
@Scope("prototype")
public class PrototypeBean {

    private static final Logger log = LoggerFactory.getLogger(PrototypeBean.class);

    private String id;

    /**
     * Метод, вызываемый автоматически после создания бина.
     * Генерирует случайный UUID в качестве идентификатора и записывает сообщение в лог.
     */
    @PostConstruct
    public void init(){
        this.id = UUID.randomUUID().toString();
        log.info("Создан новый экземпляр, id = {}",id);
    }

    /**
     * Возвращает уникальный идентификатор данного экземпляра.
     *
     * @return строка с UUID, присвоенная при создании бина
     */
    public String getId(){
        return id;
    }
}
