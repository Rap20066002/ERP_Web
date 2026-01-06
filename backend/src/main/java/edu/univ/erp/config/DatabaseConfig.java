package edu.univ.erp.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Value("${spring.datasource.url}")
    private String mainDbUrl;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    private String getAuthDbUrl() {
        return mainDbUrl.replace("erp_main", "erp_auth");
    }

    @Bean
    @Primary
    public DataSource mainDataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(mainDbUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(10);
        config.setMinimumIdle(5);
        config.setConnectionTimeout(30000);
        config.setPoolName("MainDB-Pool");
        
        return new HikariDataSource(config);
    }

    @Bean(name = "authDataSource")
    public DataSource authDataSource() {
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(getAuthDbUrl());
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(2);
        config.setConnectionTimeout(30000);
        config.setPoolName("AuthDB-Pool");
        
        return new HikariDataSource(config);
    }
}