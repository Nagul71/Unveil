package com.example.unveil.Repository;

import com.example.unveil.Entity.Education;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education,Long> {
    List<Education> findByUserIdOrderByStartYearDesc(Long userId);

    List<Education> findByUserId(Long userId);
}
