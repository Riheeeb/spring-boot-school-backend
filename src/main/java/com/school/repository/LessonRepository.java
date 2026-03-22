package com.school.repository;

import com.school.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    
    List<Lesson> findByCourseId(Long courseId);
    
    List<Lesson> findByCourseIdOrderByLessonOrder(Long courseId);
    
    List<Lesson> findByCourseIdAndIsPublished(Long courseId, Boolean isPublished);
    
    List<Lesson> findByCourseIdAndIsPublishedOrderByLessonOrder(Long courseId, Boolean isPublished);
    
    Optional<Lesson> findByCourseIdAndLessonOrder(Long courseId, Integer lessonOrder);
    
    @Query("SELECT l FROM Lesson l WHERE l.title LIKE %:title% OR l.description LIKE %:title%")
    List<Lesson> findByTitleOrDescriptionContaining(@Param("title") String title);
    
    @Query("SELECT COUNT(l) FROM Lesson l WHERE l.course.id = :courseId")
    long countByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT l FROM Lesson l WHERE l.course.id = :courseId AND l.isPublished = true ORDER BY l.lessonOrder")
    List<Lesson> findPublishedLessonsByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT MAX(l.lessonOrder) FROM Lesson l WHERE l.course.id = :courseId")
    Integer findMaxLessonOrderByCourseId(@Param("courseId") Long courseId);
}
