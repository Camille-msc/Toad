package com.rftg.toad.service;

import com.rftg.toad.model.Staff;
import com.rftg.toad.repository.StaffRepository;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StaffServiceImpl implements StaffService {
    private final StaffRepository staffRepository;
    //private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public StaffServiceImpl(StaffRepository staffRepository) {
        this.staffRepository = staffRepository;
    }

    @Override
    public List<Staff> getAllStaffs() {
        return staffRepository.findAll();
    }

    @Override
    public Staff getStaffById(Integer id) {
        return staffRepository.findById(id).orElse(null);
    }

    @Override
    public Staff saveStaff(Staff staff) {
        return staffRepository.save(staff);
    }

    @Override
    public void deleteStaff(Integer id) {
        staffRepository.deleteById(id);
    }

    // -- nouvelles méthodes --

    @Override
    public Staff findByEmail(String email) {
        return staffRepository.findByEmail(email);
    }

    @Override
    public boolean emailExists(String email) {
        return staffRepository.existsByEmail(email);
    }

    @Override
    public boolean checkPassword(Staff staff, String rawPassword) {
        if (staff == null || staff.getPassword() == null) {
            return false;
        }
        // suppose que le password en base est hashé (bcrypt)
        //return passwordEncoder.matches(rawPassword, staff.getPassword());
        return rawPassword.equals(staff.getPassword());
    }
}