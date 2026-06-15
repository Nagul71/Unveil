package com.example.unveil.DTO.ContactMessageDTO;

import lombok.Data;

@Data
public class ContactMessageRequestDTO {
    private String senderName;
    private String senderEmail;
    private String message;
}
