package com.educationonline.backend.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class users {
  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="id", nullable = false)
    private Long id;
    @Column(name ="name", nullable = false, length = 100 )
    private String name;
    @Column(name ="email", nullable = false, length = 100, unique = true )
    private String email;
    @Column(name ="password", nullable = false, length = 255 )
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name ="accountType", nullable = false, length = 50 )
    private AccountType accountType;

    @Column(name ="isEnabled", nullable = false )
    private boolean enabled = false;

    public enum AccountType {
        STUDENT,
        TEACHER,
        ADMIN
        }

        // mappedBy means that teacher have FK of IDUSER
    @OneToOne(mappedBy="userT")
    private teachers teacher;

    @OneToOne(mappedBy = "userS")
    private students student;

    public boolean isEnabled() {
        return enabled;
    }
}
