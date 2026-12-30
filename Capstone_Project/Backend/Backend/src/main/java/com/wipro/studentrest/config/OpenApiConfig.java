package com.wipro.studentrest.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Management REST API")
                        .version("1.0.0")
                        .description("Day 6 - OpenAPI / Swagger documentation for Student Management System. Supports CRUD, pagination, sorting, JPQL, exception handling, and validation.")
                        .contact(new Contact()
                                .name("Wipro TalentNext")
                                .email("talentnext@wipro.com")));
    }
}