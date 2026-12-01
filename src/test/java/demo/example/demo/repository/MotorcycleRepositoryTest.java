
package demo.example.demo.repository;

import demo.example.demo.model.Motorcycle;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class MotorcycleRepositoryTest {

    @Autowired
    private MotorcycleRepository motorcycleRepository;

    private Motorcycle createValidMotorcycle() {

        Motorcycle motorcycle = new Motorcycle();

        motorcycle.setMassPowerRatio(0.5);

        // Vehicle dimensions
        motorcycle.getDimensions().setVehicleMass(200);
        motorcycle.getDimensions().setVehicleLength(2.1);
        motorcycle.getDimensions().setVehicleWidth(0.8);

        // Engine
        motorcycle.getEngine().setEngineSize(650);
        motorcycle.getEngine().setHorsePower(70);
        motorcycle.getEngine().setRpm(9000);
        motorcycle.getEngine().setEngineCode("MOTO-TEST");
        motorcycle.getEngine().setStarterEngineKW("1.0");
        motorcycle.getEngine().setMileage(0);

        // Fuel tank
        motorcycle.getFuelTank().setFuelType("Gasoline");
        motorcycle.getFuelTank().setTankCapacity(15);

        // Chassis
        motorcycle.getChassis().setChassisCode("MOTO-CHASSIS");
        motorcycle.getChassis().setAxleWidth(0.7);
        motorcycle.getChassis().setNumberOfAxles(2);
        motorcycle.getChassis().setMaximumWeightOnAxles(250);

        return motorcycle;
    }

    @Test
    void shouldSaveAndFindMotorcycle() {

        Motorcycle motorcycle = createValidMotorcycle();

        Motorcycle savedMotorcycle = motorcycleRepository.save(motorcycle);

        Optional<Motorcycle> result =
                motorcycleRepository.findById(savedMotorcycle.getId());

        assertTrue(result.isPresent());
        assertEquals(savedMotorcycle.getId(), result.get().getId());
    }

    @Test
    void shouldCheckIfMotorcycleExists() {

        Motorcycle motorcycle = createValidMotorcycle();

        Motorcycle savedMotorcycle = motorcycleRepository.save(motorcycle);

        assertTrue(motorcycleRepository.existsById(savedMotorcycle.getId()));
    }

    @Test
    void shouldDeleteMotorcycle() {

        Motorcycle motorcycle = createValidMotorcycle();

        Motorcycle savedMotorcycle = motorcycleRepository.save(motorcycle);

        motorcycleRepository.deleteById(savedMotorcycle.getId());

        assertFalse(motorcycleRepository.existsById(savedMotorcycle.getId()));
    }

    @Test
    void shouldReturnEmptyWhenMotorcycleDoesNotExist() {

        Optional<Motorcycle> result =
                motorcycleRepository.findById(-1L);

        assertTrue(result.isEmpty());
    }
}
