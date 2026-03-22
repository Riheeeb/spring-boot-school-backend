package com.school.repository;

import com.school.entity.UserBadge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserBadgeRepository extends JpaRepository<UserBadge, Long> {
    
    List<UserBadge> findByUserId(Long userId);
    
    List<UserBadge> findByBadgeId(Long badgeId);
    
    @Query("SELECT ub FROM UserBadge ub WHERE ub.user.id = :userId ORDER BY ub.earnedAt DESC")
    List<UserBadge> findByUserIdOrderByEarnedAtDesc(@Param("userId") Long userId);
    
    @Query("SELECT ub FROM UserBadge ub WHERE ub.badge.badgeType = :badgeType ORDER BY ub.earnedAt DESC")
    List<UserBadge> findByBadgeTypeOrderByEarnedAtDesc(@Param("badgeType") com.school.entity.Badge.BadgeType badgeType);
    
    @Query("SELECT COUNT(ub) FROM UserBadge ub WHERE ub.user.id = :userId")
    long countByUserId(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(ub) FROM UserBadge ub WHERE ub.badge.id = :badgeId")
    long countByBadgeId(@Param("badgeId") Long badgeId);
    
    @Query("SELECT ub FROM UserBadge ub WHERE ub.user.id = :userId AND ub.badge.id = :badgeId")
    List<UserBadge> findByUserIdAndBadgeId(@Param("userId") Long userId, @Param("badgeId") Long badgeId);
    
    @Query("SELECT ub FROM UserBadge ub WHERE ub.earnedAt >= :startDate AND ub.earnedAt <= :endDate ORDER BY ub.earnedAt DESC")
    List<UserBadge> findByEarnedAtBetween(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT ub FROM UserBadge ub WHERE ub.user.id = :userId AND ub.earnedAt >= :startDate ORDER BY ub.earnedAt DESC")
    List<UserBadge> findByUserIdAndEarnedAtAfter(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate);
    
    @Query("SELECT COUNT(ub) FROM UserBadge ub WHERE ub.user.id = :userId AND ub.badge.badgeType = :badgeType")
    long countByUserIdAndBadgeType(@Param("userId") Long userId, @Param("badgeType") com.school.entity.Badge.BadgeType badgeType);
    
    @Query("SELECT ub.badge.badgeType, COUNT(ub) FROM UserBadge ub WHERE ub.user.id = :userId GROUP BY ub.badge.badgeType")
    List<Object[]> getBadgeTypeBreakdownByUserId(@Param("userId") Long userId);
}
