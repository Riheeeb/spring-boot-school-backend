package com.school.dto;

import com.school.entity.Course;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class CourseDTO {
    private Long id;
    private String title;
    private String description;
    private Long instructorId;
    private String instructorName;
    private String category;
    private Course.DifficultyLevel difficultyLevel;
    private Integer durationHours;
    private BigDecimal price;
    private String thumbnailUrl;
    private Boolean isPublished;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Additional fields for responses
    private Long totalEnrollments;
    private Long completions;
    private BigDecimal avgProgress;
    private Integer totalLessons;
    private List<LessonDTO> lessons;
    private Double rating;
    private Long reviewsCount;
}
