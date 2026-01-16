package org.learnmaruf.firstspring.config;

import org.learnmaruf.firstspring.Alien;
import org.learnmaruf.firstspring.Computer;
import org.learnmaruf.firstspring.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.learnmaruf.firstspring.Desktop;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

   // @Bean(name = "com2")
    @Bean
    //@Scope("prototype")
    @Primary
    public Desktop desktop() {
        return new Desktop();
    }

    @Bean
    public Laptop lap (){
        return new Laptop();
    }

    @Bean
    public Alien alien(Computer com) { // @Qualifier("desktop")
        Alien obj = new Alien();
        obj.setAge(29);
        obj.setCom(com);
        return obj;
    }

}