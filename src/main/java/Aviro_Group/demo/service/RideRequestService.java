package Aviro_Group.demo.service;

import Aviro_Group.demo.Model.Ride;
import Aviro_Group.demo.Model.RideRequest;
import Aviro_Group.demo.Model.User;
import Aviro_Group.demo.repository.RideRepository;
import Aviro_Group.demo.repository.RideRequestRepository;
import Aviro_Group.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RideRequestService {

    @Autowired
    private RideRequestRepository rideRequestRepository;

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    // ─────────────────────────────────────────
    // REQUEST TO JOIN A RIDE
    // ─────────────────────────────────────────
    public Map<String, Object> requestRide(Long rideId, String riderEmail) {

        // Get rider
        User rider = userRepository.findByCollegeEmail(riderEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get ride
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        // Check if ride is still scheduled
        if (ride.getStatus() != Ride.RideStatus.SCHEDULED) {
            throw new RuntimeException("Ride is not available for requests");
        }

        // Driver cannot request their own ride
        if (ride.getDriver().getCollegeEmail().equals(riderEmail)) {
            throw new RuntimeException("You cannot request your own ride");
        }

        // Check if already requested
        rideRequestRepository.findByRideAndRider(ride, rider)
                .ifPresent(r -> {
                    throw new RuntimeException("You have already requested this ride");
                });

        // Check if seats available
        if (ride.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        // Create request
        RideRequest request = new RideRequest();
        request.setRide(ride);
        request.setRider(rider);
        request.setStatus(RideRequest.RequestStatus.PENDING);

        rideRequestRepository.save(request);

        return buildRequestResponse(request);
    }

    // ─────────────────────────────────────────
    // GET MY REQUESTS (RIDER)
    // ─────────────────────────────────────────
    public List<Map<String, Object>> getMyRequests(String riderEmail) {

        User rider = userRepository.findByCollegeEmail(riderEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return rideRequestRepository.findByRider(rider)
                .stream()
                .map(this::buildRequestResponse)
                .toList();
    }

    // ─────────────────────────────────────────
    // GET RECEIVED REQUESTS (DRIVER)
    // ─────────────────────────────────────────
    public List<Map<String, Object>> getReceivedRequests(String driverEmail) {

        User driver = userRepository.findByCollegeEmail(driverEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return rideRequestRepository.findByRide_Driver(driver)
                .stream()
                .map(this::buildRequestResponse)
                .toList();
    }

    // ─────────────────────────────────────────
    // ACCEPT REQUEST (DRIVER)
    // ─────────────────────────────────────────
    public Map<String, Object> acceptRequest(Long requestId, String driverEmail) {

        RideRequest request = rideRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // Check if requester is the driver
        if (!request.getRide().getDriver().getCollegeEmail().equals(driverEmail)) {
            throw new RuntimeException("You are not the driver of this ride");
        }

        // Check if request is still pending
        if (request.getStatus() != RideRequest.RequestStatus.PENDING) {
            throw new RuntimeException("Request is already " + request.getStatus());
        }

        // Check seats still available
        if (request.getRide().getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        // Accept request
        request.setStatus(RideRequest.RequestStatus.ACCEPTED);
        rideRequestRepository.save(request);

        // Decrease available seats
        Ride ride = request.getRide();
        ride.setAvailableSeats(ride.getAvailableSeats() - 1);
        rideRepository.save(ride);

        return buildRequestResponse(request);
    }

    // ─────────────────────────────────────────
    // REJECT REQUEST (DRIVER)
    // ─────────────────────────────────────────
    public Map<String, Object> rejectRequest(Long requestId, String driverEmail) {

        RideRequest request = rideRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // Check if requester is the driver
        if (!request.getRide().getDriver().getCollegeEmail().equals(driverEmail)) {
            throw new RuntimeException("You are not the driver of this ride");
        }

        // Check if request is still pending
        if (request.getStatus() != RideRequest.RequestStatus.PENDING) {
            throw new RuntimeException("Request is already " + request.getStatus());
        }

        request.setStatus(RideRequest.RequestStatus.REJECTED);
        rideRequestRepository.save(request);

        return buildRequestResponse(request);
    }

    // ─────────────────────────────────────────
    // CANCEL REQUEST (RIDER)
    // ─────────────────────────────────────────
    public Map<String, Object> cancelRequest(Long requestId, String riderEmail) {

        RideRequest request = rideRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        // Check if requester is the rider
        if (!request.getRider().getCollegeEmail().equals(riderEmail)) {
            throw new RuntimeException("You are not the rider of this request");
        }

        // Check if request is still pending
        if (request.getStatus() != RideRequest.RequestStatus.PENDING) {
            throw new RuntimeException("Request is already " + request.getStatus());
        }

        request.setStatus(RideRequest.RequestStatus.CANCELLED);
        rideRequestRepository.save(request);

        return buildRequestResponse(request);
    }

    // ─────────────────────────────────────────
    // HELPER — BUILD REQUEST RESPONSE
    // ─────────────────────────────────────────
    private Map<String, Object> buildRequestResponse(RideRequest request) {
        Map<String, Object> response = new HashMap<>();
        response.put("requestId",    request.getId());
        response.put("status",       request.getStatus());
        response.put("requestedAt",  request.getRequestedAt());
        response.put("rideId",       request.getRide().getId());
        response.put("origin",       request.getRide().getOrigin());
        response.put("destination",  request.getRide().getDestination());
        response.put("departureTime",request.getRide().getDepartureTime());
        response.put("pricePerSeat", request.getRide().getPricePerSeat());
        response.put("driverName",   request.getRide().getDriver().getName());
        response.put("riderName",    request.getRider().getName());
        response.put("riderEmail",   request.getRider().getCollegeEmail());
        return response;
    }
}