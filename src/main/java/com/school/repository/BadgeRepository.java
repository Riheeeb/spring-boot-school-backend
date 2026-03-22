package com.school.repository;

import com.school.entity.Badge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BadgeRepository extends JpaRepository<Badge, Long> {
    
    List<Badge> findByBadgeType(Badge.BadgeType badgeType);
    
    List<Badge> findByIsActive(Boolean isActive);
    
    List<Badge> findByBadgeTypeAndIsActive(Badge.BadgeType badgeType, Boolean isActive);
    
    @Query("SELECT b FROM Badge b WHERE b.pointsRequired <= :userPoints AND b.isActive = true")
    List<Badge> findBadgesUserCanEarn(@Param("userPoints") Integer userPoints);
    
    @Query("SELECT b FROM Badge b WHERE b.name LIKE %:name% OR b.description LIKE %:name%")
    List<Badge> findByNameOrDescriptionContaining(@Param("name") String name);
    
    @Query("SELECT COUNT(b) FROM Badge b WHERE b.badgeType = :badgeType AND b.isActive = true")
    long countByBadgeTypeAndIsActive(@Param("badgeType") Badge.BadgeType badgeType);
    
    @Query("SELECT b FROM Badge b ORDER BY b.pointsRequired ASC")
    List<Badge> findAllOrderByPointsRequired();
    
    @Query("SELECT b FROM Badge b WHERE b.isActive = true ORDER BY b.createdAt DESC")
    List<Badge> findActiveBadgesOrderByCreatedAtDesc();
    
    @Query("SELECT DISTINCT b.badgeType FROM Badge b WHERE b.isActive = true")
    List<Badge.BadgeType> findAllActiveBadgeTypes();
}
