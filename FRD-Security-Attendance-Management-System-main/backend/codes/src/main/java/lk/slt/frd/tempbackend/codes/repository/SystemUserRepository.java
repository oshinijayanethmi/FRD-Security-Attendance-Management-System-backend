package lk.slt.frd.tempbackend.codes.repository;

import lk.slt.frd.tempbackend.codes.model.SystemUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SystemUserRepository extends JpaRepository<SystemUser, Long> {
    SystemUser findByUserName(String userName);


}

