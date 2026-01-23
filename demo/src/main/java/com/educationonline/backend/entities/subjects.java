package com.educationonline.backend.entities;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Entity
@Table(name = "subjects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class subjects {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="id", nullable = false)
    private Long id;
    @Column( nullable = false, length = 100 , unique = true )
    private String namesubject;

    @OneToMany(mappedBy = "subject")
    private List<teachers> teachers = new ArrayList<> ();

    public String getNameSubject() {
        return namesubject;
    }
    

}
