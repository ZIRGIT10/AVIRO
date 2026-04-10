package Aviro_Group.demo.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleType type;

    @Column(name = "registration_number", nullable = false, unique = true)
    private String registrationNumber;

    @Column(nullable = false)
    private String model;

    @Column(name = "seats_available", nullable = false)
    private Integer seatsAvailable;

    @Column(name = "is_verified", nullable = false)
    private Boolean isVerified = false;

    public enum VehicleType {
        BIKE, CAR
    }

    // ─── Constructors ───
    public Vehicle() {}

    // ─── Getters ───
    public Long getId()                    { return id; }
    public User getUser()                  { return user; }
    public VehicleType getType()           { return type; }
    public String getRegistrationNumber()  { return registrationNumber; }
    public String getModel()               { return model; }
    public Integer getSeatsAvailable()     { return seatsAvailable; }
    public Boolean getIsVerified()         { return isVerified; }

    // ─── Setters ───
    public void setId(Long id)                              { this.id = id; }
    public void setUser(User user)                          { this.user = user; }
    public void setType(VehicleType type)                   { this.type = type; }
    public void setRegistrationNumber(String regNumber)     { this.registrationNumber = regNumber; }
    public void setModel(String model)                      { this.model = model; }
    public void setSeatsAvailable(Integer seats)            { this.seatsAvailable = seats; }
    public void setIsVerified(Boolean isVerified)           { this.isVerified = isVerified; }
}