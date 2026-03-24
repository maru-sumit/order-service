package com.kmit.ecom.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DatabaseConfig {


    @Bean
    @ConfigurationProperties(prefix = "app.datasource")
    public com.zaxxer.hikari.HikariDataSource dataSource() {
        return new com.zaxxer.hikari.HikariDataSource();
    }
}
