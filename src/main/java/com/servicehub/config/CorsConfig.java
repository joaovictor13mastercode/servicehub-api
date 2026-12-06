package com.servicehub.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        config.setAllowCredentials(false);
        config.addAllowedOriginPattern("*"); // Libera qualquer origem (localhost, 127.0.0.1, file://, etc.)
        config.addAllowedHeader("*");       // Libera todos os headers
        config.addAllowedMethod("*");       // Libera GET, POST, PUT, DELETE, PATCH, OPTIONS
        
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}