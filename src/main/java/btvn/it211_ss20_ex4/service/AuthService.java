package btvn.it211_ss20_ex4.service;

import btvn.it211_ss20_ex4.dto.*;
import btvn.it211_ss20_ex4.entity.*;
import btvn.it211_ss20_ex4.repository.*;
import btvn.it211_ss20_ex4.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final StudentRepository studentRepository;
    private final StudentTokenRepository studentTokenRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        Student student = studentRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        String accessToken = jwtService.generateAccessToken(student);
        String refreshToken = jwtService.generateRefreshToken(student);

        StudentToken studentToken = StudentToken.builder()
                .tokenString(refreshToken)
                .accessToken(accessToken)
                .isRevoked(false)
                .isExpired(false)
                .student(student)
                .build();

        studentTokenRepository.save(studentToken);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public AuthResponse refresh(RefreshTokenRequest request) {
        StudentToken storedToken = studentTokenRepository
                .findByTokenStringAndIsRevokedFalseAndIsExpiredFalse(request.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Refresh token invalid"));

        String email = jwtService.extractUsername(request.getRefreshToken());

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        String newAccessToken = jwtService.generateAccessToken(student);

        storedToken.setAccessToken(newAccessToken);
        studentTokenRepository.save(storedToken);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(storedToken.getTokenString())
                .build();
    }

    public void logout(String accessToken) {
        String email = jwtService.extractUsername(accessToken);

        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        studentTokenRepository.findAllByStudentAndIsRevokedFalseAndIsExpiredFalse(student)
                .stream()
                .peek(token -> {
                    token.setIsRevoked(true);
                    token.setIsExpired(true);
                })
                .forEach(studentTokenRepository::save);

        SecurityContextHolder.clearContext();
    }
}