package com.educationonline.backend.controllers;
import com.educationonline.backend.dtos.*;


import com.educationonline.backend.services.*;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;






@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin
public class AuthoController {

    // relate services with controller

    private final authoService authoService;
  



    public AuthoController(authoService authoService) {
        this.authoService = authoService;
   
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        
        try {
            LoginResponse response = authoService.login(
                request.getEmail(), request.getPassword() );
            return ResponseEntity.ok(response);
                
        } catch ( IllegalStateException e) {
            // different error responses based on exception message
            String errorMessage = e.getMessage();
            if (errorMessage.equals("user not found") || errorMessage.equals("invalid password")) {
                return ResponseEntity.status(401).body(createErrorResponse("UNAUTHORIZED", errorMessage));
                
            }else{
                if (errorMessage.equals("user account is enabled")) {
                    return ResponseEntity.status(403).body(createErrorResponse("Account disabled", errorMessage));
                    
                }else{
                    return ResponseEntity.badRequest().body(createErrorResponse("Bad Request", errorMessage));
                }

            }}
            catch (Exception e) {
                return ResponseEntity.status(500).body(createErrorResponse("SERVER_ERROR", "An unexpected error occurred"));
            }
        }

    private ErrorResponse createErrorResponse(String error , String message) {
        ErrorResponse errorResponse = new ErrorResponse(false, message, error, null);
        return errorResponse;
    }

    @PostMapping("/register/student")
    public ResponseEntity<?> registernewstudent(@Valid @RequestBody StudentRegisterRequest studentrqt) {
        try {

            // check if passwords are matching
            if (!studentrqt.getPassword().equals(studentrqt.getConfirmPassword())) {
                throw new IllegalStateException("Passwords don't match");
            }


            authoService.addNewStudent(studentrqt);
            return ResponseEntity.ok(
                new SuccessResponse<Void>(true, "Student registered successfully", null)
            );

          

           

            
        } catch (IllegalStateException e) {

            return ResponseEntity.badRequest().body(createErrorResponse("Bad Request", e.getMessage()));
        }

        
    }

    @PostMapping("/register/teacher")
     public ResponseEntity<?> registernewteacher(@Valid @RequestBody TeacherRegisterRequest teacher) {
        try {
           if (!teacher.getPassword().equals(teacher.getConfirmPassword())) {
                throw new IllegalStateException("Passwords don't match");
            }
            // call service method to add new teacher
            authoService.addNewTeacher(teacher);
             
            return ResponseEntity.ok(
                new SuccessResponse<Void>(true, "Teacher registered successfully", null)
            );

        } catch (IllegalStateException e) {
          
            return ResponseEntity.badRequest().body(createErrorResponse("Bad Request", e.getMessage()));
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Autho Controller is working!";
    }
    

    

}
