package btvn.it211_ss20_ex4.repository;

import btvn.it211_ss20_ex4.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}