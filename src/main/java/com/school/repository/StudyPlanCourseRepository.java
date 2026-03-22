package com.school.repository;

import com.school.entity.StudyPlanCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StudyPlanCourseRepository extends JpaRepository<StudyPlanCourse, Long> {
    
    List<StudyPlanCourse> findByStudyPlanId(Long studyPlanId);
    
    List<StudyPlanCourse> findByCourseId(Long courseId);
    
    List<StudyPlanCourse> findByStatus(StudyPlanCourse.CourseStatus status);
    
    List<StudyPlanCourse> findByStudyPlanIdAndStatus(Long studyPlanId, StudyPlanCourse.CourseStatus status);
    
    List<StudyPlanCourse> findByStudyPlanIdOrderByPlannedStartDate(Long studyPlanId);
    
    @Query("SELECT spc FROM StudyPlanCourse spc WHERE spc.studyPlan.id = :studyPlanId ORDER BY spc.plannedStartDate ASC")
    List<StudyPlanCourse> findByStudyPlanIdOrderByPlannedStartDateAsc(@Param("studyPlanId") Long studyPlanId);
    
    @Query("SELECT COUNT(spc) FROM StudyPlanCourse spc WHERE spc.studyPlan.id = :studyPlanId")
    long countByStudyPlanId(@Param("studyPlanId") Long studyPlanId);
    
    @Query("SELECT COUNT(spc) FROM StudyPlanCourse spc WHERE spc.studyPlan.id = :studyPlanId AND spc.status = :status")
    long countByStudyPlanIdAndStatus(@Param("studyPlanId") Long studyPlanId, @Param("status") StudyPlanCourse.CourseStatus status);
    
    @Query("SELECT spc FROM StudyPlanCourse spc WHERE spc.plannedStartDate <= :date AND spc.status = 'PLANNED'")
    List<StudyPlanCourse> findCoursesToStart(@Param("date") LocalDate date);
    
    @Query("SELECT spc FROM StudyPlanCourse spc WHERE spc.course.id = :courseId AND spc.status = 'IN_PROGRESS'")
    List<StudyPlanCourse> findInProgressCoursesByCourseId(@Param("courseId") Long courseId);
    
    @Query("SELECT spc FROM StudyPlanCourse spc WHERE spc.actualStartDate IS NOT NULL AND spc.actualCompletionDate IS NULL")
    List<StudyPlanCourse> findCoursesInProgress();
    
    @Query("SELECT spc FROM StudyPlanCourse spc WHERE spc.studyPlan.user.id = :userId AND spc.status = :status")
    List<StudyPlanCourse> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") StudyPlanCourse.CourseStatus status);
}
