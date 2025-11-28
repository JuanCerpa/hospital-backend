package com.backend.hospital.controller;

import com.backend.hospital.dto.*;
import com.backend.hospital.model.enums.Gender;
import com.backend.hospital.model.enums.UserRole;
import com.backend.hospital.service.AuthService;
import com.backend.hospital.service.JwtService;
import com.backend.hospital.service.SupabaseStorageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private SupabaseStorageService supabaseStorageService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        JwtResponse response = authService.login(loginRequest);
        return ResponseEntity.ok(ApiResponse.success(response, "Login exitoso"));
    }

    @PostMapping(value = "/register", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponse<UserDto>> register(
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("role") String role,
            @RequestParam(value = "phone", required = false) String phone,
            @RequestParam(value = "dateOfBirth", required = false) String dateOfBirth,
            @RequestParam(value = "gender", required = false) String gender,
            @RequestParam(value = "address", required = false) String address,
            @RequestParam(value = "licenseNumber", required = false) String licenseNumber,
            @RequestParam(value = "specialty", required = false) String specialty,
            @RequestParam(value = "consultationFee", required = false) String consultationFee,
            @RequestParam(value = "profileImage", required = false) MultipartFile profileImage) {

        String imageUrl = null;
        if (profileImage != null && !profileImage.isEmpty()) {
            try {
                imageUrl = supabaseStorageService.uploadImage(profileImage);
            } catch (Exception e) {
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error("Error al subir la imagen: " + e.getMessage(), null));
            }
        }

        CreateUserRequest registerRequest = new CreateUserRequest();
        registerRequest.setEmail(email);
        registerRequest.setPassword(password);
        registerRequest.setFirstName(firstName);
        registerRequest.setLastName(lastName);
        try {
            registerRequest.setRole(UserRole.valueOf(role.toUpperCase()));
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Rol inválido. Usa: PATIENT, DOCTOR, NURSE, STAFF, ADMIN"));
        }
        registerRequest.setPhone(phone);
        registerRequest.setDateOfBirth((dateOfBirth != null && !dateOfBirth.isBlank()) ? java.time.LocalDate.parse(dateOfBirth) : null);
        try {
            registerRequest.setGender((gender != null && !gender.isBlank()) ? Gender.valueOf(gender.toUpperCase()) : null);
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Género inválido. Usa: MALE, FEMALE, OTHER"));
        }
        registerRequest.setAddress(address);
        registerRequest.setLicenseNumber(licenseNumber);
        registerRequest.setSpecialty(specialty);
        if (consultationFee != null && !consultationFee.isBlank()) {
            try {
                registerRequest.setConsultationFee(Double.parseDouble(consultationFee));
            } catch (NumberFormatException ex) {
                return ResponseEntity.badRequest().body(ApiResponse.error("consultationFee debe ser numérico (ej: 25.0)"));
            }
        }
        registerRequest.setProfileImage(imageUrl);

        UserDto userDto = authService.register(registerRequest);
        return ResponseEntity.ok(ApiResponse.success(userDto, "Usuario registrado exitosamente"));
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<JwtResponse>> refreshToken(@Valid @RequestBody RefreshTokenRequest refreshRequest) {
        JwtResponse response = authService.refreshToken(refreshRequest);
        return ResponseEntity.ok(ApiResponse.success(response, "Token refrescado exitosamente"));
    }

    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse<String>> changePassword(
            @Valid @RequestBody ChangePasswordRequest changePasswordRequest,
            @RequestHeader("Authorization") String token) {

        String userEmail = extractEmailFromToken(token);
        authService.changePassword(changePasswordRequest, userEmail);
        return ResponseEntity.ok(ApiResponse.success(null, "Contraseña cambiada exitosamente"));
    }

    private String extractEmailFromToken(String token) {
        if (token != null && token.startsWith("Bearer ")) {
            String jwt = token.substring(7);
            return jwtService.extractUsername(jwt);
        }
        throw new RuntimeException("Token inválido");
    }
}