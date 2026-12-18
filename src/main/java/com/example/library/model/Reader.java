package com.example.library.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "readers")
public class Reader {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank @Column(nullable = false)
    private String firstName;

    @NotBlank @Column(nullable = false)
    private String lastName;

    @Email @NotBlank @Column(nullable = false, unique = true)
    private String email;
    private String address;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "reader_phone_numbers", joinColumns = @JoinColumn(name = "reader_id"))
    @Column(name = "phone_number", nullable = false)
    private List<String> phoneNumbers = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "readers")
    private Set<Staff> assignedStaff = new HashSet<>();

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<String> getPhoneNumbers() { return phoneNumbers; }
    public void setPhoneNumbers(List<String> phoneNumbers) { this.phoneNumbers = phoneNumbers; }
    public Set<Staff> getAssignedStaff() { return assignedStaff; }
    public void setAssignedStaff(Set<Staff> assignedStaff) { this.assignedStaff = assignedStaff; }
}