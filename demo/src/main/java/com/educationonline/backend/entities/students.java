package com.educationonline.backend.entities;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.*;
@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class students {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_student;
    @Column(name ="student_level", nullable = false, length = 100 )
    private String name;
    @Column(name ="email", nullable = false, length = 100, unique = true )
    private String email;
    @Column(name ="password", nullable = false, length = 255 )
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name ="studentLevel", nullable = false )
    private studentLevel studentLevel;

    public enum studentLevel {
        MIDDLE_SCHOOL,
        HIGH_SCHOOL,
        }

        @Enumerated(EnumType.STRING)
        @Column(name ="year_m", nullable = false )
        private yearMiddleSchool yearMiddleSchool;

    public enum yearMiddleSchool {
         // Y1_AM,Y2_AM ... those are ENUM VALUES
        Y1_AM("1AM"),
        Y2_AM("2AM"),
        Y3_AM("3AM"),
        Y4_AM("4AM");
         //value contain the value exist in database
        private final String value;
             yearMiddleSchool (String value){
                this.value=value;
             }
               // API return java value to json as it was in the datebase (return 1AM NOT Y1_AM - Y1_AM.getValue="1AM") 
             @JsonValue
             public String getValue(){
                return value;
             }

             //from JSON TO ENUM, JPA transform the value that exist in DB to ENUM value 
            @JsonCreator 
            public static yearMiddleSchool fromValue(String value){
                for (yearMiddleSchool y : values()){
                    if(y.value.equalsIgnoreCase(value)){
                        return y;
                    }
                }
                throw new IllegalArgumentException("Invalid year middle school"+ value);
            }

        }
         @Enumerated(EnumType.STRING)
        @Column(name ="year_s", nullable = false )
        private yearHighSchool yearHighSchool;

    public enum yearHighSchool {
         
        Y1_AS("1AS"),
        Y2_AS("2AS"),
        Y3_AS("3AS");
    
         
      private final String value;

             yearHighSchool (String value){
                this.value=value;
             }
              
             @JsonValue
             public String getValue(){
                return value;
             }

             
            @JsonCreator 
            public static yearHighSchool fromValue(String value){
                for (yearHighSchool y : values()){
                    if(y.value.equalsIgnoreCase(value)){
                        return y;
                    }
                }
                throw new IllegalArgumentException("Invalid year high school"+ value);
            }

        }

        @ManyToOne
        @JoinColumn(name = "idStream")
        private stream stream;

        

        @ManyToOne
        @JoinColumn(name = "idSubStream")
        private substream substream;

        @OneToOne
        @JoinColumn(name = "id_user_stud")
        private users userS;

}
