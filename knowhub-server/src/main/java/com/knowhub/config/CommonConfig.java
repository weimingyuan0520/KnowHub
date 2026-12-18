package com.knowhub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class CommonConfig {
    /**
     *  注册系统时钟 Bean
     */
    @Bean
    public Clock systemClock(){
        return Clock.systemDefaultZone();
    }
}
