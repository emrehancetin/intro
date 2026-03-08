package com.backendguru.introweb;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
    private final SampleRepository sampleRepository;

    public SampleController(SampleRepository sampleRepository) {
        this.sampleRepository = sampleRepository;
    }

    @GetMapping("/sample")
    public ResponseEntity<User> getSampleUser() {
        return ResponseEntity.ok(sampleRepository.findById(1L).get());
    }
}


