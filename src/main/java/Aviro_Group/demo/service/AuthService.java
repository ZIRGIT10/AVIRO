package Aviro_Group.demo.service;

import Aviro_Group.demo.Model.College;
import Aviro_Group.demo.Model.RefreshToken;
import Aviro_Group.demo.Model.User;
import Aviro_Group.demo.dto.LoginRequest;
import Aviro_Group.demo.dto.RegisterRequest;
import Aviro_Group.demo.repository.CollegeRepository;
import Aviro_Group.demo.repository.RefreshTokenRepository;
import Aviro_Group.demo.repository.UserRepository;
import Aviro_Group.demo.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CollegeRepository collegeRepository;

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // ─────────────────────────────────────────
    // REGISTER
    // ─────────────────────────────────────────
    public Map<String, Object> register(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByCollegeEmail(request.getCollegeEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Check if phone already exists
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Phone number already registered");
        }

        // Check if college exists
        College college = collegeRepository.findById(request.getCollegeId())
                .orElseThrow(() -> new RuntimeException("College not found"));

        // Validate college email domain
        String emailDomain = request.getCollegeEmail()
                .substring(request.getCollegeEmail().indexOf("@") + 1);

        if (!emailDomain.equals(college.getEmailDomain())) {
            throw new RuntimeException(
                    "Email domain does not match college domain: " + college.getEmailDomain()
            );
        }

        // Build and save user
        User user = User.builder()
                .name(request.getName())
                .collegeEmail(request.getCollegeEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .college(college)
                .role(User.Role.valueOf(request.getRole()))
                .rating(0.0)
                .isVerified(false)
                .build();

        userRepository.save(user);

        // Generate tokens
        String accessToken  = jwtUtil.generateAccessToken(user.getCollegeEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getCollegeEmail());

        // Save refresh token to DB
        saveRefreshToken(user, refreshToken);

        // Build response
        Map<String, Object> response = new HashMap<>();
        response.put("accessToken", accessToken);
        response.put("refreshToken", refreshToken);
        response.put("userId", user.getId());
        response.put("name", user.getName());
        response.put("role", user.getRole());
        return response;
    }

    // ─────────────────────────────────────────
    // LOGIN
    // ─────────────────────────────────────────
    public Map<String, Object> login(LoginRequest request) {

        // Authenticate email + password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getCollegeEmail(),
                        request.getPassword()
                )
        );

        // Fetch user
        User user = userRepository.findByCollegeEmail(request.getCollegeEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate tokens
        String accessToken  = jwtUtil.generateAccessToken(user.getCollegeEmail());
        String refreshToken = jwtUtil.generateRefreshToken(user.getCollegeEmail());

        // Delete old refresh token if exists + save new one
        refreshTokenRepository.findByUser(user)
                .ifPresent(refreshTokenRepository::delete);
        saveRefreshToken(user, refreshToken);

        // Build response
        Map<String, Object> response = new HashMap<>();
        response.put("accessToken", accessToken);
        response.put("refreshToken", refreshToken);
        response.put("userId", user.getId());
        response.put("name", user.getName());
        response.put("role", user.getRole());
        return response;
    }

    // ─────────────────────────────────────────
    // REFRESH TOKEN
    // ─────────────────────────────────────────
    public Map<String, Object> refresh(String refreshToken) {

        // Find token in DB
        RefreshToken stored = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        // Check if revoked
        if (stored.getIsRevoked()) {
            throw new RuntimeException("Refresh token has been revoked");
        }

        // Check if expired
        if (stored.getExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Refresh token has expired");
        }

        // Issue new access token
        String newAccessToken = jwtUtil.generateAccessToken(
                stored.getUser().getCollegeEmail()
        );

        Map<String, Object> response = new HashMap<>();
        response.put("accessToken", newAccessToken);
        return response;
    }

    // ─────────────────────────────────────────
    // LOGOUT
    // ─────────────────────────────────────────
    public void logout(String collegeEmail) {
        User user = userRepository.findByCollegeEmail(collegeEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        refreshTokenRepository.findByUser(user)
                .ifPresent(token -> {
                    token.setIsRevoked(true);
                    refreshTokenRepository.save(token);
                });
    }

    // ─────────────────────────────────────────
    // HELPER — SAVE REFRESH TOKEN
    // ─────────────────────────────────────────
    private void saveRefreshToken(User user, String token) {
        RefreshToken refreshToken = RefreshToken.builder()
                .user(user)
                .token(token)
                .expiry(LocalDateTime.now().plusDays(7))
                .isRevoked(false)
                .build();

        refreshTokenRepository.save(refreshToken);
    }
}
