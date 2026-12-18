package com.example.library.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "library_reports")
public class LibraryReport {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long regNo;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "reader_id", nullable = false)
    private Reader reader;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "book_isbn", nullable = false)
    private Book book;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "staff_id", nullable = false)
    private Staff maintainedBy;
    @NotNull @Column(nullable = false)
    private LocalDate issueDate;
    private LocalDate returnDate;

    public Long getRegNo() { return regNo; }
    public void setRegNo(Long regNo) { this.regNo = regNo; }
    public Reader getReader() { return reader; }
    public void setReader(Reader reader) { this.reader = reader; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public Staff getMaintainedBy() { return maintainedBy; }
    public void setMaintainedBy(Staff maintainedBy) { this.maintainedBy = maintainedBy; }
    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
}
