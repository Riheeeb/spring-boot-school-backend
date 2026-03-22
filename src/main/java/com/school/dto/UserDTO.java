package com.school.dto;

import com.school.entity.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDTO {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private User.UserRole role;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Additional fields for responses
    private String fullName;
    private Integer totalPoints;
    private Long badgesCount;
    private Long coursesEnrolled;
    private Long coursesCompleted;
}
