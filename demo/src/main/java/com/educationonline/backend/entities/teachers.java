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
    @Column(name ="id", nullable = false)
    private Long id;
    @Column(name ="name", nullable = false, length = 100 )
    private String name;
    @Column(name ="email", nullable = false, length = 100, unique = true )
    private String email;
    @Column(name ="password", nullable = false, length = 255 )
    private String password;

    //MANY teachers one subject
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_subject", nullable = false) //just one subject
    private subjects subject;

    @OneToOne
    @JoinColumn(name = "id_user" , nullable = false)
    private users userT; // this is ownership side

}
