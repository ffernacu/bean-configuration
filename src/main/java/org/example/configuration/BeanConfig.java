package org.example.configuration;

import org.example.model.Empleado;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public Empleado createInstance(){
        return new Empleado();
    }
}
