package Aviro_Group.demo.repository;

import Aviro_Group.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByCollegeEmail(String collegeEmail);

    Boolean existsByCollegeEmail(String collegeEmail);

    Boolean existsByPhone(String phone);
}