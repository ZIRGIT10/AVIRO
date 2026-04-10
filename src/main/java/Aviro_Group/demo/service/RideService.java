package Aviro_Group.demo.service;

import Aviro_Group.demo.Model.Ride;
import Aviro_Group.demo.Model.User;
import Aviro_Group.demo.Model.Vehicle;
import Aviro_Group.demo.dto.CreateRideRequest;
import Aviro_Group.demo.repository.RideRepository;
import Aviro_Group.demo.repository.UserRepository;
import Aviro_Group.demo.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    // ─────────────────────────────────────────
    // CREATE RIDE
    // ─────────────────────────────────────────
    public Map<String, Object> createRide(CreateRideRequest request, String driverEmail) {

        // Get driver
        User driver = userRepository.findByCollegeEmail(driverEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check role
        if (driver.getRole() == User.Role.RIDER) {
            throw new RuntimeException("Only DRIVER or BOTH role can create rides");
        }

        // Get vehicle
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        // Check vehicle belongs to driver
        if (!vehicle.getUser().getId().equals(driver.getId())) {
            throw new RuntimeException("This vehicle does not belong to you");
        }

        // Check departure time is in future
        if (request.getDepartureTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Departure time must be in the future");
        }

        // Build and save ride
        Ride ride = new Ride();
        ride.setDriver(driver);
        ride.setVehicle(vehicle);
        ride.setOrigin(request.getOrigin());
        ride.setDestination(request.getDestination());
        ride.setDepartureTime(request.getDepartureTime());
        ride.setAvailableSeats(request.getAvailableSeats());
        ride.setPricePerSeat(request.getPricePerSeat());
        ride.setStatus(Ride.RideStatus.SCHEDULED);
        ride.setCreatedAt(LocalDateTime.now());

        rideRepository.save(ride);

        return buildRideResponse(ride);
    }

    public List<Map<String, Object>> searchRides(String origin,
                                                 String destination,
                                                 LocalDate date) {
        List<Ride> rides;

        if (date != null) {
            LocalDateTime startOfDay = date.atStartOfDay();
            LocalDateTime endOfDay   = date.atTime(23, 59, 59);
            rides = rideRepository.searchRides(origin, destination,
                    startOfDay, endOfDay);
        } else {
            rides = rideRepository
                    .findByOriginContainingIgnoreCaseAndDestinationContainingIgnoreCase(
                            origin, destination);
        }

        return rides.stream()
                .map(this::buildRideResponse)
                .toList();
    }

    public Map<String, Object> getRideById(Long rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        return buildRideResponse(ride);
    }

    public List<Map<String, Object>> getMyOfferedRides(String driverEmail) {
        User driver = userRepository.findByCollegeEmail(driverEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return rideRepository.findByDriver(driver)
                .stream()
                .map(this::buildRideResponse)
                .toList();
    }

    public Map<String, Object> cancelRide(Long rideId, String driverEmail) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        // Check if requester is the driver
        if (!ride.getDriver().getCollegeEmail().equals(driverEmail)) {
            throw new RuntimeException("You are not the driver of this ride");
        }

        // Check if ride is already completed or cancelled
        if (ride.getStatus() == Ride.RideStatus.COMPLETED ||
                ride.getStatus() == Ride.RideStatus.CANCELLED) {
            throw new RuntimeException("Ride is already " + ride.getStatus());
        }

        ride.setStatus(Ride.RideStatus.CANCELLED);
        rideRepository.save(ride);

        return buildRideResponse(ride);
    }

    // ─────────────────────────────────────────
    // HELPER — BUILD RIDE RESPONSE
    // ─────────────────────────────────────────
    private Map<String, Object> buildRideResponse(Ride ride) {
        Map<String, Object> response = new HashMap<>();
        response.put("rideId",         ride.getId());
        response.put("origin",         ride.getOrigin());
        response.put("destination",    ride.getDestination());
        response.put("departureTime",  ride.getDepartureTime());
        response.put("availableSeats", ride.getAvailableSeats());
        response.put("pricePerSeat",   ride.getPricePerSeat());
        response.put("status",         ride.getStatus());
        response.put("driverName",     ride.getDriver().getName());
        response.put("driverEmail",    ride.getDriver().getCollegeEmail());
        response.put("vehicleModel",   ride.getVehicle().getModel());
        response.put("vehicleType",    ride.getVehicle().getType());
        response.put("createdAt",      ride.getCreatedAt());
        return response;
    }
}