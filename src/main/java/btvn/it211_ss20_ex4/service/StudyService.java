package btvn.it211_ss20_ex4.service;

import btvn.it211_ss20_ex4.client.CertificateClient;
import btvn.it211_ss20_ex4.dto.*;
import btvn.it211_ss20_ex4.entity.*;
import btvn.it211_ss20_ex4.exception.CourseNotCompletedException;
import btvn.it211_ss20_ex4.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudyService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final CertificateClient certificateClient;

    public ProgressDTO getMyProgress() {
        Student student = getCurrentStudent();

        List<Enrollment> enrollments = enrollmentRepository.findAllByStudent(student);

        Integer totalLessonsCompleted = enrollments
                .stream()
                .mapToInt(Enrollment::getLessonsCompleted)
                .sum();

        List<String> completedCourseTitles = enrollments
                .stream()
                .filter(enrollment ->
                        enrollment.getLessonsCompleted()
                                .equals(enrollment.getCourse().getTotalLessons())
                )
                .map(enrollment -> enrollment.getCourse().getTitle())
                .toList();

        return ProgressDTO.builder()
                .totalLessonsCompleted(totalLessonsCompleted)
                .completedCourseTitles(completedCourseTitles)
                .build();
    }

    public CertificateResponse claimCertificate(Long courseId) {
        Student student = getCurrentStudent();

        Enrollment enrollment = enrollmentRepository.findByStudentAndCourseId(student, courseId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        boolean completed = enrollment.getLessonsCompleted()
                .equals(enrollment.getCourse().getTotalLessons());

        if (!completed) {
            throw new CourseNotCompletedException("Course not completed yet");
        }

        CertificateRequest request = CertificateRequest.builder()
                .studentName(student.getFullName())
                .courseTitle(enrollment.getCourse().getTitle())
                .build();

        return certificateClient.createCertificate(request);
    }

    private Student getCurrentStudent() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }
}