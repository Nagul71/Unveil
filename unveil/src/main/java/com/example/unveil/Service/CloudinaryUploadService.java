package com.example.unveil.Service;
import com.example.unveil.Entity.User;
import com.example.unveil.Repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
public class CloudinaryUploadService {

    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;


    public CloudinaryUploadService(UserRepository userRepository, CloudinaryService cloudinaryService) {
        this.userRepository = userRepository;
        this.cloudinaryService = cloudinaryService;
    }


    public String uploadImage(Long userId, String type, MultipartFile file) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));


        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File cannot be empty");
        }

        try {
            // Upload to Cloudinary
            String folderPath = "unveil/users/" + userId + "/" + type;
            String imageUrl = cloudinaryService.uploadFile(file, folderPath);

            // Update appropriate field
            if (type.equalsIgnoreCase("profile")) {
                user.setProfileImageUrl(imageUrl);
            } else if (type.equalsIgnoreCase("cover")) {
                user.setCoverImageUrl(imageUrl);
            } else {
                throw new RuntimeException("Invalid image type. Must be 'profile' or 'cover'.");
            }

            User savedUser = userRepository.save(user);
            return "Image Uploaded Successfully";

        } catch (Exception e) {
            throw new RuntimeException("Error uploading image: " + e.getMessage());
        }
    }

}
