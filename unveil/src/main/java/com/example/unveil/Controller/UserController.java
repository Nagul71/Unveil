package com.example.unveil.Controller;


import com.example.unveil.DTO.UserDTO.UserRequestDTO;
import com.example.unveil.DTO.UserDTO.UserResponseDTO;
import com.example.unveil.DTO.UserDTO.UserUpdateDTO;
import com.example.unveil.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {


    private final UserService userService;
    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDTO> adduser(@RequestBody UserRequestDTO user)
    {
        UserResponseDTO saved = userService.addUser(user);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO> isUserExists(@RequestBody UserRequestDTO user)
    {
        UserResponseDTO response = userService.isUserExists(user);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update-details")
    public ResponseEntity<UserResponseDTO> updateUserDetails(@RequestBody UserUpdateDTO user) {
        UserResponseDTO updated = userService.updateUserDetails(user);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId)
    {
        UserResponseDTO response = userService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

}
