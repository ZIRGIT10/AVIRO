package Aviro_Group.demo.controller;

import Aviro_Group.demo.dto.CreateRideRequest;
import Aviro_Group.demo.service.RideService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    // ─────────────────────────────────────────
    // CREATE RIDE
    // ─────────────────────────────────────────
    @PostMapping
    public ResponseEntity<Map<String, Object>> createRide(
            @Valid @RequestBody CreateRideRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = rideService.createRide(
                request, userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ─────────────────────────────────────────
    // SEARCH RIDES
    // ─────────────────────────────────────────
    @GetMapping("/search")
    public ResponseEntity<List<Map<String, Object>>> searchRides(
            @RequestParam String origin,
            @RequestParam String destination,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        List<Map<String, Object>> rides = rideService.searchRides(
                origin, destination, date);
        return ResponseEntity.ok(rides);
    }

    // ─────────────────────────────────────────
    // GET RIDE BY ID
    // ─────────────────────────────────────────
    @GetMapping("/{rideId}")
    public ResponseEntity<Map<String, Object>> getRideById(
            @PathVariable Long rideId) {

        Map<String, Object> response = rideService.getRideById(rideId);
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // GET MY OFFERED RIDES
    // ─────────────────────────────────────────
    @GetMapping("/my-offered")
    public ResponseEntity<List<Map<String, Object>>> getMyOfferedRides(
            @AuthenticationPrincipal UserDetails userDetails) {

        List<Map<String, Object>> rides = rideService.getMyOfferedRides(
                userDetails.getUsername());
        return ResponseEntity.ok(rides);
    }

    // ─────────────────────────────────────────
    // CANCEL RIDE
    // ─────────────────────────────────────────
    @PutMapping("/{rideId}/cancel")
    public ResponseEntity<Map<String, Object>> cancelRide(
            @PathVariable Long rideId,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = rideService.cancelRide(
                rideId, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }
}