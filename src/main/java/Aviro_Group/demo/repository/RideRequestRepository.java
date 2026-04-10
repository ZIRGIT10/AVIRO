package Aviro_Group.demo.repository;

import Aviro_Group.demo.Model.Ride;
import Aviro_Group.demo.Model.RideRequest;
import Aviro_Group.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RideRequestRepository extends JpaRepository<RideRequest, Long> {

    // Get all requests made by a rider
    List<RideRequest> findByRider(User rider);

    // Get all requests received for a specific ride
    List<RideRequest> findByRide(Ride ride);

    // Check if rider already requested this ride
    Optional<RideRequest> findByRideAndRider(Ride ride, User rider);

    // Get all requests for rides driven by a specific driver
    List<RideRequest> findByRide_Driver(User driver);
}