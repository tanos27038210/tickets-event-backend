package com.tickets.ticketsBackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class TicketsBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(TicketsBackendApplication.class, args);
    }

}
