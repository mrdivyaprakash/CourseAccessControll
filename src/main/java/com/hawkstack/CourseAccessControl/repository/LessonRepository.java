package com.hawkstack.CourseAccessControl.repository;





import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hawkstack.CourseAccessControl.model.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    List<Lesson> findByCourseId(Long courseId);


}
