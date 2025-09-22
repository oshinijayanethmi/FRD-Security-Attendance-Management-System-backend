package lk.slt.frd.tempbackend.codes.repository;

import lk.slt.frd.tempbackend.codes.model.SecurityEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface SecurityEmployeeRepository extends JpaRepository<SecurityEmployee, Long> {
    List<SecurityEmployee> findBySupervisorId(Long supervisorId);
    // Fetch only names where supervisor_id matches userno
    @Query("SELECT s.name FROM SecurityEmployee s WHERE s.supervisor.id = :userno")
    List<String> findSecurityOfficerNamesBySupervisorId(@Param("userno") Long userno);


}

