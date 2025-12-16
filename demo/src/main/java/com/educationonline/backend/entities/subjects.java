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
    private Long id_subject;
    @Column(name ="name", nullable = false, length = 100 )
    private String name_subject;

    @OneToMany(mappedBy = "subject")
    private List<teachers> teachers = new ArrayList<> ();

    

}
