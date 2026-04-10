package Aviro_Group.demo.repository;

import Aviro_Group.demo.Model.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CollegeRepository extends JpaRepository<College, Long> {

    Optional<College> findByEmailDomain(String emailDomain);

    Boolean existsByEmailDomain(String emailDomain);
}