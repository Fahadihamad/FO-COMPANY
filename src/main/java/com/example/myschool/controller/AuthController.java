package com.example.myschool.controller;

import com.example.myschool.DTO.AuthResponse;
import com.example.myschool.DTO.LoginRequest;
import com.example.myschool.enums.Role;
import com.example.myschool.model.User;
import com.example.myschool.repository.UserRepository;
import com.example.myschool.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired private
    AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

//    @PostMapping("/login")
//    public String login(@RequestBody User user) {
//        Authentication auth = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
//        return jwtUtil.generateToken(user.getEmail());
//    }
@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {
    // Check if the email exists first
    Optional<User> optionalUser = userRepository.findByEmail(request.getEmail());
    if (optionalUser.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Email does not exist. Please create an account.");
    }

    try {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
    } catch (BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid email or password.");
    }

    User user = optionalUser.get();
    String token = jwtUtil.generateToken(user.getEmail());

    AuthResponse response = new AuthResponse(token, user.getRole(), user.getId());
    return ResponseEntity.ok(response);
}


    @PostMapping("/register-admin")
    public ResponseEntity<Map<String, String>> registerAdmin(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already exists"));
        }

        user.setRole(Role.ADMIN);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Admin registered successfully"));
    }



    @PostMapping("/register-teacher")
    public ResponseEntity<Map<String, String>> registerTeacher(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already exists"));
        }

        user.setRole(Role.TEACHER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Teacher registered successfully"));
    }


    @PostMapping("/register-director")
    public ResponseEntity<Map<String, String>> registerDirector(@RequestBody User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already exists"));
        }

        user.setRole(Role.DIRECTOR);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return ResponseEntity.ok(Map.of("message", "Director registered successfully"));
    }

    // === Separate CRUD APIs by Role ===

    // Admin
    @GetMapping("/admins")
    public List<User> getAllAdmins() {
        return userRepository.findByRole(Role.ADMIN);
    }

    @GetMapping("/admins/{id}")
    public User getAdminById(@PathVariable Long id) {
        return userRepository.findById(id).filter(u -> u.getRole() == Role.ADMIN).orElse(null);
    }

    @PutMapping("/admins/{id}")
    public String updateAdmin(@PathVariable Long id, @RequestBody User updatedUser) {
        return updateUserByRole(id, updatedUser, Role.ADMIN);
    }

    @DeleteMapping("/admins/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        return deleteUserByRole(id, Role.ADMIN);
    }

    // Teacher
    @GetMapping("/teachers")
    public List<User> getAllTeachers() {
        return userRepository.findByRole(Role.TEACHER);
    }

    @GetMapping("/teachers/{id}")
    public User getTeacherById(@PathVariable Long id) {
        return userRepository.findById(id).filter(u -> u.getRole() == Role.TEACHER).orElse(null);
    }

    @PutMapping("/teachers/{id}")
    public String updateTeacher(@PathVariable Long id, @RequestBody User updatedUser) {
        return updateUserByRole(id, updatedUser, Role.TEACHER);
    }

    @DeleteMapping("/teachers/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        return deleteUserByRole(id, Role.TEACHER);
    }

    // Director
    @GetMapping("/directors")
    public List<User> getAllDirectors() {
        return userRepository.findByRole(Role.DIRECTOR);
    }

    @GetMapping("/directors/{id}")
    public User getDirectorById(@PathVariable Long id) {
        return userRepository.findById(id).filter(u -> u.getRole() == Role.DIRECTOR).orElse(null);
    }

    @PutMapping("/directors/{id}")
    public String updateDirector(@PathVariable Long id, @RequestBody User updatedUser) {
        return updateUserByRole(id, updatedUser, Role.DIRECTOR);
    }

    @DeleteMapping("/directors/{id}")
    public String deleteDirector(@PathVariable Long id) {
        return deleteUserByRole(id, Role.DIRECTOR);
    }

    // === Shared Helper Methods ===

    private String updateUserByRole(Long id, User updatedUser, Role expectedRole) {
        return userRepository.findById(id).map(user -> {
            if (user.getRole() != expectedRole) return "Role mismatch";
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
                user.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
            }
            userRepository.save(user);
            return "User updated successfully";
        }).orElse("User not found");
    }

    private String deleteUserByRole(Long id, Role expectedRole) {
        return userRepository.findById(id).map(user -> {
            if (user.getRole() != expectedRole) return "Role mismatch";
            userRepository.delete(user);
            return "User deleted successfully";
        }).orElse("User not found");
    }
}
