package com.school.dto;

import com.school.entity.StudyPlanCourse;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StudyPlanCourseDTO {
    private Long id;
    private Long studyPlanId;
    private String studyPlanTitle;
    private Long courseId;
    private String courseTitle;
    private String courseCategory;
    private LocalDate plannedStartDate;
    private LocalDate plannedCompletionDate;
    private LocalDate actualStartDate;
    private LocalDate actualCompletionDate;
    private StudyPlanCourse.CourseStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Additional fields for responses
    private String instructorName;
    private Integer durationHours;
    private String difficultyLevel;
    private Integer daysFromStart;
    private Integer daysUntilCompletion;
    private Boolean isOnSchedule;
    private Double progressPercentage;
    private Boolean isOverdue;
}
