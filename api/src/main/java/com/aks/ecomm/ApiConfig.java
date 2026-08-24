package com.aks.ecomm;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.resilience.annotation.EnableResilientMethods;
import org.springframework.web.filter.UrlHandlerFilter;

@Configuration
@EnableConfigurationProperties(ApiConfig.AdminProperties.class)
@EnableResilientMethods
public class ApiConfig {

    @Bean
    public UrlHandlerFilter trailingSlashFilter() {
        return UrlHandlerFilter.trailingSlashHandler("/**").wrapRequest().build();
    }

    @ConfigurationProperties(prefix = "app.admin")
    public record AdminProperties(Boolean isSuperEnabled, long tokenValidityInSeconds) {
    }
}
