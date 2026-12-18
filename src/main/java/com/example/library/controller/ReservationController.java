package com.example.library.controller;
import com.example.library.model.Reservation;
import com.example.library.service.LibraryService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;
@RestController @RequestMapping("/api/reservations")

public class ReservationController {

 private final LibraryService service;
 public ReservationController(LibraryService service) { this.service = service; }

 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public Reservation reserve(@RequestParam Long readerId, @RequestParam String isbn,
   @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate reserveDate,
   @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate dueDate) {
   return service.reserve(readerId, isbn, reserveDate, dueDate);
 }

 @GetMapping public List<Reservation> all() { return service.reservations(); }

 @PutMapping("/{id}/return")
 public Reservation returnBook(@PathVariable Long id,
   @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate returnDate) {
   return service.returnBook(id, returnDate);
 }
}
