
package demo.example.demo.repository;

import demo.example.demo.model.UtilityVehicle;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UtilityVehicleRepositoryTest {

    @Autowired
    private UtilityVehicleRepository utilityVehicleRepository;

    private UtilityVehicle createValidUtilityVehicle() {
        UtilityVehicle vehicle = new UtilityVehicle();

        // Automobile attributes
        vehicle.setLicensePlate("UT-TEST-001");
        vehicle.setInsurance(true);
        vehicle.setBrand("Test Brand");
        vehicle.setType("Utility Vehicle");
        vehicle.setManufacturingYear(2025);

        // Utility Vehicle attribute
        vehicle.setNumberOfSeatsStanding(10);

        // Vehicle dimensions
        vehicle.getDimensions().setVehicleMass(5000);
        vehicle.getDimensions().setVehicleLength(7.5);
        vehicle.getDimensions().setVehicleWidth(2.5);

        // Engine
        vehicle.getEngine().setEngineSize(3000);
        vehicle.getEngine().setHorsePower(150);
        vehicle.getEngine().setRpm(3500);
        vehicle.getEngine().setEngineCode("UTILITY-TEST");
        vehicle.getEngine().setStarterEngineKW("2.0");
        vehicle.getEngine().setMileage(0);

        // Emissions
        vehicle.getEmissions().setEmissionsClass("EURO 6");
        vehicle.getEmissions().setCo2(180);
        vehicle.getEmissions().setParkedDecibels(75);

        // Fuel tank
        vehicle.getFuelTank().setFuelType("Diesel");
        vehicle.getFuelTank().setTankCapacity(100);

        // Chassis
        vehicle.getChassis().setChassisCode("CHASSIS-TEST");
        vehicle.getChassis().setAxleWidth(2.0);
        vehicle.getChassis().setNumberOfAxles(2);
        vehicle.getChassis().setMaximumWeightOnAxles(8000);

        return vehicle;
    }

    @Test
    void shouldSaveAndFindUtilityVehicle() {
        UtilityVehicle vehicle = createValidUtilityVehicle();

        UtilityVehicle savedVehicle =
                utilityVehicleRepository.save(vehicle);

        Optional<UtilityVehicle> result =
                utilityVehicleRepository.findById(savedVehicle.getLicensePlate());

        assertTrue(result.isPresent());
        assertEquals(savedVehicle.getLicensePlate(),
                result.get().getLicensePlate());
    }

    @Test
    void shouldCheckIfUtilityVehicleExists() {
        UtilityVehicle savedVehicle =
                utilityVehicleRepository.save(createValidUtilityVehicle());

        assertTrue(utilityVehicleRepository.existsById(
                savedVehicle.getLicensePlate()));
    }

    @Test
    void shouldDeleteUtilityVehicle() {
        UtilityVehicle savedVehicle =
                utilityVehicleRepository.save(createValidUtilityVehicle());

        utilityVehicleRepository.deleteById(savedVehicle.getLicensePlate());

        assertFalse(utilityVehicleRepository.existsById(
                savedVehicle.getLicensePlate()));
    }

    @Test
    void shouldReturnEmptyWhenUtilityVehicleDoesNotExist() {
        Optional<UtilityVehicle> result =
                utilityVehicleRepository.findById("NON-EXISTENT-001");

        assertTrue(result.isEmpty());
    }
}
