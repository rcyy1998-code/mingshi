package com.yq.ms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;

@SpringBootApplication
@MapperScan(basePackages = "com.yq.ms.mapper.*")
public class JsApplication {
    public static void main(String[] args) {
        SpringApplication.run(JsApplication.class,args);
    }

}
