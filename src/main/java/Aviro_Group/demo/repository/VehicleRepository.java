package Aviro_Group.demo.repository;

import Aviro_Group.demo.Model.Vehicle;
import Aviro_Group.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByUser(User user);

    Boolean existsByRegistrationNumber(String registrationNumber); // ← ADD THIS
}