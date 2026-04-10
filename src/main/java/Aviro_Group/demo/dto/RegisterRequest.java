package Aviro_Group.demo.dto;

import jakarta.validation.constraints.*;

public class RegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "College email is required")
    @Email(message = "Invalid email format")
    private String collegeEmail;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;

    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian phone number")
    private String phone;

    @NotNull(message = "College ID is required")
    private Long collegeId;

    @NotBlank(message = "Role is required")
    @Pattern(regexp = "^(RIDER|DRIVER|BOTH)$", message = "Role must be RIDER, DRIVER or BOTH")
    private String role;

    // ─── Constructors ───
    public RegisterRequest() {}

    public RegisterRequest(String name, String collegeEmail, String password,
                           String phone, Long collegeId, String role) {
        this.name = name;
        this.collegeEmail = collegeEmail;
        this.password = password;
        this.phone = phone;
        this.collegeId = collegeId;
        this.role = role;
    }

    // ─── Getters ───
    public String getName()        { return name; }
    public String getCollegeEmail(){ return collegeEmail; }
    public String getPassword()    { return password; }
    public String getPhone()       { return phone; }
    public Long getCollegeId()     { return collegeId; }
    public String getRole()        { return role; }

    // ─── Setters ───
    public void setName(String name)               { this.name = name; }
    public void setCollegeEmail(String email)      { this.collegeEmail = email; }
    public void setPassword(String password)       { this.password = password; }
    public void setPhone(String phone)             { this.phone = phone; }
    public void setCollegeId(Long collegeId)       { this.collegeId = collegeId; }
    public void setRole(String role)               { this.role = role; }
}