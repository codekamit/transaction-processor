package com.orm.learn_orm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@EnableRetry
@SpringBootApplication
public class LearnOrmApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearnOrmApplication.class, args);
    }

}
