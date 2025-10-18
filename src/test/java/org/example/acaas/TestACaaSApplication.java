package org.example.acaas;

import org.springframework.boot.SpringApplication;

public class TestACaaSApplication {

    public static void main(String[] args) {
        SpringApplication.from(ACaaSApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
