package com.school.dto;

import com.school.entity.Points;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PointsDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Integer pointsEarned;
    private Points.PointsType pointsType;
    private Long sourceId;
    private Points.SourceType sourceType;
    private String description;
    private LocalDateTime createdAt;
    
    // Additional fields for responses
    private String sourceTitle;
    private String pointsTypeDisplay;
    private String sourceTypeDisplay;
    private Boolean isPositive;
    private Integer runningTotal;
}
