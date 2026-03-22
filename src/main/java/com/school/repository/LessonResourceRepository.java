package com.school.repository;

import com.school.entity.LessonResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonResourceRepository extends JpaRepository<LessonResource, Long> {
    
    List<LessonResource> findByLessonId(Long lessonId);
    
    List<LessonResource> findByLessonIdAndResourceType(Long lessonId, LessonResource.ResourceType resourceType);
    
    List<LessonResource> findByLessonIdAndIsRequired(Long lessonId, Boolean isRequired);
    
    @Query("SELECT lr FROM LessonResource lr WHERE lr.resourceName LIKE %:name% OR lr.description LIKE %:name%")
    List<LessonResource> findByNameOrDescriptionContaining(@Param("name") String name);
    
    @Query("SELECT COUNT(lr) FROM LessonResource lr WHERE lr.lesson.id = :lessonId")
    long countByLessonId(@Param("lessonId") Long lessonId);
    
    @Query("SELECT lr FROM LessonResource lr WHERE lr.lesson.id = :lessonId AND lr.isRequired = true")
    List<LessonResource> findRequiredResourcesByLessonId(@Param("lessonId") Long lessonId);
    
    @Query("SELECT DISTINCT lr.resourceType FROM LessonResource lr")
    List<LessonResource.ResourceType> findAllResourceTypes();
}
