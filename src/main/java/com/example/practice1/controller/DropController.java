package com.example.practice1.controller;

import com.example.practice1.dto.ClaimPassRequest;
import com.example.practice1.dto.ClaimPassResponse;
import com.example.practice1.dto.CreateDropRequest;
import com.example.practice1.dto.CreateDropResponse;
import com.example.practice1.service.DropService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/drops")
@RequiredArgsConstructor
public class DropController {
    private final DropService dropService;

    @PostMapping
    public ResponseEntity<CreateDropResponse> createDrop(@RequestBody CreateDropRequest request) {
        CreateDropResponse response = dropService.createDrop(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/claim")
    public ResponseEntity<ClaimPassResponse> claimPass(@RequestBody ClaimPassRequest request) {
        ClaimPassResponse response = dropService.claimPass(request);
        return ResponseEntity.ok(response);
    }
}
