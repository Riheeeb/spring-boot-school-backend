package com.educationonline.backend.services;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.educationonline.backend.entities.*;
import com.educationonline.backend.entities.students.studentLevel;
import com.educationonline.backend.entities.users.AccountType;
import com.educationonline.backend.repositories.*;
import com.educationonline.backend.dtos.LoginResponse;
import com.educationonline.backend.dtos.StudentRegisterRequest;
import com.educationonline.backend.dtos.TeacherRegisterRequest;





@Service
public class authoService {

    @Autowired
    private final usersRepository userRepo;
    @Autowired
    private final studentRepository studentRepo;
    @Autowired
    private final teachersRepository teacherRepo;
    @Autowired
    private final sbjectsRepository subjectRepo;
    @Autowired
    private final streamRepository streamRepo;
    @Autowired
    private final substreamRepository substreamRepo;

    private final JwtService  jwtService;
    



    public authoService(usersRepository userRepo,studentRepository studentRepo , teachersRepository teacherRepo, sbjectsRepository subjectRepo, substreamRepository substreamRepo, streamRepository streamRepo,JwtService jwtService) {
        this.userRepo = userRepo;
        this.studentRepo = studentRepo;
        this.teacherRepo = teacherRepo;
        this.subjectRepo = subjectRepo;
        this.streamRepo = streamRepo;
        this.substreamRepo = substreamRepo;

        this.jwtService = jwtService;

    }
    // register new student
    public void addNewStudent(StudentRegisterRequest student){
        if(userRepo.existsByEmail(student.getEmail())){
            throw new IllegalStateException("email already exists");
        }
        
        //Hashed password

       
        final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String hashedPassword = passwordEncoder.encode(student.getPassword());

        users user = new users();
        user.setName(student.getName());
        user.setEmail(student.getEmail());
        user.setPassword(hashedPassword);
        user.setAccountType(users.AccountType.STUDENT);
        users save_user = userRepo.save(user);

        //save_student have the info that will be saved in DB
        students save_student = new students();
        save_student.setUserS(save_user);
        save_student.setStudentLevel(studentLevel.valueOf(student.getStudentLevel()));
        if (save_student.getStudentLevel() == studentLevel.MIDDLE_SCHOOL) {
            save_student.setYearMiddleSchool(students.yearMiddleSchool.fromValue(student.getStudentYear()));
            save_student.setYearHighSchool(null);
            save_student.setStream(null);
            save_student.setSubstream(null);
        }else {
            save_student.setYearHighSchool(students.yearHighSchool.fromValue(student.getStudentYear()));
            save_student.setYearMiddleSchool(null);
        
            stream stream = streamRepo.findById(student.getStreamId())
            .orElseThrow(() -> new RuntimeException("Stream not found"));
        save_student.setStream(stream);

        // substream will be set to null if the student is'not in tech-math stream
       
        if (student.getStreamId() != null && student.getSubstreamId() != null ){
            substream substream = substreamRepo.findById(student.getSubstreamId()).orElseThrow(() -> new IllegalStateException("Substream not found"));
            if (!substream.getStream().getNamestream().equalsIgnoreCase("tech-math")) {
                throw new IllegalStateException("Substream can only be assigned for Tech-Math stream");
            }

            save_student.setSubstream(substream);
        } else {
            save_student.setSubstream(null);
        


        }
        
    }
    studentRepo.save(save_student);
    }

    // register new teacher
    public void addNewTeacher(TeacherRegisterRequest teacher){
        if(userRepo.existsByEmail(teacher.getEmail())){
            throw new IllegalStateException("email already exists");
        }
        
        //Hashed password
        final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String hashedPassword = passwordEncoder.encode(teacher.getPassword());

        users user = new users();
        user.setName(teacher.getName());
        user.setEmail(teacher.getEmail());
        user.setPassword(hashedPassword);
        user.setAccountType(users.AccountType.TEACHER);

        users save_user = userRepo.save(user);
         subjects subject = subjectRepo.findById(teacher.getTeacherSubjectId())
        .orElseThrow(() -> new RuntimeException("Subject not found"));

        teachers save_teacher = new teachers();
        save_teacher.setUserT(save_user);
        save_teacher.setSubject(subject);

        

       
        
        
        
        

        
        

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
            throw new IllegalArgumentException("Invalid password");
        }

        if (!user.isEnabled()) {
            throw new IllegalStateException("User account is not enabled");
        }
       
        //if user exist create JWT token
        String token = jwtService.generateToken(user);

        AccountType Type = user.getAccountType();   

        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setTokenType("Bearer");
        response.setUserId(user.getId());
        response.setEmail(user.getEmail());
        response.setName(user.getName());
        response.setAccountType(Type.toString());

        if(Type == AccountType.STUDENT){
            students student = studentRepo.findByUserSId(user.getId());
            if (student != null) {
                LoginResponse.studentInfo studentInfo = new LoginResponse.studentInfo();
                studentInfo.setStudentLevel(student.getStudentLevel().toString());
                studentInfo.setYearMiddleSchool(student.getYearMiddleSchool().toString());
                studentInfo.setYearHighSchool(student.getYearHighSchool().toString());
                if (student.getStream() != null) {
                    studentInfo.setStream(student.getStream().getNamestream());
                }

                if (student.getSubstream() != null) {
                    studentInfo.setSubstream(student.getSubstream().getNameSubstream());
                }
                response.setStudent(studentInfo);
                response.setRedirectUrl("/student/dashboard");
            }
        } else if(Type == AccountType.TEACHER){
            teachers teacher = teacherRepo.findByUserTId(user.getId());
            if (teacher != null) {
                LoginResponse.teacherInfo teacherInfo = new LoginResponse.teacherInfo(
                    teacher.getSubject().getNameSubject()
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
       



    



    
     



