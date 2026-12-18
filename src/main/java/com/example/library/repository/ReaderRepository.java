package com.example.library.repository;

import com.example.library.model.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ReaderRepository extends JpaRepository<Reader, Long> {

    @Query("""
        SELECT DISTINCT r
        FROM Reader r
        LEFT JOIN FETCH r.phoneNumbers
        """)
    List<Reader> findAllWithPhoneNumbers();

    @Query("""
        SELECT DISTINCT r
        FROM Reader r
        LEFT JOIN FETCH r.phoneNumbers
        WHERE r.userId = :userId
        """)
    Optional<Reader> findByIdWithPhoneNumbers(
            @Param("userId") Long userId
    );
}