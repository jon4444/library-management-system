package com.example.library.controller;
import com.example.library.model.Authentication;
import com.example.library.repository.AuthenticationRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")

public class AuthenticationController {
    private final AuthenticationRepository repository;
    private final PasswordEncoder encoder;

    public AuthenticationController(AuthenticationRepository repository, PasswordEncoder encoder) {
        this.repository = repository; this.encoder = encoder;
    }

    @PostMapping("/staff-account") @ResponseStatus(HttpStatus.CREATED)
    public Map<String,String> create(@Valid @RequestBody Authentication account) {
        if (repository.existsById(account.getLoginId())) throw new org.springframework.web.server.ResponseStatusException(HttpStatus.CONFLICT, "Login ID already exists");
        account.setPassword(encoder.encode(account.getPassword()));
        if (account.getRole() == null || account.getRole().isBlank()) account.setRole("STAFF");
        repository.save(account);
        return Map.of("message", "Staff login account created", "loginId", account.getLoginId());
    }
}