package com.example.unveil.Mapper;
import com.example.unveil.DTO.UserDTO.UserRequestDTO;
import com.example.unveil.DTO.UserDTO.UserResponseDTO;
import com.example.unveil.DTO.UserDTO.UserUpdateDTO;
import com.example.unveil.Entity.User;
import org.mapstruct.*;


@Mapper(componentModel = "spring")

public interface UserMapper {

//    @Mapping(source = "fullName", target = "fullName")
//    @Mapping(source = "email", target = "email")
//    @Mapping(source = "passwordHash", target = "passwordHash")
    User toEntity(UserRequestDTO dto);
    UserResponseDTO toResponseDTO(User entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(source = "fullName", target = "fullName")
    @Mapping(source = "professionTitle", target = "professionTitle")
    @Mapping(source = "headline", target = "headline")
    @Mapping(source = "bio", target = "bio")
    @Mapping(source = "profileImageUrl", target = "profileImageUrl")
    @Mapping(source = "coverImageUrl", target = "coverImageUrl")
    @Mapping(source = "city", target = "city")
    @Mapping(source = "country", target = "country")
    @Mapping(source = "language", target = "language")
    @Mapping(source = "theme", target = "theme")
    @Mapping(source = "uniqueSlug", target = "uniqueSlug")
    @Mapping(source = "contactEmail", target = "contactEmail")
    @Mapping(source = "contactPhone", target = "contactPhone")
    void updateUserFromDto(UserUpdateDTO dto, @MappingTarget User entity);

}
