package com.hms.doctorservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI doctorServiceAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Doctor Service API")
                        .description("Hospital Management System")
                        .version("1.0"));
    }
}