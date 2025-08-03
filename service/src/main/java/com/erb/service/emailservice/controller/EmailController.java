package com.erb.service.emailservice.controller;

import com.erb.service.emailservice.dto.EmailRequest;
import com.erb.service.emailservice.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@RequiredArgsConstructor
public class EmailController {

    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest req) {
        emailService.sendEmail(req);
        System.out.println("Email sent!");
        return ResponseEntity.ok("Email sent!");

    }
}
