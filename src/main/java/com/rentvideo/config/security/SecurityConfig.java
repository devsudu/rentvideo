// package com.rentvideo.config.security;

// import org.springframework.http.HttpMethod;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.ProviderManager;

// import org.springframework.security.authentication.AuthenticationProvider;
// import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
// import org.springframework.security.config.Customizer;
// import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
// import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.web.SecurityFilterChain;

// import org.springframework.security.core.userdetails.UserDetailsService;

// @Configuration
// @EnableWebSecurity
// @EnableMethodSecurity(prePostEnabled = true)
// public class SecurityConfig{
//     private UserDetailsService userDetailsService;
//     private PasswordEncoder passwordEncoder;

//     public SecurityConfig(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder){
//         this.userDetailsService = userDetailsService;
//         this.passwordEncoder = passwordEncoder;
//     }

//     @Bean
//     SecurityFilterChain SecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
//         httpSecurity.csrf(csrf -> csrf.disable());
        
//         httpSecurity.authenticationProvider(authenticationProvider());

//                 httpSecurity.authorizeHttpRequests(auth -> auth
//                 .requestMatchers("/api/v1/user/sign-up", "/api/v1/user/login").permitAll()
//                 // .requestMatchers(HttpMethod.GET, "/api/v1/video/**").permitAll()
//                 .requestMatchers(HttpMethod.POST, "/api/v1/video/**").hasRole("ADMIN")
//                 .requestMatchers(HttpMethod.PATCH, "/api/v1/video/**").hasRole("ADMIN")
//                 .requestMatchers(HttpMethod.DELETE, "/api/v1/video/**").hasRole("ADMIN")
//                 .anyRequest().authenticated());

//         httpSecurity.httpBasic(Customizer.withDefaults());

//         return httpSecurity.build();
//     }

//     @Bean
//     AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
//         return configuration.getAuthenticationManager();
//     }

//     @Bean
//     AuthenticationProvider authenticationProvider(){
//         DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
//         authenticationProvider.setUserDetailsService(userDetailsService);
//         authenticationProvider.setPasswordEncoder(passwordEncoder);
//         return authenticationProvider;
//     }
// }

package com.rentvideo.config.security;

import org.springframework.http.HttpMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.rentvideo.filters.JwtAuthenticationFilter;

import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig{
    private UserDetailsService userDetailsService;
    private PasswordEncoder passwordEncoder;
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder, JwtAuthenticationFilter jwtAuthenticationFilter){
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    SecurityFilterChain SecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        
        httpSecurity.authenticationProvider(authenticationProvider());

                httpSecurity.authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v1/user/sign-up", "/api/v1/user/login", "/error").permitAll()
                // .requestMatchers(HttpMethod.POST, "/api/v1/video/**").hasRole("ADMIN")
                // .requestMatchers(HttpMethod.PATCH, "/api/v1/video/**").hasRole("ADMIN")
                // .requestMatchers(HttpMethod.DELETE, "/api/v1/video/**").hasRole("ADMIN")
                .anyRequest().authenticated())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return httpSecurity.build();
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder);
        return authenticationProvider;
    }
}