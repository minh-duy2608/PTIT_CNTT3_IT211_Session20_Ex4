package btvn.it211_ss20_ex4.repository;

import btvn.it211_ss20_ex4.entity.Student;
import btvn.it211_ss20_ex4.entity.StudentToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentTokenRepository extends JpaRepository<StudentToken, Long> {

    Optional<StudentToken> findByTokenStringAndIsRevokedFalseAndIsExpiredFalse(String tokenString);

    Optional<StudentToken> findByAccessTokenAndIsRevokedFalseAndIsExpiredFalse(String accessToken);

    List<StudentToken> findAllByStudentAndIsRevokedFalseAndIsExpiredFalse(Student student);
}