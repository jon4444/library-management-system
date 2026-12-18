package com.example.library.service;

import com.example.library.model.Reader;
import com.example.library.repository.ReaderRepository;

import java.util.List;

public class ReaderService {

    public List<Reader> getAllReaders() {
        ReaderRepository readerRepository = null;
        return readerRepository.findAllWithPhoneNumbers();
    }

    public Reader getReaderById(Long userId) {
        ReaderRepository readerRepository = null;
        return readerRepository.findByIdWithPhoneNumbers(userId)
                .orElseThrow(() ->
                        new RuntimeException("Reader not found: " + userId));
    }
}
