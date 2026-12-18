package com.example.library.controller;
import com.example.library.model.Reader;
import com.example.library.repository.ReaderRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/readers")

public class ReaderController {
 private final ReaderRepository repository;

 public ReaderController(ReaderRepository repository) { this.repository = repository; }

 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Reader create(@Valid @RequestBody Reader r) { return repository.save(r); }

 @GetMapping public List<Reader> all() { return repository.findAll(); }
}
