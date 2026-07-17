package com.bank.los.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI losOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Loan Origination System API")
                        .version("1.0")
                        .description("Customer Service APIs")
                        .contact(new Contact()
                                .name("Bank IT Team")
                                .email("support@bank.com")));
    }
}