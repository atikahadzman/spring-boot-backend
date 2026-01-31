package com.demo.book_backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Notes
 * 
 * This configuration enables Cross-Origin Resource Sharing (CORS) so that a frontend
 * application (Angular running on localhost:4200) can communicate with the Spring Boot backend.
 * Without this, browser requests from Angular would be blocked by the browser.
 * 
 */
@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedMethods("GET","POST","PUT","DELETE");
            }
        };
    }
}

