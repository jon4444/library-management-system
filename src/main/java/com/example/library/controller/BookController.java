package com.example.library.controller;
import com.example.library.model.Book;
import com.example.library.service.LibraryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/books")

public class BookController {
    private final LibraryService service;

    public BookController(LibraryService service) { this.service = service; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody Book book) { return service.createBook(book); }

    @GetMapping
    public List<Book> all() { return service.books(); }

    @GetMapping("/{isbn}")
    public Book one(@PathVariable String isbn) { return service.book(isbn); }

    @DeleteMapping("/{isbn}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String isbn) { service.deleteBook(isbn); }
}
