package Aviro_Group.demo.dto;

import jakarta.validation.constraints.*;

public class LoginRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String collegeEmail;

    @NotBlank(message = "Password is required")
    private String password;

    // ─── Constructors ───
    public LoginRequest() {}

    public LoginRequest(String collegeEmail, String password) {
        this.collegeEmail = collegeEmail;
        this.password = password;
    }

    // ─── Getters ───
    public String getCollegeEmail() { return collegeEmail; }
    public String getPassword()     { return password; }

    // ─── Setters ───
    public void setCollegeEmail(String collegeEmail) { this.collegeEmail = collegeEmail; }
    public void setPassword(String password)         { this.password = password; }
}