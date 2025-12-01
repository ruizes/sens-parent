package com.liuyanzhao.sens.music;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@MapperScan("com.liuyanzhao.sens.music.core.mapper")
public class SensMusicApplication {

    public static void main(String[] args) {
        SpringApplication.run(SensMusicApplication.class, args);
    }

}
