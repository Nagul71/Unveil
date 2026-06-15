package com.example.unveil.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "project_media")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectMedia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "project_id")
    @JsonBackReference
    private Project project;

    private String mediaUrl;
    private String mediaType;  // image / video / document / audio
    private String caption;
    private Integer displayOrder;
}
