    package com.example.unveil.Entity;

    import com.fasterxml.jackson.annotation.JsonBackReference;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Getter;
    import lombok.NoArgsConstructor;
    import lombok.Setter;

    @Entity
    @Table(name = "social_links")
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public class SocialLink {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @ManyToOne
        @JoinColumn(name = "user_id")
        @JsonBackReference
        private User user;

        private String platform;  // e.g. LinkedIn, Instagram, Behance
        private String url;
        private String iconUrl;
    }
