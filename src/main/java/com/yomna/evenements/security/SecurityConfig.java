package com.yomna.evenements.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ← Bean InMemoryUserDetailsManager commenté
    // MyUserDetailsService détecté automatiquement via @Service

    @Bean
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(requests -> requests
                        .requestMatchers("/login", "/webjars/**").permitAll()
                        .requestMatchers("/showCreate", "/saveEvenement")
                        .hasAnyAuthority("ADMIN", "AGENT")
                        .requestMatchers("/modifierEvenement", "/supprimerEvenement")
                        .hasAuthority("ADMIN")
                        .requestMatchers("/ListeEvenements")
                        .hasAnyAuthority("ADMIN", "AGENT", "USER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/")
                )
                .httpBasic(Customizer.withDefaults())
                .exceptionHandling(exception ->
                        exception.accessDeniedPage("/accessDenied")
                );

        // ← csrf séparé sur http directement
        http.csrf(csrf -> csrf.disable());

        return http.build();
    }
}