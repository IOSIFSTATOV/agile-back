package com.statov.agile.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // разрешаем все эндпоинты
                        .allowedOrigins("http://localhost:3000") // фронт на react, например
                        .allowedMethods("*") // разрешенные методы
                        .allowedHeaders("*") // разрешаем все заголовки
                        .allowCredentials(true); // если используем куки/авторизацию
            }
        };
    }
}

