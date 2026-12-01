
package demo.example.demo.controller;

import demo.example.demo.model.Motorcycle;
import demo.example.demo.service.MotorcycleService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.Optional;

import org.mockito.ArgumentCaptor;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MotorcycleController.class)
class MotorcycleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MotorcycleService motorcycleService;

    @Test
    void shouldDisplayMotorcycleList() throws Exception {

        when(motorcycleService.getAllMotorcycles())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/motorcycles"))
                .andExpect(status().isOk())
                .andExpect(view().name("motorcycles/list"))
                .andExpect(model().attributeExists("motorcycles"));
    }

    @Test
    void shouldDisplayRegistrationForm() throws Exception {

        mockMvc.perform(get("/motorcycles/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("motorcycles/form"))
                .andExpect(model().attributeExists("motorcycle"))
                .andExpect(model().attribute(
                        "formAction", "/motorcycles"));
    }

    @Test
    void shouldRejectInvalidMotorcycleRegistration() throws Exception {

        mockMvc.perform(post("/motorcycles")
                        .param("massPowerRatio", "0"))
                .andExpect(status().isOk())
                .andExpect(view().name("motorcycles/form"));

        verify(motorcycleService, never()).saveMotorcycle(any());
    }

    @Test
    void shouldDeleteMotorcycle() throws Exception {

        mockMvc.perform(post("/motorcycles/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/motorcycles"));

        verify(motorcycleService).deleteMotorcycle(1L);
    }

    @Test
    void shouldDisplayEditFormWhenMotorcycleExists() throws Exception {

        Motorcycle motorcycle = new Motorcycle();
        motorcycle.setId(1L);

        when(motorcycleService.getMotorcycleById(1L))
                .thenReturn(Optional.of(motorcycle));

        mockMvc.perform(get("/motorcycles/edit/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("motorcycles/form"))
                .andExpect(model().attributeExists("motorcycle"))
                .andExpect(model().attribute(
                        "formAction", "/motorcycles/update/1"));
    }

    @Test
    void shouldRedirectWhenEditingNonexistentMotorcycle() throws Exception {

        when(motorcycleService.getMotorcycleById(99L))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/motorcycles/edit/99"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/motorcycles"));
    }

    @Test
    void shouldRejectInvalidMotorcycleUpdate() throws Exception {

        mockMvc.perform(post("/motorcycles/update/1")
                        .param("massPowerRatio", "0"))
                .andExpect(status().isOk())
                .andExpect(view().name("motorcycles/form"));

        verify(motorcycleService, never()).saveMotorcycle(any());
    }



    @Test
    void shouldSuccessfullyRegisterMotorcycle() throws Exception {

        mockMvc.perform(validMotorcycleRequest(
                        post("/motorcycles")))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/motorcycles"));

        verify(motorcycleService).saveMotorcycle(any(Motorcycle.class));
    }

    @Test
    void shouldSuccessfullyUpdateMotorcycle() throws Exception {

        mockMvc.perform(validMotorcycleRequest(
                        post("/motorcycles/update/1"))
                        .param("id", "999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/motorcycles"));

        verify(motorcycleService).saveMotorcycle(any(Motorcycle.class));
    }

    @Test
    void shouldPreserveOriginalIdDuringMotorcycleUpdate() throws Exception {

        mockMvc.perform(validMotorcycleRequest(
                        post("/motorcycles/update/1"))
                        .param("id", "999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/motorcycles"));

        ArgumentCaptor<Motorcycle> captor =
                ArgumentCaptor.forClass(Motorcycle.class);

        verify(motorcycleService).saveMotorcycle(captor.capture());

        assertEquals(1L, captor.getValue().getId());
    }


    private MockHttpServletRequestBuilder validMotorcycleRequest(
            MockHttpServletRequestBuilder request) {

        return request
                .param("massPowerRatio", "0.5")

                .param("dimensions.vehicleMass", "200")
                .param("dimensions.vehicleLength", "2.1")
                .param("dimensions.vehicleWidth", "0.8")

                .param("engine.engineSize", "650")
                .param("engine.horsePower", "70")
                .param("engine.rpm", "9000")
                .param("engine.engineCode", "MOTO-TEST")
                .param("engine.starterEngineKW", "1.0")
                .param("engine.mileage", "0")

                .param("emissions.emissionsClass", "EURO 5")
                .param("emissions.co2", "80")
                .param("emissions.parkedDecibels", "70")

                .param("fuelTank.fuelType", "Gasoline")
                .param("fuelTank.tankCapacity", "15")

                .param("chassis.chassisCode", "MOTO-CHASSIS")
                .param("chassis.axleWidth", "0.7")
                .param("chassis.numberOfAxles", "2")
                .param("chassis.maximumWeightOnAxles", "250");
    }
}
