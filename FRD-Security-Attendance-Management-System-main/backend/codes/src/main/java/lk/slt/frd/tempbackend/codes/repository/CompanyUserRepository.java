package lk.slt.frd.tempbackend.codes.repository;

import lk.slt.frd.tempbackend.codes.model.CompanyUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyUserRepository extends JpaRepository<CompanyUser, Long> {
}

