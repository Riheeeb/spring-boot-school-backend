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
    public static final stream TECH_MATH = null;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_stream;
    @Column(name ="name", nullable = false, length = 100 )
    private String name_stream;
    
    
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
    

    @ManyToMany
    @JoinTable(
        name = "stream_sbstream",
        joinColumns = @JoinColumn(name="id_stream"),
        inverseJoinColumns = @JoinColumn(name = "idsub_stream")
     )
      //list of substreams that have relation with specific stream
     private List<substream> substreams;

     public long getIdStream(){
        return id_stream;
     }
    public void setIdStream(long id_stream){
        this.id_stream = id_stream ;
    }
    public String getNameStream(){
        return name_stream;
    }
     public void setStreamYear(streamYear streamYear) {
        this.streamYear = streamYear;
    }
    public List<substream> getSubstreams() {
        return substreams;
    }
    public void setSubstreams(List<substream> substreams) {
        this.substreams = substreams;
    }
     public void setNameStream (String name_stream){
        this.name_stream = name_stream;
     }



     @OneToMany(mappedBy = "stream")
     private List<students> students= new ArrayList<> ();

    


    
     
    }
