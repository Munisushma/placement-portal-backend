package com.placement.placement_portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.placement_portal.model.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudentId(Long studentId);
List<Application> findByPlacementDriveId(Long driveId);
}