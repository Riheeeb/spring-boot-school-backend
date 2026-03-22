package com.educationonline.backend.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class users {
  
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   // @Column(name ="id", nullable = false)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column( nullable = false, length = 150 , unique = true )
    private String name;

    @NotBlank
    @Email
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column( nullable = false, length = 50 )
    private AccountType accountType;

    @Column(name ="isEnabled", nullable = false )
    private boolean enabled = false;

    /*maybe it will be in separate class 
    public enum AccountType {
        STUDENT,
        TEACHER,
        ADMIN
    }*/

        // mappedBy means that teacher have FK of IDUSER
    @OneToOne(mappedBy="userT" , cascade = CascadeType.ALL)
    private teachers teacher;

    @OneToOne(mappedBy = "userS" , cascade = CascadeType.ALL)
    private students student;

    public boolean isEnabled() {
        return enabled;
    }
}
