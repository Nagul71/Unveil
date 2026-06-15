package com.example.unveil.DTO.ContactMessageDTO;

import lombok.Data;
import java.sql.Timestamp;

@Data
public class ContactMessageResponseDTO {
    private Long id;
    private String senderName;
    private String senderEmail;
    private String message;
    private Timestamp createdAt;
}
