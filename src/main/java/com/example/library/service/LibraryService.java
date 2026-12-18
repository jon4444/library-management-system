package com.example.library.service;

import com.example.library.model.*;
import com.example.library.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class LibraryService {
    private final BookRepository books;
    private final ReaderRepository readers;
    private final PublisherRepository publishers;
    private final StaffRepository staff;
    private final ReservationRepository reservations;
    private final LibraryReportRepository reports;

    public LibraryService(BookRepository books, ReaderRepository readers, PublisherRepository publishers,
                          StaffRepository staff, ReservationRepository reservations, LibraryReportRepository reports) {
        this.books = books; this.readers = readers; this.publishers = publishers;
        this.staff = staff; this.reservations = reservations; this.reports = reports;
    }

    public Book createBook(Book book) {
        if (book.getPublisher() != null) book.setPublisher(publishers.findById(book.getPublisher().getPublisherId())
            .orElseThrow(() -> notFound("Publisher not found")));
        if (book.getManagedBy() != null) book.setManagedBy(staff.findById(book.getManagedBy().getStaffId())
            .orElseThrow(() -> notFound("Staff member not found")));
        return books.save(book);
    }

    public List<Book> books() { return books.findAll(); }

    public Book book(String isbn) { return books.findById(isbn).orElseThrow(() -> notFound("Book not found")); }

    public void deleteBook(String isbn) { books.delete(book(isbn)); }

    public Publisher createPublisher(Publisher publisher) { return publishers.save(publisher); }

    public List<Publisher> publishers() { return publishers.findAll(); }

    public Reader createReader(Reader reader) { return readers.save(reader); }

    public List<Reader> readers() { return readers.findAll(); }

    public Staff createStaff(Staff member) {
        if (member.getAuthentication() != null) member.setAuthentication(
            null); // Assign a login separately through the authentication setup.
        return staff.save(member);
    }
    public List<Staff> staff() { return staff.findAll(); }

    public Reservation reserve(Long readerId, String isbn, LocalDate reserveDate, LocalDate dueDate) {
        if (dueDate.isBefore(reserveDate)) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Due date must not be before reserve date");
        if (reservations.existsByBookIsbnAndReturnDateIsNull(isbn))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This book is already reserved");
        Reader reader = readers.findById(readerId).orElseThrow(() -> notFound("Reader not found"));
        Book book = book(isbn);
        Reservation reservation = new Reservation();
        reservation.setReader(reader); reservation.setBook(book);
        reservation.setReserveDate(reserveDate); reservation.setDueDate(dueDate);
        return reservations.save(reservation);
    }

    public Reservation returnBook(Long reservationId, LocalDate returnDate) {
        Reservation reservation = reservations.findById(reservationId).orElseThrow(() -> notFound("Reservation not found"));
        if (reservation.getReturnDate() != null) throw new ResponseStatusException(HttpStatus.CONFLICT, "Book has already been returned");
        if (returnDate.isBefore(reservation.getReserveDate())) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Return date cannot be before reserve date");
        reservation.setReturnDate(returnDate);
        return reservations.save(reservation);
    }

    public List<Reservation> reservations() { return reservations.findAll(); }

    public LibraryReport createReport(LibraryReport report) {
        if (report.getReader() == null || report.getBook() == null || report.getMaintainedBy() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Reader, book and staff are required");
        report.setReader(readers.findById(report.getReader().getUserId()).orElseThrow(() -> notFound("Reader not found")));
        report.setBook(book(report.getBook().getIsbn()));
        report.setMaintainedBy(staff.findById(report.getMaintainedBy().getStaffId()).orElseThrow(() -> notFound("Staff member not found")));
        return reports.save(report);
    }

    public List<LibraryReport> reports() { return reports.findAll(); }

    private ResponseStatusException notFound(String message) { return new ResponseStatusException(HttpStatus.NOT_FOUND, message); }
}
