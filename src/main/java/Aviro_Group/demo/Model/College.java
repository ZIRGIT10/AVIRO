package Aviro_Group.demo.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "colleges")
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "email_domain", nullable = false, unique = true)
    private String emailDomain;

    @Column(nullable = false)
    private String city;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    // ─── Constructors ───
    public College() {}

    public College(Long id, String name, String emailDomain,
                   String city, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.emailDomain = emailDomain;
        this.city = city;
        this.isActive = isActive;
    }

    // ─── Getters ───
    public Long getId()           { return id; }
    public String getName()       { return name; }
    public String getEmailDomain(){ return emailDomain; }
    public String getCity()       { return city; }
    public Boolean getIsActive()  { return isActive; }

    // ─── Setters ───
    public void setId(Long id)                  { this.id = id; }
    public void setName(String name)            { this.name = name; }
    public void setEmailDomain(String domain)   { this.emailDomain = domain; }
    public void setCity(String city)            { this.city = city; }
    public void setIsActive(Boolean isActive)   { this.isActive = isActive; }

    // ─── Builder ───
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String name;
        private String emailDomain;
        private String city;
        private Boolean isActive = true;

        public Builder id(Long id)                  { this.id = id; return this; }
        public Builder name(String name)            { this.name = name; return this; }
        public Builder emailDomain(String domain)   { this.emailDomain = domain; return this; }
        public Builder city(String city)            { this.city = city; return this; }
        public Builder isActive(Boolean isActive)   { this.isActive = isActive; return this; }

        public College build() {
            return new College(id, name, emailDomain, city, isActive);
        }
    }
}