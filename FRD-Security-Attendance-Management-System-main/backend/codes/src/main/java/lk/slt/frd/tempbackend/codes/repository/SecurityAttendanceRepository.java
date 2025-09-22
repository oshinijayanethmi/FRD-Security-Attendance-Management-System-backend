package lk.slt.frd.tempbackend.codes.repository;

import lk.slt.frd.tempbackend.codes.model.SecurityAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SecurityAttendanceRepository extends JpaRepository<SecurityAttendance, Long> {
    List<SecurityAttendance> findBySupervisorNumber(String supervisorNumber);
}

