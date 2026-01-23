package com.educationonline.backend.entities;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Entity
@Table(name = "streams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
 
public class stream {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="id", nullable = false)
    private Long id;
    @Column(name ="name", nullable = false, length = 100 )
    private String namestream;
    
    
     @Enumerated(EnumType.STRING)
     @Column(name ="year", nullable = false )
    private streamYear streamYear;

    public enum streamYear {
         
        Y1("1AS"),
        Y2("2AS"),
        Y3("3AS");
    
         
      private final String value;

             streamYear (String value){
                this.value=value;
             }
              
             @JsonValue
             public String getValue(){
                return value;
             }

             
            @JsonCreator 
            public static streamYear fromValue(String value){
                for (streamYear y : values()){
                    if(y.value.equalsIgnoreCase(value)){
                        return y;
                    }
                }
                throw new IllegalArgumentException("Invalid stream for this year "+ value);
                

        }
    }
    

    @OneToMany(mappedBy = "stream")
    private List<students> students = new ArrayList<> ();


    @OneToMany(mappedBy = "stream")
      //list of substreams that have relation with specific stream
     private List<substream> substreams = new ArrayList<>();

    
    
     
    }
