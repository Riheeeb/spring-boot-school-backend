package com.educationonline.backend.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.educationonline.backend.dtos.teacherPublicCourses;
import com.educationonline.backend.entities.Courses;
import com.educationonline.backend.services.CourseService;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
public class CourseController {

    final CourseService courseService;

    @GetMapping("/courses/{courseId}")
    public ResponseEntity<Courses> getPublishedCourse(@PathVariable Long courseId) {
        Courses c = courseService.getPublishedCourseById(courseId);
        if (c == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(c);
    }

@GetMapping("/teachers/{teacherId}/courses")
public ResponseEntity<teacherPublicCourses> getTeacherCourses(
        @PathVariable Long teacherId,
        @RequestParam(defaultValue = "0")  int page,
        @RequestParam(defaultValue = "5") int size) {

    return ResponseEntity.ok(
            courseService.getPublishedCoursesByTeacher(teacherId, page, size));
}
}
