package com.rftg.toad.controller;

import com.rftg.toad.config.JwtTokenUtil;
import com.rftg.toad.dto.LoginRequest;
import com.rftg.toad.model.Staff;
import com.rftg.toad.service.StaffService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/staffs")
public class StaffController {
    private final StaffService staffService;
    private final JwtTokenUtil jwtTokenUtil;

    public StaffController(StaffService staffService, JwtTokenUtil jwtTokenUtil) {
        this.staffService = staffService;
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @GetMapping
    public List<Staff> getAllStaffs() {
        return staffService.getAllStaffs();
    }

    @GetMapping("/{id}")
    public Staff getStaffById(@PathVariable Integer id) {
        return staffService.getStaffById(id);
    }

    @PostMapping
    public ResponseEntity<?> createStaff(@RequestBody Staff staff) {
        if (staffService.emailExists(staff.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email déjà utilisé");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(staffService.saveStaff(staff));
    }

    @PutMapping("/{id}")
    public Staff updateStaff(@PathVariable Integer id, @RequestBody Staff staff) {
        staff.setStaffId(id);
        return staffService.saveStaff(staff);
    }

    @DeleteMapping("/{id}")
    public void deleteStaff(@PathVariable Integer id) {
        staffService.deleteStaff(id);
    }

    @PostMapping("/verify")
    public ResponseEntity<Staff> verifyCredentials(@RequestBody LoginRequest login) {
        Staff staff = staffService.findByEmail(login.getEmail());
        if (staff == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        boolean ok = staffService.checkPassword(staff, login.getPassword());
        if (!ok) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        // Crée un UserDetails pour générer le token
        UserDetails userDetails = User.builder()
                .username(staff.getEmail())
                .password(staff.getPassword() != null ? staff.getPassword() : "")
                .authorities(new ArrayList<>())
                .build();

        // Génère le token JWT avec JwtTokenUtil
        String token = jwtTokenUtil.generateToken(userDetails);
        
        // Assigne le token au staff (champ @Transient)
        staff.setToken(token);

        // Ne renvoie pas le mot de passe
        staff.setPassword(null);
        
        return ResponseEntity.ok(staff);
    }
}
