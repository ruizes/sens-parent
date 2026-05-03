package com.liuyanzhao.sens.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SensBlogApplication {

    public static void main(String[] args) {
        SpringApplication.run(SensBlogApplication.class, args);
    }

}
