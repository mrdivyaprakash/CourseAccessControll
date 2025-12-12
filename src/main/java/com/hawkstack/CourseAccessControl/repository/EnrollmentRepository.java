package com.hawkstack.CourseAccessControl.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hawkstack.CourseAccessControl.model.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long>{

	boolean existsByUserIdAndCourseId(Long userId, Long courseId);
}
 


