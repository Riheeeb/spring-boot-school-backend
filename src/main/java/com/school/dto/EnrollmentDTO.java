package com.school.dto;

import com.school.entity.Enrollment;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EnrollmentDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Long courseId;
    private String courseTitle;
    private LocalDateTime enrollmentDate;
    private LocalDateTime completionDate;
    private BigDecimal progressPercentage;
    private Enrollment.EnrollmentStatus status;
    private String certificateUrl;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Additional fields for responses
    private String instructorName;
    private String category;
    private Integer durationHours;
    private Integer completedLessons;
    private Integer totalLessons;
    private Boolean hasCertificate;
}
