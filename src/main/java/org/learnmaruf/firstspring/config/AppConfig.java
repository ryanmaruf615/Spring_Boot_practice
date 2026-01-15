package org.learnmaruf.firstspring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.learnmaruf.firstspring.Desktop;

@Configuration
public class AppConfig {

   // @Bean(name = "com2")
    @Bean
    public Desktop desktop() {
        return new Desktop();
    }

}