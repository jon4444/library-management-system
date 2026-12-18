package com.example.library.controller;
import com.example.library.model.Publisher;
import com.example.library.repository.PublisherRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/publishers")

public class PublisherController {

 private final PublisherRepository repository;

 public PublisherController(PublisherRepository repository) { this.repository = repository; }

 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Publisher create(@Valid @RequestBody Publisher p) { return repository.save(p); }

 @GetMapping public List<Publisher> all() { return repository.findAll(); }
}
