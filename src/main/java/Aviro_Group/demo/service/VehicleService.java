package Aviro_Group.demo.service;

import Aviro_Group.demo.Model.User;
import Aviro_Group.demo.Model.Vehicle;
import Aviro_Group.demo.dto.AddVehicleRequest;
import Aviro_Group.demo.repository.UserRepository;
import Aviro_Group.demo.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private UserRepository userRepository;

    // ─────────────────────────────────────────
    // ADD VEHICLE
    // ─────────────────────────────────────────
    public Map<String, Object> addVehicle(AddVehicleRequest request,
                                          String driverEmail) {

        User driver = userRepository.findByCollegeEmail(driverEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Check role
        if (driver.getRole() == User.Role.RIDER) {
            throw new RuntimeException("Only DRIVER or BOTH role can add vehicles");
        }

        // Check duplicate registration number
        if (vehicleRepository.existsByRegistrationNumber(
                request.getRegistrationNumber())) {
            throw new RuntimeException("Vehicle with this registration number already exists");
        }

        Vehicle vehicle = new Vehicle();
        vehicle.setUser(driver);
        vehicle.setType(Vehicle.VehicleType.valueOf(request.getType()));
        vehicle.setRegistrationNumber(request.getRegistrationNumber());
        vehicle.setModel(request.getModel());
        vehicle.setSeatsAvailable(request.getSeatsAvailable());
        vehicle.setIsVerified(false);

        vehicleRepository.save(vehicle);

        return buildVehicleResponse(vehicle);
    }

    // ─────────────────────────────────────────
    // GET MY VEHICLES
    // ─────────────────────────────────────────
    public List<Map<String, Object>> getMyVehicles(String driverEmail) {

        User driver = userRepository.findByCollegeEmail(driverEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return vehicleRepository.findByUser(driver)
                .stream()
                .map(this::buildVehicleResponse)
                .toList();
    }

    // ─────────────────────────────────────────
    // DELETE VEHICLE
    // ─────────────────────────────────────────
    public Map<String, Object> deleteVehicle(Long vehicleId, String driverEmail) {

        User driver = userRepository.findByCollegeEmail(driverEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        if (!vehicle.getUser().getId().equals(driver.getId())) {
            throw new RuntimeException("This vehicle does not belong to you");
        }

        vehicleRepository.delete(vehicle);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Vehicle deleted successfully");
        response.put("vehicleId", vehicleId);
        return response;
    }

    // ─────────────────────────────────────────
    // HELPER — BUILD VEHICLE RESPONSE
    // ─────────────────────────────────────────
    private Map<String, Object> buildVehicleResponse(Vehicle vehicle) {
        Map<String, Object> response = new HashMap<>();
        response.put("vehicleId",           vehicle.getId());
        response.put("type",                vehicle.getType());
        response.put("registrationNumber",  vehicle.getRegistrationNumber());
        response.put("model",               vehicle.getModel());
        response.put("seatsAvailable",      vehicle.getSeatsAvailable());
        response.put("isVerified",          vehicle.getIsVerified());
        response.put("ownerName",           vehicle.getUser().getName());
        return response;
    }
}