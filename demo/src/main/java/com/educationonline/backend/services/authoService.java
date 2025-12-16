package com.educationonline.backend.services;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.educationonline.backend.entities.*;
import com.educationonline.backend.entities.students.studentLevel;
import com.educationonline.backend.entities.users.AccountType;
import com.educationonline.backend.repositories.*;
import com.educationonline.backend.dtos.LoginResponse;




@Service
public class authoService {

    @Autowired
    private final usersRepository userRepo;
    @Autowired
    private final studentRepository studentRepo;
    @Autowired
    private final teachersRepository teacherRepo;

    private final jwtService  jwtService;
    

    
    public authoService(usersRepository userRepo,studentRepository studentRepo , teachersRepository teacherRepo, jwtService jwtService) {
        this.userRepo = userRepo;
        this.studentRepo = studentRepo;
        this.teacherRepo = teacherRepo;
        this.jwtService = jwtService;
    }
    // register new student
    public void addNewStudent(students student){
        if(userRepo.existsByEmail(student.getEmail())){
            throw new IllegalStateException("email already exists");
        }
        
        //Hashed password
        final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        users user = student.getUserS();
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);

        users save_user = new users();
        save_user.setName(save_user.getName());
        save_user.setEmail(save_user.getEmail());
        save_user.setPassword(hashedPassword);
        save_user.setAccountType(users.AccountType.STUDENT);

        //save_student have the info that will be saved in DB
        students save_student = new students();
        save_student.setUserS(save_user);
        save_student.setStudentLevel(student.getStudentLevel());
        if (save_student.getStudentLevel() == studentLevel.MIDDLE_SCHOOL) {
            save_student.setYearMiddleSchool(student.getYearMiddleSchool());
            save_student.setYearHighSchool(null);
            save_student.setStream(null);
            save_student.setSubstream(null);
        }else {
            save_student.setYearHighSchool(student.getYearHighSchool());
            save_student.setYearMiddleSchool(null);
        }
        save_student.setStream(student.getStream());

        // substream will be set to null if the student is'not in tech-math stream
        save_student.setSubstream(student.getSubstream());
        if (save_student.getStream() != null && save_student.getStream().getName_stream()
            .equals("Tech-Math")) {
            save_student.setSubstream(student.getSubstream());
        } else {
            save_student.setSubstream(null);
        }

        
        studentRepo.save(save_student);
        


        

    }

    // register new teacher
    public void addNewTeacher(teachers teacher){
        if(userRepo.existsByEmail(teacher.getEmail())){
            throw new IllegalStateException("email already exists");
        }
        
        //Hashed password
        final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        users user = teacher.getUserT();
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);

        users save_user = new users();
        save_user.setName(save_user.getName());
        save_user.setEmail(save_user.getEmail());
        save_user.setPassword(hashedPassword);
        save_user.setAccountType(users.AccountType.TEACHER);

        teachers save_teacher = new teachers();
        save_teacher.setUserT(save_user);
        save_teacher.setSubject(teacher.getSubject());
        

        teacherRepo.save(save_teacher); 

    }


// LOGIN function for users

public LoginResponse login(String email, String password){
    try {
        users user = userRepo.findByEmail(email);
        
        if (user == null) {
            throw new IllegalStateException("User not found");
        }
        final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalStateException("Invalid password");
        }

        if (!user.isEnabled()) {
            throw new IllegalStateException("User account is not enabled");
        }
       
        //if user exist create JWT token
        String token = jwtService.generatToken(user);

        AccountType Type = user.getAccountType();   

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setTokenType("Bearer");
        response.setUserId(user.getId_user());
        response.setEmail(user.getEmail());
        response.setName(user.getName());
        response.setAccountType(Type.toString());

        if(Type == AccountType.STUDENT){
            students student = studentRepo.findByUserSId(user.getId_user());
            if (student != null) {
                LoginResponse.studentInfo studentInfo = new LoginResponse.studentInfo();
                studentInfo.setStudentLevel(student.getStudentLevel().toString());
                studentInfo.setYearMiddleSchool(student.getYearMiddleSchool().toString());
                studentInfo.setYearHighSchool(student.getYearHighSchool().toString());
                if (student.getStream() != null) {
                    studentInfo.setStream(student.getStream().getNameStream());
                }

                if (student.getSubstream() != null) {
                    studentInfo.setSubstream(student.getSubstream().getNameSubstream());
                }
                response.setStudent(studentInfo);
                response.setRedirectUrl("/student/dashboard");
            }
        } else if(Type == AccountType.TEACHER){
            teachers teacher = teacherRepo.findByUserTID(user.getId_user());
            if (teacher != null) {
                LoginResponse.teacherInfo teacherInfo = new LoginResponse.teacherInfo(
                    teacher.getSubject().getName_subject()
                );
                response.setTeacher(teacherInfo);
                response.setRedirectUrl("/teacher/dashboard");
            }
        }
        return response;
    } catch (IllegalStateException e) {
        throw e;
    } catch (Exception e) {
        throw new IllegalStateException("An error occurred during login" + e.getMessage());
    }
}
}
       



    



    
     



