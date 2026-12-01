package demo.example.demo.repository;

import demo.example.demo.model.Motorcycle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotorcycleRepository
        extends JpaRepository<Motorcycle, Long> {

}
