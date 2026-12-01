
package demo.example.demo.service;

import demo.example.demo.model.Automobile;
import demo.example.demo.repository.AutomobileRepository;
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
class AutomobileServiceTest {

    @Mock
    private AutomobileRepository automobileRepository;

    @InjectMocks
    private AutomobileService automobileService;

    @Test
    void shouldSaveAutomobile() {
        Automobile automobile = new Automobile();

        when(automobileRepository.save(automobile))
                .thenReturn(automobile);

        Automobile result = automobileService.saveAutomobile(automobile);

        assertSame(automobile, result);
        verify(automobileRepository).save(automobile);
    }

    @Test
    void shouldGetAllAutomobiles() {
        List<Automobile> automobiles = List.of(
                new Automobile(),
                new Automobile()
        );

        when(automobileRepository.findAll())
                .thenReturn(automobiles);

        List<Automobile> result = automobileService.getAllAutomobiles();

        assertEquals(2, result.size());
        assertEquals(automobiles, result);
        verify(automobileRepository).findAll();
    }

    @Test
    void shouldGetAutomobileByLicensePlate() {
        Automobile automobile = new Automobile();

        when(automobileRepository.findById("B-123-ABC"))
                .thenReturn(Optional.of(automobile));

        Optional<Automobile> result =
                automobileService.getAutomobileByLicensePlate("B-123-ABC");

        assertTrue(result.isPresent());
        assertSame(automobile, result.get());
        verify(automobileRepository).findById("B-123-ABC");
    }

    @Test
    void shouldDeleteAutomobile() {
        automobileService.deleteAutomobile("B-123-ABC");

        verify(automobileRepository).deleteById("B-123-ABC");
    }

    @Test
    void shouldCheckIfAutomobileExists() {
        when(automobileRepository.existsById("B-123-ABC"))
                .thenReturn(true);

        boolean result = automobileService.automobileExists("B-123-ABC");

        assertTrue(result);
        verify(automobileRepository).existsById("B-123-ABC");
    }
}
