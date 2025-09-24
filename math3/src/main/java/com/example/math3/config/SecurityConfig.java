package com.example.math3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;  // CORRETTO: Senza spazio!

@Configuration  // Classe di configurazione Spring
@EnableWebSecurity  // Abilita Security
public class SecurityConfig extends WebSecurityConfigurerAdapter {  // Estende per config personalizzata

    @Bean  // Bean per hash password
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  // Algoritmo sicuro per hash
    }

    @Bean  // Definisce utenti in memoria
    @Override
    public UserDetailsService userDetailsService() {
        PasswordEncoder encoder = passwordEncoder();

        // Utente ADMIN
        UserDetails admin = User.builder()
                .username("admin")
                .password(encoder.encode("admin"))  // Hashata automaticamente
                .roles("ADMIN")  // Ruolo come stringa (Spring la gestisce)
                .build();

        // Utente CUSTOMER
        UserDetails customer = User.builder()
                .username("customer")
                .password(encoder.encode("customer"))
                .roles("CUSTOMER")
                .build();

        return new InMemoryUserDetailsManager(admin, customer);  // CORRETTO: Senza spazio!
    }

    // Configura autenticazione
    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService());  // Usa i nostri utenti
    }

    // Configura autorizzazione (RBAC)
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .csrf().disable()  // Disabilita CSRF (non necessario per API REST stateless)
                .authorizeRequests()  // Configura regole accesso
                .antMatchers("/api/math/add/**").authenticated()  // /add: basta essere loggati (ADMIN o CUSTOMER)
                .antMatchers("/api/math/**").hasRole("ADMIN")  // Altre rotte: solo ADMIN
                .anyRequest().authenticated()  // Tutto il resto: richiede login
                .and()
                .httpBasic();  // Usa Basic Authentication (header Authorization: Basic base64(username:pass))
    }
}