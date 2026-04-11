package Aviro_Group.demo.controller;

import Aviro_Group.demo.dto.AddVehicleRequest;
import Aviro_Group.demo.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // ─────────────────────────────────────────
    // ADD VEHICLE
    // ─────────────────────────────────────────
    @PostMapping
    public ResponseEntity<Map<String, Object>> addVehicle(
            @Valid @RequestBody AddVehicleRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = vehicleService.addVehicle(
                request, userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ─────────────────────────────────────────
    // GET MY VEHICLES
    // ─────────────────────────────────────────
    @GetMapping("/my-vehicles")
    public ResponseEntity<List<Map<String, Object>>> getMyVehicles(
            @AuthenticationPrincipal UserDetails userDetails) {

        List<Map<String, Object>> response = vehicleService
                .getMyVehicles(userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // DELETE VEHICLE
    // ─────────────────────────────────────────
    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Map<String, Object>> deleteVehicle(
            @PathVariable Long vehicleId,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = vehicleService.deleteVehicle(
                vehicleId, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }
}