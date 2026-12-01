
package demo.example.demo.repository;

import demo.example.demo.model.Automobile;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class AutomobileRepositoryTest {

    @Autowired
    private AutomobileRepository automobileRepository;

    // Creates an Automobile with valid values for all constrained fields
    private Automobile createValidAutomobile(String licensePlate) {

        Automobile automobile = new Automobile();

        automobile.setLicensePlate(licensePlate);
        automobile.setInsurance(true);
        automobile.setBrand("Toyota");
        automobile.setType("Passenger Car");
        automobile.setManufacturingYear(2020);

        // Vehicle dimensions
        automobile.getDimensions().setVehicleMass(1500);
        automobile.getDimensions().setVehicleLength(4.5);
        automobile.getDimensions().setVehicleWidth(1.8);

        // Engine
        automobile.getEngine().setEngineSize(2.0);
        automobile.getEngine().setHorsePower(150);
        automobile.getEngine().setRpm(5000);
        automobile.getEngine().setEngineCode("TEST-ENGINE");
        automobile.getEngine().setStarterEngineKW("2.0");
        automobile.getEngine().setMileage(0);

        // Fuel tank
        automobile.getFuelTank().setFuelType("Gasoline");
        automobile.getFuelTank().setTankCapacity(50);

        // Chassis
        automobile.getChassis().setChassisCode("TEST-CHASSIS");
        automobile.getChassis().setAxleWidth(1.5);
        automobile.getChassis().setNumberOfAxles(2);
        automobile.getChassis().setMaximumWeightOnAxles(1500);

        return automobile;
    }

    @Test
    void shouldSaveAndFindAutomobile() {

        Automobile automobile = createValidAutomobile("TEST-001");

        automobileRepository.save(automobile);

        Optional<Automobile> result =
                automobileRepository.findById("TEST-001");

        assertTrue(result.isPresent());
        assertEquals("TEST-001", result.get().getLicensePlate());
    }

    @Test
    void shouldCheckIfAutomobileExists() {

        Automobile automobile = createValidAutomobile("TEST-002");

        automobileRepository.save(automobile);

        assertTrue(automobileRepository.existsById("TEST-002"));
    }

    @Test
    void shouldDeleteAutomobile() {

        Automobile automobile = createValidAutomobile("TEST-003");

        automobileRepository.save(automobile);
        automobileRepository.deleteById("TEST-003");

        assertFalse(automobileRepository.existsById("TEST-003"));
    }

    @Test
    void shouldReturnEmptyWhenAutomobileDoesNotExist() {

        Optional<Automobile> result =
                automobileRepository.findById("NONEXISTENT-001");

        assertTrue(result.isEmpty());
    }
}
