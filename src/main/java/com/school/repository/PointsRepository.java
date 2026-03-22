package com.school.repository;

import com.school.entity.Points;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PointsRepository extends JpaRepository<Points, Long> {
    
    List<Points> findByUserId(Long userId);
    
    List<Points> findByPointsType(Points.PointsType pointsType);
    
    List<Points> findByUserIdAndPointsType(Long userId, Points.PointsType pointsType);
    
    List<Points> findBySourceType(Points.SourceType sourceType);
    
    List<Points> findBySourceIdAndSourceType(Long sourceId, Points.SourceType sourceType);
    
    @Query("SELECT p FROM Points p WHERE p.user.id = :userId ORDER BY p.createdAt DESC")
    List<Points> findByUserIdOrderByCreatedAtDesc(@Param("userId") Long userId);
    
    @Query("SELECT SUM(p.pointsEarned) FROM Points p WHERE p.user.id = :userId")
    Integer getTotalPointsByUserId(@Param("userId") Long userId);
    
    @Query("SELECT SUM(p.pointsEarned) FROM Points p WHERE p.user.id = :userId AND p.pointsType = :pointsType")
    Integer getTotalPointsByUserIdAndType(@Param("userId") Long userId, @Param("pointsType") Points.PointsType pointsType);
    
    @Query("SELECT COUNT(p) FROM Points p WHERE p.user.id = :userId AND p.pointsType = :pointsType")
    long countByUserIdAndPointsType(@Param("userId") Long userId, @Param("pointsType") Points.PointsType pointsType);
    
    @Query("SELECT p.pointsType, SUM(p.pointsEarned) FROM Points p WHERE p.user.id = :userId GROUP BY p.pointsType")
    List<Object[]> getPointsBreakdownByUserId(@Param("userId") Long userId);
    
    @Query("SELECT p FROM Points p WHERE p.createdAt >= :startDate AND p.createdAt <= :endDate ORDER BY p.createdAt DESC")
    List<Points> findByDateRange(@Param("startDate") java.time.LocalDateTime startDate, @Param("endDate") java.time.LocalDateTime endDate);
    
    @Query("SELECT SUM(p.pointsEarned) FROM Points p WHERE p.createdAt >= :startDate AND p.createdAt <= :endDate")
    Integer getTotalPointsInDateRange(@Param("startDate") java.time.LocalDateTime startDate, @Param("endDate") java.time.LocalDateTime endDate);
}
