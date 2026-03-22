package com.school.service;

import com.school.dto.PointsDTO;
import com.school.entity.Points;

import java.time.LocalDateTime;
import java.util.List;

public interface PointsService {
    
    PointsDTO awardPoints(Long userId, Integer points, Points.PointsType pointsType, 
                         Long sourceId, Points.SourceType sourceType, String description);
    
    List<PointsDTO> getUserPoints(Long userId);
    
    List<PointsDTO> getUserPointsByType(Long userId, Points.PointsType pointsType);
    
    Integer getTotalPoints(Long userId);
    
    Integer getTotalPointsByType(Long userId, Points.PointsType pointsType);
    
    List<PointsDTO> getPointsByType(Points.PointsType pointsType);
    
    List<PointsDTO> getPointsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    List<Object[]> getPointsBreakdown(Long userId);
    
    void deductPoints(Long userId, Integer points, String reason);
    
    PointsDTO addBonusPoints(Long userId, Integer points, String reason);
    
    List<PointsDTO> getRecentPoints(Long userId, int limit);
    
    Integer getTotalPointsInDateRange(LocalDateTime startDate, LocalDateTime endDate);
    
    List<PointsDTO> getUserPointsHistory(Long userId);
}
