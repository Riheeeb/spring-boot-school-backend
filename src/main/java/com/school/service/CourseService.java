package com.school.service;

import com.school.dto.CourseDTO;
import com.school.entity.Course;

import java.util.List;
import java.util.Optional;

public interface CourseService {
    
    CourseDTO createCourse(CourseDTO courseDTO);
    
    CourseDTO updateCourse(Long id, CourseDTO courseDTO);
    
    Optional<CourseDTO> getCourseById(Long id);
    
    List<CourseDTO> getAllCourses();
    
    List<CourseDTO> getPublishedCourses();
    
    List<CourseDTO> getCoursesByInstructor(Long instructorId);
    
    List<CourseDTO> getCoursesByCategory(String category);
    
    List<CourseDTO> getCoursesByDifficultyLevel(Course.DifficultyLevel difficultyLevel);
    
    void deleteCourse(Long id);
    
    CourseDTO publishCourse(Long id);
    
    CourseDTO unpublishCourse(Long id);
    
    List<CourseDTO> searchCourses(String keyword);
    
    List<CourseDTO> getCoursesByMaxPrice(Double maxPrice);
    
    List<String> getAllCategories();
    
    CourseDTO getCourseWithStats(Long id);
    
    long countCoursesByInstructor(Long instructorId);
}
