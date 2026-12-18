package com.example.library.controller;
import com.example.library.model.LibraryReport;
import com.example.library.service.LibraryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/reports")

public class ReportController {

 private final LibraryService service;

 public ReportController(LibraryService service) { this.service = service; }

 @PostMapping @ResponseStatus(HttpStatus.CREATED) public LibraryReport create(@Valid @RequestBody LibraryReport report) { return service.createReport(report); }

 @GetMapping public List<LibraryReport> all() { return service.reports(); }
}
