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
     private long id ;
     
     @Column(name = "name_sub_stream",nullable = false , length = 45 )
     private String name_subStream;

     //join FK from stream table(MANY TO MANY RELATION)
     @ManyToMany(mappedBy = "substreams")
     private List<stream> streams = new ArrayList<> ();

     @OneToMany(mappedBy = "substream")
     private List<students> students = new ArrayList<> ();

     public String getNameSubstream() {
        return name_subStream;
     }

    




}
