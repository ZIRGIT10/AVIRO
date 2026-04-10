package Aviro_Group.demo.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class CreateRideRequest {

    @NotBlank(message = "Origin is required")
    private String origin;

    @NotBlank(message = "Destination is required")
    private String destination;

    @NotNull(message = "Departure time is required")
    private LocalDateTime departureTime;

    @NotNull(message = "Available seats is required")
    @Min(value = 1, message = "At least 1 seat required")
    @Max(value = 6, message = "Maximum 6 seats allowed")
    private Integer availableSeats;

    @NotNull(message = "Price per seat is required")
    @Min(value = 0, message = "Price cannot be negative")
    private Double pricePerSeat;

    @NotNull(message = "Vehicle ID is required")
    private Long vehicleId;

    // ─── Constructors ───
    public CreateRideRequest() {}

    public CreateRideRequest(String origin, String destination,
                             Double originLat, Double originLng,
                             Double destLat, Double destLng,
                             LocalDateTime departureTime,
                             Integer availableSeats, Double pricePerSeat,
                             Long vehicleId) {
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.availableSeats = availableSeats;
        this.pricePerSeat = pricePerSeat;
        this.vehicleId = vehicleId;
    }

    // ─── Getters ───
    public String getOrigin()              { return origin; }
    public String getDestination()         { return destination; }
    public LocalDateTime getDepartureTime(){ return departureTime; }
    public Integer getAvailableSeats()     { return availableSeats; }
    public Double getPricePerSeat()        { return pricePerSeat; }
    public Long getVehicleId()             { return vehicleId; }

    // ─── Setters ───
    public void setOrigin(String origin)                    { this.origin = origin; }
    public void setDestination(String destination)          { this.destination = destination; }
    public void setDepartureTime(LocalDateTime departureTime){ this.departureTime = departureTime; }
    public void setAvailableSeats(Integer availableSeats)   { this.availableSeats = availableSeats; }
    public void setPricePerSeat(Double pricePerSeat)        { this.pricePerSeat = pricePerSeat; }
    public void setVehicleId(Long vehicleId)                { this.vehicleId = vehicleId; }
}