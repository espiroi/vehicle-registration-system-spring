
package demo.example.demo.service;

import demo.example.demo.model.UtilityVehicle;
import demo.example.demo.repository.UtilityVehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilityVehicleService {

    private final UtilityVehicleRepository utilityVehicleRepository;

    // Constructor injection
    public UtilityVehicleService(UtilityVehicleRepository utilityVehicleRepository) {
        this.utilityVehicleRepository = utilityVehicleRepository;
    }

   //Create/UPDATE
   public UtilityVehicle saveUtilityVehicle(UtilityVehicle utilityVehicle){
        return utilityVehicleRepository.save(utilityVehicle);
   }

   //READ ALL
   public List<UtilityVehicle> getAllUtilityVehicles(){
    return utilityVehicleRepository.findAll();

   }

   //READ ONE
    public Optional<UtilityVehicle> getUtilityVehicleByLicensePlate(String licensePlate){
        return utilityVehicleRepository.findById(licensePlate);
    }

    //DELETE
    public void deleteUtilityVehicle( String licensePlate){
        utilityVehicleRepository.deleteById(licensePlate);
    }

    //CHECK EXISTANCE
    public boolean utilityVehicleExists(String licensePlate){
        return utilityVehicleRepository.existsById(licensePlate);
    }

}
