package com.leaf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.leaf")
public class ChiralCarbonCaptchaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChiralCarbonCaptchaApplication.class, args);
    }

}
