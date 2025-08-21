package com.example.UniversityManagement.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Public endpoints
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                        .requestMatchers("/course/viewCourses").permitAll()

                        // Admin-only endpoints
                        .requestMatchers("/admin/**").hasAuthority("admin")
                        .requestMatchers("/course/deleteCourse").hasAuthority("admin")
                        .requestMatchers("/course/addCourse").hasAuthority("admin")
                        .requestMatchers("/course/updateCourse").hasAuthority("admin")
                        .requestMatchers("/Enrollment/ViewEnrollStudent").hasAuthority("admin")
                        .requestMatchers("/dataentry/getAll").hasAuthority("admin")
                        .requestMatchers("/dataentry/getStudent/{role}").hasAuthority("admin")
                        .requestMatchers("/admin/EnrollFaculty").hasAuthority("admin")

                        // Authenticated (any role)
                        .requestMatchers("/admin/ViewFacultyEnrollCourse").authenticated()

                        // Everything else is public
                        .anyRequest().permitAll()
                )
                .httpBasic(Customizer.withDefaults());

        http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
