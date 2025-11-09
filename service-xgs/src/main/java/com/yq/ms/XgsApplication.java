package com.yq.ms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = "com.yq.ms.mapper.*")
public class XgsApplication {
    public static void main(String[] args) {
        SpringApplication.run(XgsApplication.class,args);
    }
}
