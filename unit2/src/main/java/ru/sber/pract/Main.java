package ru.sber.pract;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;
import ru.sber.pract.beans.PrototypeBean;
import ru.sber.pract.beans.SingletonBean;


@Configuration
@SpringBootApplication
public class Main implements CommandLineRunner {
    public static final Logger log = LoggerFactory.getLogger(Main.class);

    @Autowired
    private ApplicationContext context;

    public Main (ApplicationContext context){
        this.context = context;
    }

    @Override
    public void run(String... args){

        SingletonBean singletonBean1 = context.getBean(SingletonBean.class);
        SingletonBean singletonBean2 = context.getBean(SingletonBean.class);

        PrototypeBean id1 = context.getBean(PrototypeBean.class);
        PrototypeBean id2 = context.getBean(PrototypeBean.class);
        PrototypeBean id3 = context.getBean(PrototypeBean.class);

    }

    public static void main(String[] args){
        SpringApplication.run(Main.class, args);
    }
}
