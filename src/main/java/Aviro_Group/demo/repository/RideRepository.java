package Aviro_Group.demo.repository;

import Aviro_Group.demo.Model.Ride;
import Aviro_Group.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {

    // Get all rides offered by a driver
    List<Ride> findByDriver(User driver);

    // Search rides by origin and destination
    List<Ride> findByOriginContainingIgnoreCaseAndDestinationContainingIgnoreCase(
            String origin, String destination);

    // Search rides by origin, destination and date
    @Query("SELECT r FROM Ride r WHERE " +
            "LOWER(r.origin) LIKE LOWER(CONCAT('%', :origin, '%')) AND " +
            "LOWER(r.destination) LIKE LOWER(CONCAT('%', :destination, '%')) AND " +
            "r.departureTime >= :startOfDay AND " +
            "r.departureTime <= :endOfDay AND " +
            "r.status = 'SCHEDULED' AND " +
            "r.availableSeats > 0")
    List<Ride> searchRides(@Param("origin") String origin,
                           @Param("destination") String destination,
                           @Param("startOfDay") LocalDateTime startOfDay,
                           @Param("endOfDay") LocalDateTime endOfDay);

    // Get active/scheduled rides by driver
    List<Ride> findByDriverAndStatus(User driver, Ride.RideStatus status);
}