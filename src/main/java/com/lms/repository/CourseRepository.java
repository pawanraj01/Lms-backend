
package com.lms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lms.model.Course;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
