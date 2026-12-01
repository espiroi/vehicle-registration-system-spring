package demo.example.demo.repository;

import demo.example.demo.model.UtilityVehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilityVehicleRepository
        extends JpaRepository<UtilityVehicle, String> {

}
