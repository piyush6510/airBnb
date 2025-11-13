//package com.codingshuttele.project.airBnbApp.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//
//@Configuration
//public class WebSecurityConfig {
//     @Bean
//	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception
//	{
//    	 httpSecurity
//         .csrf(csrf -> csrf.disable()) // disable CSRF for APIs
//         .authorizeHttpRequests(auth -> auth
//             .requestMatchers("/api/**").permitAll()     // public endpoints
//             .requestMatchers("/admin/**").authenticated() // need login/auth
//             .anyRequest().authenticated()               // any other request must be authenticated
//         )
//         .formLogin(Customizer.withDefaults()); // optional: adds default login form
//
//     return httpSecurity.build();
// }
//}
