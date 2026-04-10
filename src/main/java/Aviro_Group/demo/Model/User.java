package Aviro_Group.demo.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "college_email", nullable = false, unique = true)
    private String collegeEmail;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private String phone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "college_id", nullable = false)
    private College college;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private Double rating = 0.0;

    @Column(name = "is_verified", nullable = false)
    private Boolean isVerified = false;

    public enum Role {
        RIDER, DRIVER, BOTH
    }

    // ─── Constructors ───
    public User() {}

    public User(Long id, String name, String collegeEmail, String passwordHash,
                String phone, College college, Role role,
                Double rating, Boolean isVerified) {
        this.id = id;
        this.name = name;
        this.collegeEmail = collegeEmail;
        this.passwordHash = passwordHash;
        this.phone = phone;
        this.college = college;
        this.role = role;
        this.rating = rating;
        this.isVerified = isVerified;
    }

    // ─── Getters ───
    public Long getId()                  { return id; }
    public String getName()              { return name; }
    public String getCollegeEmail()      { return collegeEmail; }
    public String getPasswordHash()      { return passwordHash; }
    public String getPhone()             { return phone; }
    public College getCollege()          { return college; }
    public Role getRole()                { return role; }
    public Double getRating()            { return rating; }
    public Boolean getIsVerified()       { return isVerified; }

    // ─── Setters ───
    public void setId(Long id)                      { this.id = id; }
    public void setName(String name)                { this.name = name; }
    public void setCollegeEmail(String collegeEmail){ this.collegeEmail = collegeEmail; }
    public void setPasswordHash(String passwordHash){ this.passwordHash = passwordHash; }
    public void setPhone(String phone)              { this.phone = phone; }
    public void setCollege(College college)         { this.college = college; }
    public void setRole(Role role)                  { this.role = role; }
    public void setRating(Double rating)            { this.rating = rating; }
    public void setIsVerified(Boolean isVerified)   { this.isVerified = isVerified; }

    // ─── Builder ───
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String name;
        private String collegeEmail;
        private String passwordHash;
        private String phone;
        private College college;
        private Role role;
        private Double rating = 0.0;
        private Boolean isVerified = false;

        public Builder id(Long id)                        { this.id = id; return this; }
        public Builder name(String name)                  { this.name = name; return this; }
        public Builder collegeEmail(String collegeEmail)  { this.collegeEmail = collegeEmail; return this; }
        public Builder passwordHash(String passwordHash)  { this.passwordHash = passwordHash; return this; }
        public Builder phone(String phone)                { this.phone = phone; return this; }
        public Builder college(College college)           { this.college = college; return this; }
        public Builder role(Role role)                    { this.role = role; return this; }
        public Builder rating(Double rating)              { this.rating = rating; return this; }
        public Builder isVerified(Boolean isVerified)     { this.isVerified = isVerified; return this; }

        public User build() {
            return new User(id, name, collegeEmail, passwordHash,
                    phone, college, role, rating, isVerified);
        }
    }
}