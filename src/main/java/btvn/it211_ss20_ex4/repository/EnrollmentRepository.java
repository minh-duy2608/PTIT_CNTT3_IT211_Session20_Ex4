package btvn.it211_ss20_ex4.repository;

import btvn.it211_ss20_ex4.entity.Enrollment;
import btvn.it211_ss20_ex4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findAllByStudent(Student student);

    Optional<Enrollment> findByStudentAndCourseId(Student student, Long courseId);
}