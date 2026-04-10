package Aviro_Group.demo.controller;
import Aviro_Group.demo.service.RideRequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/ride-requests")
public class RideRequestController {

    @Autowired
    private RideRequestService rideRequestService;

    // ─────────────────────────────────────────
    // REQUEST TO JOIN A RIDE
    // ─────────────────────────────────────────
    @PostMapping("/{rideId}")
    public ResponseEntity<Map<String, Object>> requestRide(
            @PathVariable Long rideId,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = rideRequestService.requestRide(
                rideId, userDetails.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ─────────────────────────────────────────
    // GET MY REQUESTS (RIDER)
    // ─────────────────────────────────────────
    @GetMapping("/my-requests")
    public ResponseEntity<List<Map<String, Object>>> getMyRequests(
            @AuthenticationPrincipal UserDetails userDetails) {

        List<Map<String, Object>> response = rideRequestService
                .getMyRequests(userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // GET RECEIVED REQUESTS (DRIVER)
    // ─────────────────────────────────────────
    @GetMapping("/received")
    public ResponseEntity<List<Map<String, Object>>> getReceivedRequests(
            @AuthenticationPrincipal UserDetails userDetails) {

        List<Map<String, Object>> response = rideRequestService
                .getReceivedRequests(userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // ACCEPT REQUEST (DRIVER)
    // ─────────────────────────────────────────
    @PutMapping("/{requestId}/accept")
    public ResponseEntity<Map<String, Object>> acceptRequest(
            @PathVariable Long requestId,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = rideRequestService.acceptRequest(
                requestId, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // REJECT REQUEST (DRIVER)
    // ─────────────────────────────────────────
    @PutMapping("/{requestId}/reject")
    public ResponseEntity<Map<String, Object>> rejectRequest(
            @PathVariable Long requestId,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = rideRequestService.rejectRequest(
                requestId, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    // ─────────────────────────────────────────
    // CANCEL REQUEST (RIDER)
    // ─────────────────────────────────────────
    @PutMapping("/{requestId}/cancel")
    public ResponseEntity<Map<String, Object>> cancelRequest(
            @PathVariable Long requestId,
            @AuthenticationPrincipal UserDetails userDetails) {

        Map<String, Object> response = rideRequestService.cancelRequest(
                requestId, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }
}