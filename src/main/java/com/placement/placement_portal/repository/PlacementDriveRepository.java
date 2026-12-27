package com.placement.placement_portal.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.placement.placement_portal.model.PlacementDrive;

public interface PlacementDriveRepository extends JpaRepository<PlacementDrive, Long> {
    List<PlacementDrive> findByStatus(PlacementDrive.DriveStatus status);
List<PlacementDrive> findByCompanyId(Long companyId);
}