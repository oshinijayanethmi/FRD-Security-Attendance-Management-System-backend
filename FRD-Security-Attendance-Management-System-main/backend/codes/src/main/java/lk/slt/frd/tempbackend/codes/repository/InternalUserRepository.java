package lk.slt.frd.tempbackend.codes.repository;

import lk.slt.frd.tempbackend.codes.model.InternalUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InternalUserRepository extends JpaRepository<InternalUser, String> {
    List<InternalUser> findByUserLevel(String userLevel);
    List<InternalUser> findByNameAndUserLevel(String name, String userLevel);
}
