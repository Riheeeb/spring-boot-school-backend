package com.school.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "points")
@Data
@EqualsAndHashCode(callSuper = false)
@EntityListeners(AuditingEntityListener.class)
public class Points {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_points_user"))
    private User user;
    
    @Column(name = "points_earned", nullable = false)
    private Integer pointsEarned = 0;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "points_type", nullable = false)
    private PointsType pointsType;
    
    @Column(name = "source_id")
    private Long sourceId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "source_type")
    private SourceType sourceType;
    
    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;
    
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public enum PointsType {
        COURSE_COMPLETION, LESSON_COMPLETION, SUBMISSION, BADGE_EARNED, BONUS, PENALTY
    }
    
    public enum SourceType {
        COURSE, LESSON, BADGE, SUBMISSION, MANUAL
    }
}
