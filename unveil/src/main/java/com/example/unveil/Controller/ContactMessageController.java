package com.example.unveil.Controller;

import com.example.unveil.DTO.ContactMessageDTO.ContactMessageRequestDTO;
import com.example.unveil.DTO.ContactMessageDTO.ContactMessageResponseDTO;
import com.example.unveil.Service.ContactMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact-messages")
@RequiredArgsConstructor
public class ContactMessageController {

    private final ContactMessageService contactMessageService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<ContactMessageResponseDTO> sendMessage(
            @PathVariable Long userId,
            @RequestBody ContactMessageRequestDTO dto) {
        return ResponseEntity.ok(contactMessageService.addMessage(userId, dto));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ContactMessageResponseDTO>> getMessagesForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(contactMessageService.getMessagesForUser(userId));
    }

    @PutMapping("/{messageId}")
    public ResponseEntity<ContactMessageResponseDTO> updateMessage(
            @PathVariable Long messageId,
            @RequestBody ContactMessageRequestDTO dto) {
        return contactMessageService.updateMessage(messageId, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{messageId}")
    public ResponseEntity<String> deleteMessage(@PathVariable Long messageId) {
        contactMessageService.deleteMessage(messageId);
        return ResponseEntity.ok("Message deleted successfully.");
    }
}
