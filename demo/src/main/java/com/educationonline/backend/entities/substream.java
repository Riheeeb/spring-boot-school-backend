package com.educationonline.backend.entities;



import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Entity
@Table(name = "sub_stream")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class substream {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     @Column(name = "id", nullable = false)
     private long id ;
     
     @Column(name = "name_sub_stream",nullable = false , length = 45 )
     private String namesubstream;

     //join FK from stream table(MANY TO MANY RELATION)
     @ManyToOne(optional = false)
       @JoinColumn(name = "id_stream", nullable = false)
     private stream stream;

     @OneToMany(mappedBy = "substream")
     private List<students> students = new ArrayList<> ();

     public String getNameSubstream() {
        return namesubstream;
     }

    




}
