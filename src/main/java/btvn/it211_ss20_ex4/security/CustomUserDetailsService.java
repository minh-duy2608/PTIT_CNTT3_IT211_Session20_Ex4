package btvn.it211_ss20_ex4.security;

import btvn.it211_ss20_ex4.entity.Student;
import btvn.it211_ss20_ex4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Student not found"));

        return User.builder()
                .username(student.getEmail())
                .password(student.getPassword())
                .disabled(!student.getIsActive())
                .authorities(List.of())
                .build();
    }
}