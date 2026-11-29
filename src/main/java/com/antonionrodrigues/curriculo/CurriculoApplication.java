package com.antonionrodrigues.curriculo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CurriculoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CurriculoApplication.class, args);
    }
}
