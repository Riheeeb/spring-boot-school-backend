package com.educationonline.backend.dtos;

public class StudentRegisterRequest {

    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private String accountType;
    private String studentYear;
    private String studentLevel;
    private String stream;
    private String substream;

    public StudentRegisterRequest() {
    }
    public StudentRegisterRequest(String name, String email, String password, String confirmPassword,
            String accountType, String studentYear, String studentLevel, String stream, String substream) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.accountType = accountType;
        this.studentYear = studentYear;
        this.studentLevel = studentLevel;
        this.stream = stream;
        this.substream = substream;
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
    public String getStream() {
        return stream;
    }
    public void setStream(String stream) {
        this.stream = stream;
    }
    public String getSubstream() {
        return substream;
    }
    public void setSubstream(String substream) {
        this.substream = substream;
    }

    

   
    

}
