package com.plsplay.plsplayauth.controller;

import com.plsplay.plsplayauth.dto.MeResponse;
import com.plsplay.plsplayauth.service.MeService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final MeService meService;

    public DemoController(MeService meService) {
        this.meService = meService;
    }

    @GetMapping("/me")
    public ResponseEntity<MeResponse> me(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(401).build();
        }
        Object details = authentication.getDetails();
        if (!(details instanceof Long)) {
            return ResponseEntity.status(401).build();
        }
        Long userId = (Long) details;
        return ResponseEntity.ok(meService.getMe(userId));
    }
}



