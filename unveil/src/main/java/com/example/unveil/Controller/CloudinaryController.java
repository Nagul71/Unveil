package com.example.unveil.Controller;
import com.example.unveil.Service.CloudinaryUploadService;
import com.example.unveil.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;


@Controller
@RequestMapping("/cloud")
@CrossOrigin(origins = "http://localhost:5173")
public class CloudinaryController {


    private final CloudinaryUploadService cloudinaryUploadService;

    public CloudinaryController(CloudinaryUploadService cloudinaryUploadService)
    {
        this.cloudinaryUploadService = cloudinaryUploadService;
    }


    @PostMapping("/upload-image")
    public ResponseEntity<String> uploadImage(@RequestParam("userId") Long userId,
                                              @RequestParam("type") String type,
                                              @RequestParam("file")MultipartFile file)
    {
        String user = cloudinaryUploadService.uploadImage(userId,type,file);
        return ResponseEntity.ok(user);
    }
}
