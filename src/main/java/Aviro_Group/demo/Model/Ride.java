package Aviro_Group.demo.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private User driver;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(nullable = false)
    private String origin;

    @Column(nullable = false)
    private String destination;

    @Column(name = "departure_time", nullable = false)
    private LocalDateTime departureTime;

    @Column(name = "available_seats", nullable = false)
    private Integer availableSeats;

    @Column(name = "price_per_seat", nullable = false)
    private Double pricePerSeat;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RideStatus status = RideStatus.SCHEDULED;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum RideStatus {
        SCHEDULED, ACTIVE, COMPLETED, CANCELLED
    }

    // ─── Constructors ───
    public Ride() {}

    // ─── Getters ───
    public Long getId()                  { return id; }
    public User getDriver()              { return driver; }
    public Vehicle getVehicle()          { return vehicle; }
    public String getOrigin()            { return origin; }
    public String getDestination()       { return destination; }
    public LocalDateTime getDepartureTime()  { return departureTime; }
    public Integer getAvailableSeats()   { return availableSeats; }
    public Double getPricePerSeat()      { return pricePerSeat; }
    public RideStatus getStatus()        { return status; }
    public LocalDateTime getCreatedAt()  { return createdAt; }

    // ─── Setters ───
    public void setId(Long id)                          { this.id = id; }
    public void setDriver(User driver)                  { this.driver = driver; }
    public void setVehicle(Vehicle vehicle)             { this.vehicle = vehicle; }
    public void setOrigin(String origin)                { this.origin = origin; }
    public void setDestination(String destination)      { this.destination = destination; }
    public void setDepartureTime(LocalDateTime time)    { this.departureTime = time; }
    public void setAvailableSeats(Integer seats)        { this.availableSeats = seats; }
    public void setPricePerSeat(Double price)           { this.pricePerSeat = price; }
    public void setStatus(RideStatus status)            { this.status = status; }
    public void setCreatedAt(LocalDateTime createdAt)   { this.createdAt = createdAt; }
}