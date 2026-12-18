package com.example.library.controller;

import com.example.library.model.Staff;
import com.example.library.repository.AuthenticationRepository;
import com.example.library.repository.ReaderRepository;
import com.example.library.repository.StaffRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {
    private final StaffRepository staffRepository;
    private final AuthenticationRepository authenticationRepository;
    private final ReaderRepository readerRepository;

    public StaffController(StaffRepository staffRepository, AuthenticationRepository authenticationRepository, ReaderRepository readerRepository) {
        this.staffRepository = staffRepository;
        this.authenticationRepository = authenticationRepository;
        this.readerRepository = readerRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Staff create(@Valid @RequestBody Staff staff) {
        if (staff.getAuthentication() != null) {
            String loginId = staff.getAuthentication().getLoginId();
            staff.setAuthentication(authenticationRepository.findById(loginId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Login account not found")));
        }
        return staffRepository.save(staff);
    }

    @GetMapping
    public List<Staff> all() { return staffRepository.findAll(); }

    @PutMapping("/{staffId}/readers/{readerId}")
    public Staff assignReader(@PathVariable Long staffId, @PathVariable Long readerId) {
        Staff staff = staffRepository.findById(staffId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Staff member not found"));
        var reader = readerRepository.findById(readerId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Reader not found"));
        staff.getReaders().add(reader);
        return staffRepository.save(staff);
    }
}