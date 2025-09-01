package com.husain707.reactive.growth.ecom.catalog.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

@SpringBootApplication(scanBasePackages = {
        "com.husain707.reactive.growth.ecom.catalog.admin",
        "com.husain707.reactive.growth.ecom.catalog.common"
})
@EnableR2dbcRepositories(basePackages = "com.husain707.reactive.growth.ecom.catalog.admin.repository")
@EnableCaching
public class AdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(AdminApplication.class, args);
    }
}