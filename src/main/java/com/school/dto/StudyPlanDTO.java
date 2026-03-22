package com.school.dto;

import com.school.entity.StudyPlan;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class StudyPlanDTO {
    private Long id;
    private Long userId;
    private String userName;
    private String title;
    private String description;
    private LocalDate targetCompletionDate;
    private Integer totalHoursPlanned;
    private StudyPlan.StudyPlanStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Additional fields for responses
    private List<StudyPlanCourseDTO> courses;
    private Integer completedCourses;
    private Integer totalCourses;
    private Integer completionPercentage;
    private Integer daysRemaining;
    private Boolean isOverdue;
    private Integer totalCompletedHours;
    private Double averageProgress;
}
