package com.example.userservicecb.configurations;

import org.hibernate.annotations.ConcreteProxy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

//@Configuration
//@EnableWebSecurity
//public class SecurityConfigurations {
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http.authorizeHttpRequests((requests) -> {
//                    try {
//                        requests.anyRequest().permitAll()
//                                .and().cors().disable()
//                                .csrf().disable();
//                    } catch (Exception e) {
//                        System.out.println("error occurred in verifying request " + e.getMessage());
//                    }
//                });
//        return http.build();
//    }
//
//}
// what ever is the incoming request, we will allow it and if it is a POST request,
// don't check on the request body