package Aviro_Group.demo.dto;

import jakarta.validation.constraints.*;

public class AddVehicleRequest {

    @NotBlank(message = "Vehicle type is required")
    @Pattern(regexp = "^(BIKE|CAR)$", message = "Type must be BIKE or CAR")
    private String type;

    @NotBlank(message = "Registration number is required")
    private String registrationNumber;

    @NotBlank(message = "Model is required")
    private String model;

    @NotNull(message = "Seats available is required")
    @Min(value = 1, message = "At least 1 seat required")
    @Max(value = 7, message = "Maximum 7 seats allowed")
    private Integer seatsAvailable;

    // ─── Constructors ───
    public AddVehicleRequest() {}

    public AddVehicleRequest(String type, String registrationNumber,
                             String model, Integer seatsAvailable) {
        this.type = type;
        this.registrationNumber = registrationNumber;
        this.model = model;
        this.seatsAvailable = seatsAvailable;
    }

    // ─── Getters ───
    public String getType()                  { return type; }
    public String getRegistrationNumber()    { return registrationNumber; }
    public String getModel()                 { return model; }
    public Integer getSeatsAvailable()       { return seatsAvailable; }

    // ─── Setters ───
    public void setType(String type)                            { this.type = type; }
    public void setRegistrationNumber(String registrationNumber){ this.registrationNumber = registrationNumber; }
    public void setModel(String model)                          { this.model = model; }
    public void setSeatsAvailable(Integer seatsAvailable)       { this.seatsAvailable = seatsAvailable; }
}