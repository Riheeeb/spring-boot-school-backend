package com.educationonline.backend.dtos;

import java.util.List;

import com.educationonline.backend.entities.Courses;

public record teacherPublicCourses(
     Long totalCourses,
    List<Courses> courses
) {}
