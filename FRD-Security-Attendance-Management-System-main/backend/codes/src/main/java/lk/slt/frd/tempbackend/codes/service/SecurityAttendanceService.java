package lk.slt.frd.tempbackend.codes.service;

import lk.slt.frd.tempbackend.codes.model.SecurityAttendance;
import lk.slt.frd.tempbackend.codes.repository.SecurityAttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SecurityAttendanceService {

    @Autowired
    private SecurityAttendanceRepository repository;

    // Save Single Entry
    public SecurityAttendance saveAttendance(SecurityAttendance attendance) {
        return repository.save(attendance);
    }

    // Save Multiple Entries
    public List<SecurityAttendance> saveAllAttendances(List<SecurityAttendance> attendances) {
        return repository.saveAll(attendances);
    }

    // Retrieve All Entries
    public List<SecurityAttendance> getAllAttendances() {
        return repository.findAll();
    }

    // Retrieve Attendances by Supervisor Number
    public List<SecurityAttendance> getAttendanceBySupervisor(String supervisorNumber) {
        return repository.findBySupervisorNumber(supervisorNumber);
    }
}

