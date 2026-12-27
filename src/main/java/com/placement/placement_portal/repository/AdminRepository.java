package com.placement.placement_portal.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.placement.placement_portal.model.Admin;
public interface AdminRepository  extends JpaRepository<Admin, Long>{
    Optional<Admin> findByEmail(String email);
}
