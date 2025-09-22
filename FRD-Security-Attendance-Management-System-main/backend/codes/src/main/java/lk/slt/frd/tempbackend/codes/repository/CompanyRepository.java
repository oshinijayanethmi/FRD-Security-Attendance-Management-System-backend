package lk.slt.frd.tempbackend.codes.repository;

import lk.slt.frd.tempbackend.codes.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, String> {

    @Query("SELECT COUNT(c) FROM Company c") // Use entity name, not table name
    long countCompanies();

    Optional<Company> findByComName(String companyName);

}

