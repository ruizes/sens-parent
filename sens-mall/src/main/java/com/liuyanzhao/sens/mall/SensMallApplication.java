package com.liuyanzhao.sens.mall;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class SensMallApplication {

    public static void main(String[] args) {
        SpringApplication.run(SensMallApplication.class, args);
    }

}
