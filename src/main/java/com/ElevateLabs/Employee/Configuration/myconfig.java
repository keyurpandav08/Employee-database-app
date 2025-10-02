package com.ElevateLabs.Employee.Configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class myconfig  {
    @Bean
    public ModelMapper mymodel(){
        return new ModelMapper();
    }
}
