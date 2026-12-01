package demo.example.demo.service;

import demo.example.demo.model.Motorcycle;
import demo.example.demo.repository.MotorcycleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MotorcycleService {

    private final MotorcycleRepository motorcycleRepository;

    // Constructor injection
    public MotorcycleService(MotorcycleRepository motorcycleRepository) {
        this.motorcycleRepository = motorcycleRepository;
    }

    // CREATE / UPDATE
    public Motorcycle saveMotorcycle(Motorcycle motorcycle) {
        return motorcycleRepository.save(motorcycle);
    }

    // READ ALL
    public List<Motorcycle> getAllMotorcycles() {
        return motorcycleRepository.findAll();
    }

    // READ ONE
    public Optional<Motorcycle> getMotorcycleById(Long id) {
        return motorcycleRepository.findById(id);
    }

    // DELETE
    public void deleteMotorcycle(Long id) {
        motorcycleRepository.deleteById(id);
    }

    // CHECK EXISTENCE
    public boolean motorcycleExists(Long id) {
        return motorcycleRepository.existsById(id);
    }
}
