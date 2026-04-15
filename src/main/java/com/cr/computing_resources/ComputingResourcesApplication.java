package com.cr.computing_resources;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.cr.computing_resources.mapper") // 👈 务必加上这一行，路径要和你的 mapper 包一致
public class ComputingResourcesApplication {
    public static void main(String[] args) {
        SpringApplication.run(ComputingResourcesApplication.class, args);
    }
}
