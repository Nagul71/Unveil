package com.example.unveil.DTO.EducationDTO;

import lombok.Data;

@Data
public class EducationResponseDTO {

    private Long id;
    private String institution;
    private String degreeOrCourse;
    private String field;
    private Integer startYear;
    private Integer endYear;
    private String description;
    private String certificateUrl;

}
