package com.educationonline.backend.entities;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Entity
@Table(name = "teachers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class teachers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_teacher;
    @Column(name ="name", nullable = false, length = 100 )
    private String name;
    @Column(name ="email", nullable = false, length = 100, unique = true )
    private String email;
    @Column(name ="password", nullable = false, length = 255 )
    private String password;

    //MANY teachers one subject
    @ManyToOne
    @JoinColumn(name = "idSubject") //just one subject
    private subjects subject;
    
    @OneToOne
    @JoinColumn(name = "idUser")
    private users userT;

}
