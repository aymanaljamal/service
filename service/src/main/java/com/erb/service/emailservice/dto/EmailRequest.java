package com.erb.service.emailservice.dto;


import lombok.Data;

@Data
public class EmailRequest {
    private String to;
    private String subject;
    private String body;
}