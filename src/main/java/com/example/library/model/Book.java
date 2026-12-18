package com.example.library.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "books")
public class Book {
    @Id @NotBlank
    @Column(length = 20, nullable = false, unique = true)
    private String isbn;
    @NotBlank @Column(nullable = false)
    private String authno;
    @NotBlank @Column(nullable = false)
    private String title;
    private String edition;
    private String category;
    @NotNull @DecimalMin("0.0") @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "publisher_id")
    private Publisher publisher;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "managed_by_staff_id")
    private Staff managedBy;

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getAuthno() { return authno; }
    public void setAuthno(String authno) { this.authno = authno; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getEdition() { return edition; }
    public void setEdition(String edition) { this.edition = edition; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Publisher getPublisher() { return publisher; }
    public void setPublisher(Publisher publisher) { this.publisher = publisher; }
    public Staff getManagedBy() { return managedBy; }
    public void setManagedBy(Staff managedBy) { this.managedBy = managedBy; }
}
