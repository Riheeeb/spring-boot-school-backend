package com.educationonline.backend.dtos;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class StudentRegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;
    @NotBlank(message = "Confirm Password is required")
    private String confirmPassword;
    @NotBlank(message = "Account type is required")
    private String accountType;
    
    @NotBlank(message = "Student level is required")
    private String studentLevel;
    @NotBlank(message = "Student year is required")
    private String studentYear;
    private Long streamId;
    private Long substreamId;

    public StudentRegisterRequest() {
    }
    public StudentRegisterRequest(String name, String email, String password, String confirmPassword,
            String accountType,String studentLevel ,String studentYear, Long streamId, Long substreamId) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.accountType = accountType;
        
        this.studentLevel = studentLevel;
        this.studentYear = studentYear;
        this.streamId = streamId;
        this.substreamId = substreamId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getConfirmPassword() {
        return confirmPassword;
    }
    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
    public String getAccountType() {
        return accountType;
    }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
    public String getStudentYear() {
        return studentYear;
    }
    public void setStudentYear(String studentYear) {
        this.studentYear = studentYear;
    }
    public String getStudentLevel() {
        return studentLevel;
    }
    public void setStudentLevel(String studentLevel) {
        this.studentLevel = studentLevel;
    }
    public Long getStreamId() {
        return streamId;
    }
    public void setStreamId(Long streamId) {
        this.streamId = streamId;
    }
    public Long getSubstreamId() {
        return substreamId;
    }
    public void setSubstreamId(Long substreamId) {
        this.substreamId = substreamId;
    }

    

   
    

}
