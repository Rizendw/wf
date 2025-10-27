package com.mountblue.wellfoundclone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class WellFoundCloneApplication {

    public static void main(String[] args) {
        SpringApplication.run(WellFoundCloneApplication.class, args);
    }

}
