package com.placement.placement_portal.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

import com.placement.placement_portal.model.Resume;
public interface ResumeRepository  extends JpaRepository<Resume,Long>{
     Optional<Resume> findByStudentId(Long studentId);
}
