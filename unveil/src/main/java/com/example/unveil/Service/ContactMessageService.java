package com.example.unveil.Service;

import com.example.unveil.DTO.ContactMessageDTO.ContactMessageRequestDTO;
import com.example.unveil.DTO.ContactMessageDTO.ContactMessageResponseDTO;
import com.example.unveil.Entity.ContactMessage;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.ContactMessageMapper;
import com.example.unveil.Repository.ContactMessageRepository;
import com.example.unveil.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;
    private final UserRepository userRepository;
    private final ContactMessageMapper contactMessageMapper;

    public ContactMessageResponseDTO addMessage(Long userId, ContactMessageRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        ContactMessage message = contactMessageMapper.toEntity(dto);
        message.setUser(user);
        message.setCreatedAt(new Timestamp(System.currentTimeMillis()));

        ContactMessage saved = contactMessageRepository.save(message);
        return contactMessageMapper.toResponseDto(saved);
    }

    public List<ContactMessageResponseDTO> getMessagesForUser(Long userId) {
        return contactMessageRepository.findByUserId(userId)
                .stream()
                .map(contactMessageMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public Optional<ContactMessageResponseDTO> updateMessage(Long id, ContactMessageRequestDTO dto) {
        return contactMessageRepository.findById(id).map(existing -> {
            contactMessageMapper.updateContactMessageFromDto(dto, existing);
            ContactMessage updated = contactMessageRepository.save(existing);
            return contactMessageMapper.toResponseDto(updated);
        });
    }

    public void deleteMessage(Long id) {
        contactMessageRepository.deleteById(id);
    }
}
