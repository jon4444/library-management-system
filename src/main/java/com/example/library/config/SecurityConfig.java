package com.example.library.config;

import com.example.library.repository.AuthenticationRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

    @Bean UserDetailsService userDetailsService(AuthenticationRepository repository) {
        return login -> repository.findById(login)
            .map(account -> User.withUsername(account.getLoginId())
                .password(account.getPassword()).roles(account.getRole()).build())
            .orElseThrow(() -> new UsernameNotFoundException("Account not found"));
    }

    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/**").authenticated()
                .anyRequest().permitAll())
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean ApplicationRunner createInitialAdmin(AuthenticationRepository repository, PasswordEncoder encoder,
            org.springframework.core.env.Environment env) {
        return args -> {
            String login = env.getProperty("app.bootstrap.login", "admin");
            String password = env.getProperty("app.bootstrap.password", "ChangeMe123!");
            if (!repository.existsById(login)) {
                com.example.library.model.Authentication account = new com.example.library.model.Authentication();
                account.setLoginId(login);
                account.setPassword(encoder.encode(password));
                account.setRole("ADMIN");
                repository.save(account);
            }
        };
    }

    @Bean
    ApplicationRunner verifyAdminPassword(
            AuthenticationRepository repository,
            PasswordEncoder encoder) {

        return args -> {
            var admin = repository.findById("admin");

            if (admin.isEmpty()) {
                System.out.println("ADMIN ACCOUNT NOT FOUND");
                return;
            }

            boolean matches = encoder.matches(
                    "ChangeMe123!",
                    admin.get().getPassword()
            );

            System.out.println("ADMIN PASSWORD MATCHES: " + matches);
        };
    }

//    @Bean
//    ApplicationRunner resetAdminPassword(
//            AuthenticationRepository repository,
//            PasswordEncoder encoder,
//            org.springframework.core.env.Environment env) {
//
//        return args -> {
//            String login = env.getProperty("app.bootstrap.login", "admin");
//            String password = env.getProperty(
//                    "app.bootstrap.password", "ChangeMe123!");
//
//            var account = repository.findById(login)
//                    .orElseThrow(() ->
//                            new IllegalStateException("Admin account not found"));
//
//            account.setPassword(encoder.encode(password));
//            account.setRole("ADMIN");
//
//            repository.save(account);
//
//            System.out.println("ADMIN PASSWORD RESET SUCCESSFULLY");
//            System.out.println("PASSWORD VERIFIED: "
//                    + encoder.matches(password, account.getPassword()));
//        };
//    }
}
