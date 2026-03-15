
package com.lms.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.lms.model.Course;
import com.lms.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(Course course) {
        System.out.println("Adding new course: " + course.getTitle());
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        System.out.println("Fetching all courses...");
        return courseRepository.findAll();
    }
}
