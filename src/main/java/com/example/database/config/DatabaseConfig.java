package com.example.database.config;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;
import java.sql.JDBCType;

@Configuration
public class DatabaseConfig {

    @Bean
    public JdbcTemplate jdbcTemplate (final DataSource source){
        return new JdbcTemplate(source);
    }
}
