package com.example.library.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "staff_authentication")
public class Authentication {
    @Id @NotBlank
    @Column(length = 80, nullable = false, unique = true)
    private String loginId;
    @NotBlank @Column(nullable = false)
    private String password;
    @Column(nullable = false)
    private String role = "STAFF";
    @JsonIgnore
    @OneToMany(mappedBy = "authentication")
    private List<Staff> staffMembers = new ArrayList<>();

    public String getLoginId() { return loginId; }
    public void setLoginId(String loginId) { this.loginId = loginId; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public List<Staff> getStaffMembers() { return staffMembers; }
    public void setStaffMembers(List<Staff> staffMembers) { this.staffMembers = staffMembers; }
}