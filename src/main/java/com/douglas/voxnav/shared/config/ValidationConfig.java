package com.douglas.voxnav.shared.config;

import org.hibernate.validator.HibernateValidatorConfiguration;
import org.springframework.boot.validation.autoconfigure.ValidationConfigurationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ValidationConfig {

    @Bean
    ValidationConfigurationCustomizer failFastValidationCustomizer() {
        return configuration -> ((HibernateValidatorConfiguration) configuration).failFast(true);
    }
}
