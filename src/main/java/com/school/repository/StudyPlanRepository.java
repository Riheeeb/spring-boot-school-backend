package com.school.repository;

import com.school.entity.StudyPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StudyPlanRepository extends JpaRepository<StudyPlan, Long> {
    
    List<StudyPlan> findByUserId(Long userId);
    
    List<StudyPlan> findByStatus(StudyPlan.StudyPlanStatus status);
    
    List<StudyPlan> findByUserIdAndStatus(Long userId, StudyPlan.StudyPlanStatus status);
    
    List<StudyPlan> findByTargetCompletionDateBefore(LocalDate date);
    
    List<StudyPlan> findByTargetCompletionDateBetween(LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT sp FROM StudyPlan sp WHERE sp.user.id = :userId ORDER BY sp.createdAt DESC")
    List<StudyPlan> findByUserIdOrderByCreatedAtDesc(@Param("userId") Long userId);
    
    @Query("SELECT sp FROM StudyPlan sp WHERE sp.status = 'ACTIVE' AND sp.targetCompletionDate < :currentDate")
    List<StudyPlan> findOverdueActivePlans(@Param("currentDate") LocalDate currentDate);
    
    @Query("SELECT COUNT(sp) FROM StudyPlan sp WHERE sp.user.id = :userId AND sp.status = :status")
    long countByUserIdAndStatus(@Param("userId") Long userId, @Param("status") StudyPlan.StudyPlanStatus status);
    
    @Query("SELECT sp FROM StudyPlan sp WHERE sp.title LIKE %:title% OR sp.description LIKE %:title%")
    List<StudyPlan> findByTitleOrDescriptionContaining(@Param("title") String title);
    
    @Query("SELECT SUM(sp.totalHoursPlanned) FROM StudyPlan sp WHERE sp.user.id = :userId AND sp.status = 'ACTIVE'")
    Integer getTotalPlannedHoursForActivePlans(@Param("userId") Long userId);
    
    @Query("SELECT sp FROM StudyPlan sp WHERE sp.targetCompletionDate BETWEEN :startDate AND :endDate ORDER BY sp.targetCompletionDate ASC")
    List<StudyPlan> findByTargetCompletionDateBetweenOrderByDate(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
