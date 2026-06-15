package com.example.unveil.DTO.EducationDTO;


import lombok.Data;

@Data
public class EducationRequestDTO {


    private String institution;


    private String degreeOrCourse;

    private String field;

    // Use Integer (nullable) for optional years
    private Integer startYear;
    private Integer endYear;

    private String description;
    private String certificateUrl;
}
