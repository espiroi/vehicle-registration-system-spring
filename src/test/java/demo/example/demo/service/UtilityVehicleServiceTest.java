
package demo.example.demo.service;

import demo.example.demo.model.UtilityVehicle;
import demo.example.demo.repository.UtilityVehicleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UtilityVehicleServiceTest {

    @Mock
    private UtilityVehicleRepository utilityVehicleRepository;

    @InjectMocks
    private UtilityVehicleService utilityVehicleService;

    @Test
    void shouldSaveUtilityVehicle() {
        UtilityVehicle utilityVehicle = new UtilityVehicle();

        when(utilityVehicleRepository.save(utilityVehicle))
                .thenReturn(utilityVehicle);

        UtilityVehicle result =
                utilityVehicleService.saveUtilityVehicle(utilityVehicle);

        assertSame(utilityVehicle, result);
        verify(utilityVehicleRepository).save(utilityVehicle);
    }

    @Test
    void shouldGetAllUtilityVehicles() {
        List<UtilityVehicle> utilityVehicles = List.of(
                new UtilityVehicle(),
                new UtilityVehicle()
        );

        when(utilityVehicleRepository.findAll())
                .thenReturn(utilityVehicles);

        List<UtilityVehicle> result =
                utilityVehicleService.getAllUtilityVehicles();

        assertEquals(2, result.size());
        assertEquals(utilityVehicles, result);
        verify(utilityVehicleRepository).findAll();
    }

    @Test
    void shouldGetUtilityVehicleByLicensePlate() {
        UtilityVehicle utilityVehicle = new UtilityVehicle();
        String licensePlate = "B-123-ABC";

        when(utilityVehicleRepository.findById(licensePlate))
                .thenReturn(Optional.of(utilityVehicle));

        Optional<UtilityVehicle> result =
                utilityVehicleService.getUtilityVehicleByLicensePlate(licensePlate);

        assertTrue(result.isPresent());
        assertSame(utilityVehicle, result.get());
        verify(utilityVehicleRepository).findById(licensePlate);
    }

    @Test
    void shouldDeleteUtilityVehicle() {
        String licensePlate = "B-123-ABC";

        utilityVehicleService.deleteUtilityVehicle(licensePlate);

        verify(utilityVehicleRepository).deleteById(licensePlate);
    }

    @Test
    void shouldCheckIfUtilityVehicleExists() {
        String licensePlate = "B-123-ABC";

        when(utilityVehicleRepository.existsById(licensePlate))
                .thenReturn(true);

        boolean result =
                utilityVehicleService.utilityVehicleExists(licensePlate);

        assertTrue(result);
        verify(utilityVehicleRepository).existsById(licensePlate);
    }
}
