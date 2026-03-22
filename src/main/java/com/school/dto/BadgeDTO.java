package com.school.dto;

import com.school.entity.Badge;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BadgeDTO {
    private Long id;
    private String name;
    private String description;
    private String iconUrl;
    private Badge.BadgeType badgeType;
    private Integer pointsRequired;
    private Boolean isActive;
    private LocalDateTime createdAt;
    
    // Additional fields for responses
    private Boolean isEarnedByUser;
    private LocalDateTime earnedAt;
    private Long earnedCount;
    private String badgeTypeDisplay;
    private Boolean isAvailable;
}
