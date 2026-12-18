package com.example.library.repository;
import com.example.library.model.Authentication;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AuthenticationRepository extends JpaRepository<Authentication, String> {}
