package com.workstudy.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Work-Study Management System API")
                .version("1.0")
                .description("REST API for managing student work-study applications, schedules, and jobs. Includes JWT authentication and MFA via OTP.")
                .contact(new Contact()
                    .name("FSAD-PS42")
                    .email("anyasama321@gmail.com")));
    }
}
