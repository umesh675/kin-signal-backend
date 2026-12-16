package com.kinsingle;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;

@SpringBootConfiguration
@EnableAutoConfiguration
@ComponentScan(basePackages = "com.kinsingle")
public class KinSingleApplication {
    public static void main(String[] args) {
        SpringApplication.run(KinSingleApplication.class);
    }
}
