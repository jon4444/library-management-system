package com.example.library.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "staff")
public class Staff {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffId;
    @NotBlank @Column(nullable = false)
    private String name;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "login_id")
    private Authentication authentication;
    @ManyToMany
    @JoinTable(name = "staff_readers",
        joinColumns = @JoinColumn(name = "staff_id"),
        inverseJoinColumns = @JoinColumn(name = "reader_id"))
    private Set<Reader> readers = new HashSet<>();

    public Long getStaffId() { return staffId; }
    public void setStaffId(Long staffId) { this.staffId = staffId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Authentication getAuthentication() { return authentication; }
    public void setAuthentication(Authentication authentication) { this.authentication = authentication; }
    public Set<Reader> getReaders() { return readers; }
    public void setReaders(Set<Reader> readers) { this.readers = readers; }
}
