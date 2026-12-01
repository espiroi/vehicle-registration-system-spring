
package demo.example.demo.service;

import demo.example.demo.model.Motorcycle;
import demo.example.demo.repository.MotorcycleRepository;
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
class MotorcycleServiceTest {

    @Mock
    private MotorcycleRepository motorcycleRepository;

    @InjectMocks
    private MotorcycleService motorcycleService;

    @Test
    void shouldSaveMotorcycle() {
        Motorcycle motorcycle = new Motorcycle();

        when(motorcycleRepository.save(motorcycle))
                .thenReturn(motorcycle);

        Motorcycle result = motorcycleService.saveMotorcycle(motorcycle);

        assertSame(motorcycle, result);
        verify(motorcycleRepository).save(motorcycle);
    }

    @Test
    void shouldGetAllMotorcycles() {
        List<Motorcycle> motorcycles = List.of(
                new Motorcycle(),
                new Motorcycle()
        );

        when(motorcycleRepository.findAll())
                .thenReturn(motorcycles);

        List<Motorcycle> result = motorcycleService.getAllMotorcycles();

        assertEquals(2, result.size());
        assertEquals(motorcycles, result);
        verify(motorcycleRepository).findAll();
    }

    @Test
    void shouldGetMotorcycleById() {
        Motorcycle motorcycle = new Motorcycle();
        Long id = 1L;

        when(motorcycleRepository.findById(id))
                .thenReturn(Optional.of(motorcycle));

        Optional<Motorcycle> result =
                motorcycleService.getMotorcycleById(id);

        assertTrue(result.isPresent());
        assertSame(motorcycle, result.get());
        verify(motorcycleRepository).findById(id);
    }

    @Test
    void shouldDeleteMotorcycle() {
        Long id = 1L;

        motorcycleService.deleteMotorcycle(id);

        verify(motorcycleRepository).deleteById(id);
    }

    @Test
    void shouldCheckIfMotorcycleExists() {
        Long id = 1L;

        when(motorcycleRepository.existsById(id))
                .thenReturn(true);

        boolean result = motorcycleService.motorcycleExists(id);

        assertTrue(result);
        verify(motorcycleRepository).existsById(id);
    }
}
