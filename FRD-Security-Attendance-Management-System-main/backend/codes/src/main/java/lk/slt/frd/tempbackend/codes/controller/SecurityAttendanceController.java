package lk.slt.frd.tempbackend.codes.controller;

import lk.slt.frd.tempbackend.codes.model.SecurityAttendance;
import lk.slt.frd.tempbackend.codes.service.SecurityAttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*") // Allow frontend access
public class SecurityAttendanceController {

    @Autowired
    private SecurityAttendanceService service;

    // API to save a single attendance record
    @PostMapping("/save")
    public SecurityAttendance saveAttendance(@RequestBody SecurityAttendance attendance) {
        return service.saveAttendance(attendance);
    }

    // API to save multiple attendance records at once
    @PostMapping("/saveAll")
    public List<SecurityAttendance> saveMultipleAttendance(@RequestBody List<SecurityAttendance> attendances) {
        return service.saveAllAttendances(attendances);
    }

    // API to fetch all attendance records
    @GetMapping("/all")
    public List<SecurityAttendance> getAllAttendance() {
        return service.getAllAttendances();
    }

    // API to fetch attendance records by Supervisor Number
    @GetMapping("/supervisor/{supervisorNumber}")
    public List<SecurityAttendance> getAttendanceBySupervisor(@PathVariable String supervisorNumber) {
        return service.getAttendanceBySupervisor(supervisorNumber);
    }


}

