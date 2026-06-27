package ru.sber.pract.beans;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
@Scope("prototype")
public class PrototypeBean {

    private static final Logger log = LoggerFactory.getLogger(PrototypeBean.class);

    private String id;

    @PostConstruct
    public void init(){
        this.id = UUID.randomUUID().toString();
        log.info("Создан новый экземпляр, id = {}",id);
    }

    public String getId(){
        return id;
    }
}
