package com.school.repository;

import com.school.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    List<Course> findByInstructorId(Long instructorId);
    
    List<Course> findByCategory(String category);
    
    List<Course> findByDifficultyLevel(Course.DifficultyLevel difficultyLevel);
    
    List<Course> findByIsPublished(Boolean isPublished);
    
    List<Course> findByInstructorIdAndIsPublished(Long instructorId, Boolean isPublished);
    
    @Query("SELECT c FROM Course c WHERE c.title LIKE %:title% OR c.description LIKE %:title%")
    List<Course> findByTitleOrDescriptionContaining(@Param("title") String title);
    
    @Query("SELECT c FROM Course c WHERE c.isPublished = true ORDER BY c.createdAt DESC")
    List<Course> findPublishedCourses();
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.instructor.id = :instructorId")
    long countByInstructorId(@Param("instructorId") Long instructorId);
    
    @Query("SELECT c FROM Course c WHERE c.price <= :maxPrice AND c.isPublished = true")
    List<Course> findCoursesByMaxPrice(@Param("maxPrice") Double maxPrice);
    
    @Query("SELECT DISTINCT c.category FROM Course c WHERE c.category IS NOT NULL")
    List<String> findAllCategories();
}
