package atu.ie.lab7_week10;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Lab7Week10Application {

    public static void main(String[] args) {
        SpringApplication.run(Lab7Week10Application.class, args);
    }

}
