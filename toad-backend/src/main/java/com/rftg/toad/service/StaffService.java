package com.rftg.toad.service;

import com.rftg.toad.model.Staff;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StaffService {
     // CRUD
    List<Staff> getAllStaffs();
    Staff getStaffById(Integer id);
    Staff saveStaff(Staff staff);
    void deleteStaff(Integer id);

    // Ajoutées pour l'auth
    Staff findByEmail(String email);
    boolean checkPassword(Staff staff, String rawPassword);
    boolean emailExists(String email);
}
