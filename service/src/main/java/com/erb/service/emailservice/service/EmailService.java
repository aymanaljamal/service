package com.erb.service.emailservice.service;

import com.erb.service.emailservice.dto.EmailRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendEmail(EmailRequest req) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(req.getTo());
        message.setSubject(req.getSubject());
        message.setText(req.getBody());
        mailSender.send(message);
    }
}
