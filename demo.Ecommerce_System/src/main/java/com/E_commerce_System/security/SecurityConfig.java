package com.E_commerce_System.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, JwtFilter jwtFilter) throws Exception {

System.out.println("✅ Custom SecurityConfig Loaded");


        http
                .csrf(csrf -> csrf.disable())

                // ✅ disable default login
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())

                // ✅ important for JWT
                .sessionManagement(sess ->
                        sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // ✅ add filter
                .addFilterBefore(jwtFilter,
                        org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class)

                // ✅ allow user APIs
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/user/**").permitAll()
//                        .anyRequest().authenticated()
//                );
                //after adding role
                .authorizeHttpRequests(auth -> auth

                	    .requestMatchers("/user/**").permitAll()

                	    .requestMatchers("/product/add").hasRole("ADMIN")   // ✅ only admin
                	    .requestMatchers("/product/delete/**").hasRole("ADMIN")

                	    .requestMatchers("/cart/**").hasAnyRole("USER", "ADMIN")

                	    .anyRequest().authenticated()
                	);
//        

        return http.build();
    }
    
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}