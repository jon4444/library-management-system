package com.example.library.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "publishers")
public class Publisher {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long publisherId;
    @NotBlank @Column(nullable = false)
    private String name;
    @NotNull @PositiveOrZero @Column(nullable = false)
    private Integer yearOfPublication;
    @JsonIgnore
    @OneToMany(mappedBy = "publisher")
    private List<Book> books = new ArrayList<>();

    public Long getPublisherId() { return publisherId; }
    public void setPublisherId(Long publisherId) { this.publisherId = publisherId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getYearOfPublication() { return yearOfPublication; }
    public void setYearOfPublication(Integer yearOfPublication) { this.yearOfPublication = yearOfPublication; }
    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> books) { this.books = books; }
}
