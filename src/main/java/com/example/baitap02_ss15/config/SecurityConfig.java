package com.example.baitap02_ss15.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http)
            throws Exception {

        http

                // Tắt CSRF cho REST API
                .csrf(csrf -> csrf.disable())

                // Tắt Form Login
                .formLogin(form -> form.disable())

                // Dùng HTTP Basic để test Postman
                .httpBasic(Customizer.withDefaults())

                .authorizeHttpRequests(auth -> auth

                        // Public APIs
                        .requestMatchers(
                                "/api/auth/register",
                                "/api/auth/login"
                        ).permitAll()

                        // Các API khác phải login
                        .requestMatchers("/api/**")
                        .authenticated()

                        .anyRequest()
                        .permitAll()
                );

        return http.build();
    }
}