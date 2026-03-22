package com.school.dto;

import com.school.entity.Lesson;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class LessonDTO {
    private Long id;
    private Long courseId;
    private String courseTitle;
    private String title;
    private String description;
    private String content;
    private Integer lessonOrder;
    private Integer durationMinutes;
    private String videoUrl;
    private Boolean isPublished;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Additional fields for responses
    private List<LessonResourceDTO> resources;
    private Integer resourcesCount;
    private Long submissionsCount;
    private Boolean isCompletedByUser;
    private Double averageScore;
}
