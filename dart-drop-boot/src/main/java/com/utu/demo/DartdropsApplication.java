package com.utu.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;

@MapperScan(basePackages = {"com.utu.demo.mapper"})
@SpringBootApplication
public class DartdropsApplication {

    public static void main(String[] args) {

        //SpringApplication.run(DartdropsApplication.class, args);
        new SpringApplicationBuilder(DartdropsApplication.class).profiles().run(args);
    }
}
