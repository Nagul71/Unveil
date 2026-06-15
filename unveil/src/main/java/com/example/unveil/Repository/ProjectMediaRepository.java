package com.example.unveil.Repository;

import com.example.unveil.Entity.ProjectMedia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectMediaRepository extends JpaRepository<ProjectMedia, Long> {
    List<ProjectMedia> findByProjectId(Long projectId);
}
