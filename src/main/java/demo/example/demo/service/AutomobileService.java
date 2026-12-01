package demo.example.demo.service;

import demo.example.demo.model.Automobile;
import demo.example.demo.repository.AutomobileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AutomobileService {

    private final AutomobileRepository automobileRepository;

    // Constructor injection
    public AutomobileService(AutomobileRepository automobileRepository) {
        this.automobileRepository = automobileRepository;
    }

    // CREATE / UPDATE
    public Automobile saveAutomobile(Automobile automobile) {
        return automobileRepository.save(automobile);
    }

    // READ ALL
    public List<Automobile> getAllAutomobiles() {
        return automobileRepository.findAll();
    }

    // READ ONE
    public Optional<Automobile> getAutomobileByLicensePlate(String licensePlate) {
        return automobileRepository.findById(licensePlate);
    }

    // DELETE
    public void deleteAutomobile(String licensePlate) {
        automobileRepository.deleteById(licensePlate);
    }

    // CHECK EXISTENCE
    public boolean automobileExists(String licensePlate) {
        return automobileRepository.existsById(licensePlate);
    }
}
