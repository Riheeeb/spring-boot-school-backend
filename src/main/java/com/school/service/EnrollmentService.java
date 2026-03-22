package com.school.service;

import com.school.dto.EnrollmentDTO;
import com.school.entity.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentService {
    
    EnrollmentDTO enrollUser(Long userId, Long courseId);
    
    Optional<EnrollmentDTO> getEnrollmentById(Long id);
    
    Optional<EnrollmentDTO> getEnrollmentByUserAndCourse(Long userId, Long courseId);
    
    List<EnrollmentDTO> getUserEnrollments(Long userId);
    
    List<EnrollmentDTO> getCourseEnrollments(Long courseId);
    
    List<EnrollmentDTO> getEnrollmentsByStatus(Enrollment.EnrollmentStatus status);
    
    EnrollmentDTO updateEnrollmentStatus(Long id, Enrollment.EnrollmentStatus status);
    
    EnrollmentDTO updateProgress(Long id, Double progressPercentage);
    
    EnrollmentDTO completeCourse(Long enrollmentId);
    
    void unenrollUser(Long userId, Long courseId);
    
    List<EnrollmentDTO> getCompletedEnrollments();
    
    long countEnrollmentsByCourse(Long courseId);
    
    long countEnrollmentsByCourseAndStatus(Long courseId, Enrollment.EnrollmentStatus status);
    
    Double getAverageProgressByCourse(Long courseId);
    
    List<EnrollmentDTO> getEnrollmentsWithStats(Long userId);
}
