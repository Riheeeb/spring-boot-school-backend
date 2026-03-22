package com.school.repository;

import com.school.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    
    List<Submission> findByUserId(Long userId);
    
    List<Submission> findByLessonId(Long lessonId);
    
    List<Submission> findByUserIdAndLessonId(Long userId, Long lessonId);
    
    List<Submission> findByStatus(Submission.SubmissionStatus status);
    
    List<Submission> findBySubmissionType(Submission.SubmissionType submissionType);
    
    List<Submission> findByGradedById(Long gradedById);
    
    @Query("SELECT s FROM Submission s WHERE s.user.id = :userId ORDER BY s.submittedAt DESC")
    List<Submission> findByUserIdOrderBySubmittedAtDesc(@Param("userId") Long userId);
    
    @Query("SELECT s FROM Submission s WHERE s.lesson.id = :lessonId ORDER BY s.submittedAt DESC")
    List<Submission> findByLessonIdOrderBySubmittedAtDesc(@Param("lessonId") Long lessonId);
    
    @Query("SELECT s FROM Submission s WHERE s.status = 'SUBMITTED' ORDER BY s.submittedAt ASC")
    List<Submission> findPendingSubmissions();
    
    @Query("SELECT COUNT(s) FROM Submission s WHERE s.user.id = :userId AND s.status = :status")
    long countByUserIdAndStatus(@Param("userId") Long userId, @Param("status") Submission.SubmissionStatus status);
    
    @Query("SELECT AVG(s.score) FROM Submission s WHERE s.lesson.id = :lessonId AND s.status = 'GRADED'")
    Double getAverageScoreByLessonId(@Param("lessonId") Long lessonId);
    
    @Query("SELECT s FROM Submission s WHERE s.status = 'REVIEW_PENDING' ORDER BY s.submittedAt ASC")
    List<Submission> findSubmissionsRequiringReview();
    
    @Query("SELECT COUNT(s) FROM Submission s WHERE s.lesson.course.id = :courseId AND s.user.id = :userId")
    long countByCourseIdAndUserId(@Param("courseId") Long courseId, @Param("userId") Long userId);
}
