package com.husain707.reactive.growth.ecom.catalog.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
        "com.husain707.reactive.growth.ecom.catalog.user",
        "com.husain707.reactive.growth.ecom.catalog.common"
})
public class UserApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
    }
}
