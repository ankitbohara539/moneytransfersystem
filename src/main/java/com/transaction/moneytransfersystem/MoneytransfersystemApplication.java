package com.transaction.moneytransfersystem;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class MoneytransfersystemApplication {

    static void main(String[] args) {

        SpringApplication.run(MoneytransfersystemApplication.class, args);
    }


}
