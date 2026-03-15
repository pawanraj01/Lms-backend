
package com.lms.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.lms.model.Course;
import com.lms.service.CourseService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final CourseService courseService;

    public AdminController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping("/course")
    public Course addCourse(@RequestBody Course course) {
        System.out.println("Admin requested to add course");
        return courseService.addCourse(course);
    }

    @GetMapping("/courses")
    public List<Course> getCourses() {
        System.out.println("Admin fetching course list");
        return courseService.getAllCourses();
    }
}
