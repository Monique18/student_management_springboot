package com.students.student_management_backend.auth;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.filter.OncePerRequestFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    public SecurityConfig(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        JwtFilter jwtFilter = new JwtFilter(jwtService, userRepository);

        return http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {})
                .formLogin(form -> form.disable())
                .httpBasic(basic -> basic.disable())
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                        // Public endpoints
                        .requestMatchers(
                                "/auth/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/swagger-ui/index.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        // Protected endpoints
                        .requestMatchers(HttpMethod.GET, "/student/**").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/student/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/student/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/student/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/course/**").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/course/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/course/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/course/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/profile/**").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/profile/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/profile/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/profile/**").hasRole("ADMIN")

                        .requestMatchers(HttpMethod.GET, "/assignment/**").hasAnyRole("ADMIN", "STUDENT")
                        .requestMatchers(HttpMethod.POST, "/assignment/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PATCH, "/assignment/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/assignment/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    static class JwtFilter extends OncePerRequestFilter {

        private final JwtService jwtService;
        private final UserRepository userRepository;

        JwtFilter(JwtService jwtService, UserRepository userRepository) {
            this.jwtService = jwtService;
            this.userRepository = userRepository;
        }

        @Override
        protected void doFilterInternal(
                HttpServletRequest request,
                HttpServletResponse response,
                FilterChain filterChain
        ) throws ServletException, IOException {

            String header = request.getHeader("Authorization");

            if (header != null && header.startsWith("Bearer ")) {
                try {
                    String token = header.substring(7).trim();

                    String email = jwtService.extractEmail(token);

                    userRepository.findByEmail(email).ifPresent(user -> {
                        System.out.println("Logged in user: " + user.getEmail());
                        System.out.println("Role from DB: " + user.getRole());

                        var authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().name());

                        System.out.println("Spring authority: " + authority.getAuthority());

                        var authentication = new UsernamePasswordAuthenticationToken(
                                user.getEmail(),
                                null,
                                List.of(authority)
                        );

                        SecurityContextHolder.getContext().setAuthentication(authentication);
                    });

                } catch (Exception ex) {
                    System.out.println("JWT ERROR: " + ex.getMessage());
                    SecurityContextHolder.clearContext();
                }
            }

            filterChain.doFilter(request, response);
        }
    }
}