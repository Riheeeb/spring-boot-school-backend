package com.school.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "submission")
@Data
@EqualsAndHashCode(callSuper = false)
@EntityListeners(AuditingEntityListener.class)
public class Submission {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_submission_user"))
    private User user;
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id", nullable = false, foreignKey = @ForeignKey(name = "fk_submission_lesson"))
    private Lesson lesson;
    
    @Column(columnDefinition = "LONGTEXT")
    private String submissionText;
    
    @Size(max = 500, message = "File URL must not exceed 500 characters")
    @Column(name = "file_url", length = 500)
    private String fileUrl;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "submission_type", nullable = false)
    private SubmissionType submissionType;
    
    @Column(precision = 5, scale = 2)
    private BigDecimal score;
    
    @Column(name = "max_score", precision = 5, scale = 2)
    private BigDecimal maxScore;
    
    @Column(columnDefinition = "TEXT")
    private String feedback;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubmissionStatus status = SubmissionStatus.SUBMITTED;
    
    @CreatedDate
    @Column(name = "submitted_at", nullable = false, updatable = false)
    private LocalDateTime submittedAt;
    
    @Column(name = "graded_at")
    private LocalDateTime gradedAt;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "graded_by", foreignKey = @ForeignKey(name = "fk_submission_grader"))
    private User gradedBy;
    
    public enum SubmissionType {
        TEXT, FILE, QUIZ, PROJECT
    }
    
    public enum SubmissionStatus {
        SUBMITTED, GRADED, REVIEW_PENDING, RETURNED
    }
}
