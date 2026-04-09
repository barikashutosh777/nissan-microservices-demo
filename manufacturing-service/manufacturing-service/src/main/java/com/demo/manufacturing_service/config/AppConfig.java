package com.demo.manufacturing_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {
 // this is testing for pr
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
