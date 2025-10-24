package com.example.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.FilterRegistrationBean;

@Configuration
public class WebConfig {

    @Autowired
    private JwtUtil jwtUtil;

    @Bean
    public FilterRegistrationBean<JwtValidationFilter> jwtFilter() {
        FilterRegistrationBean<JwtValidationFilter> fr = new FilterRegistrationBean<>();
        fr.setFilter(new JwtValidationFilter(jwtUtil));
        fr.addUrlPatterns("/api/*");
        return fr;
    }
}
