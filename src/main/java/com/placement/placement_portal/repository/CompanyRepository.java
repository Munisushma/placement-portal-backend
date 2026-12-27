package com.placement.placement_portal.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.placement.placement_portal.model.Company;
 
public interface CompanyRepository extends JpaRepository<Company,Long> {
Optional<Company> findByEmail(String email);
}
