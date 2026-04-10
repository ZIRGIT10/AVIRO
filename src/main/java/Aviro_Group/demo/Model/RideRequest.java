package Aviro_Group.demo.Model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ride_requests")
public class RideRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ride_id", nullable = false)
    private Ride ride;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rider_id", nullable = false)
    private User rider;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RequestStatus status = RequestStatus.PENDING;

    @Column(name = "requested_at")
    private LocalDateTime requestedAt = LocalDateTime.now();

    public enum RequestStatus {
        PENDING, ACCEPTED, REJECTED, CANCELLED
    }

    // ─── Constructors ───
    public RideRequest() {}

    // ─── Getters ───
    public Long getId()                  { return id; }
    public Ride getRide()                { return ride; }
    public User getRider()               { return rider; }
    public RequestStatus getStatus()     { return status; }
    public LocalDateTime getRequestedAt(){ return requestedAt; }

    // ─── Setters ───
    public void setId(Long id)                      { this.id = id; }
    public void setRide(Ride ride)                  { this.ride = ride; }
    public void setRider(User rider)                { this.rider = rider; }
    public void setStatus(RequestStatus status)     { this.status = status; }
    public void setRequestedAt(LocalDateTime time)  { this.requestedAt = time; }
}