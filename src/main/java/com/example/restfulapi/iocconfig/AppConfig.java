package com.example.restfulapi.iocconfig;

import com.example.restfulapi.service.GreetingServiceNormal;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public GreetingServiceNormal greetingServiceBean(){
        return new GreetingServiceNormal();
    }
}
