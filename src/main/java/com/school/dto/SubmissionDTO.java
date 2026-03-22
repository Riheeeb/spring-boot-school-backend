package com.school.dto;

import com.school.entity.Submission;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SubmissionDTO {
    private Long id;
    private Long userId;
    private String userName;
    private Long lessonId;
    private String lessonTitle;
    private String submissionText;
    private String fileUrl;
    private Submission.SubmissionType submissionType;
    private BigDecimal score;
    private BigDecimal maxScore;
    private String feedback;
    private Submission.SubmissionStatus status;
    private LocalDateTime submittedAt;
    private LocalDateTime gradedAt;
    private Long gradedById;
    private String gradedByName;
    
    // Additional fields for responses
    private String courseTitle;
    private Integer scorePercentage;
    private Boolean isLate;
    private Boolean hasFeedback;
    private String gradeStatus;
}
