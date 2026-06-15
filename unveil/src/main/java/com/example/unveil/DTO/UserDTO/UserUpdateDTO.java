package com.example.unveil.DTO.UserDTO;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserUpdateDTO {

    private String fullName;
    private String email;
    private String professionTitle;
    private String headline;
    private String bio;
    private String profileImageUrl;
    private String coverImageUrl;
    private String city;
    private String country;
    private String language;
    private String theme;
    private String uniqueSlug;
    private String contactEmail;
    private String contactPhone;
}
