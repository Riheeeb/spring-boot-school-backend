package com.school.dto;

import com.school.entity.LessonResource;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LessonResourceDTO {
    private Long id;
    private Long lessonId;
    private String lessonTitle;
    private String resourceName;
    private LessonResource.ResourceType resourceType;
    private String resourceUrl;
    private Long fileSize;
    private String description;
    private Boolean isRequired;
    private LocalDateTime createdAt;
    
    // Additional fields for responses
    private String resourceTypeDisplay;
    private String formattedFileSize;
    private String fileExtension;
    private Boolean isAccessible;
    private String downloadUrl;
}
