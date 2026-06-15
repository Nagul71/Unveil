package com.example.unveil.Service;

import com.example.unveil.DTO.UserDTO.UserRequestDTO;
import com.example.unveil.DTO.UserDTO.UserResponseDTO;
import com.example.unveil.DTO.UserDTO.UserUpdateDTO;
import com.example.unveil.Entity.User;
import com.example.unveil.Mapper.UserMapper;
import com.example.unveil.Repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;


    public UserService(UserMapper userMapper, UserRepository userRepository) {
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }

    public UserResponseDTO addUser(UserRequestDTO dto) {
        User user = userMapper.toEntity(dto);
        System.out.println("Mapped user: " + user);
        User saved = userRepository.save(user);
        return userMapper.toResponseDTO(saved);
    }

    public UserResponseDTO isUserExists(UserRequestDTO user) {
        User save = userMapper.toEntity(user);
        User saved = userRepository.findByEmail(user.getEmail());
        return userMapper.toResponseDTO(saved);

    }

    public UserResponseDTO updateUserDetails(UserUpdateDTO dto) {
        User existingUser = userRepository.findByEmail(dto.getEmail());
        if (existingUser == null) {
            throw new RuntimeException("User not found with email: " + dto.getEmail());
        }

        // Update only the provided fields
        userMapper.updateUserFromDto(dto, existingUser);


        User savedUser = userRepository.save(existingUser);
        return userMapper.toResponseDTO(savedUser);
    }


    public UserResponseDTO getUserById(Long userId) {

        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found with this ID"));
        return userMapper.toResponseDTO(user);
    }
}
