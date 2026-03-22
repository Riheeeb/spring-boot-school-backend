package com.school.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "lesson_resources")
@Data
@EqualsAndHashCode(callSuper = false)
@EntityListeners(AuditingEntityListener.class)
public class LessonResource {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lesson_id", nullable = false, foreignKey = @ForeignKey(name = "fk_resource_lesson"))
    private Lesson lesson;
    
    @NotBlank
    @Size(max = 200, message = "Resource name must not exceed 200 characters")
    @Column(name = "resource_name", nullable = false, length = 200)
    private String resourceName;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "resource_type", nullable = false)
    private ResourceType resourceType;
    
    @NotBlank
    @Size(max = 500, message = "Resource URL must not exceed 500 characters")
    @Column(name = "resource_url", nullable = false, length = 500)
    private String resourceUrl;
    
    @Column(name = "file_size")
    private Long fileSize;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "is_required", nullable = false)
    private Boolean isRequired = false;
    
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    public enum ResourceType {
        PDF, VIDEO, AUDIO, IMAGE, LINK, DOCUMENT
    }
}
