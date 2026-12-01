
package demo.example.demo.controller;

import demo.example.demo.model.UtilityVehicle;
import demo.example.demo.service.UtilityVehicleService;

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

@WebMvcTest(UtilityVehicleController.class)
class UtilityVehicleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UtilityVehicleService utilityVehicleService;

    @Test
    void shouldDisplayUtilityVehicleList() throws Exception {

        when(utilityVehicleService.getAllUtilityVehicles())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/utility-vehicles"))
                .andExpect(status().isOk())
                .andExpect(view().name("utility-vehicles/list"))
                .andExpect(model().attributeExists("utilityVehicles"));
    }

    @Test
    void shouldDisplayRegistrationForm() throws Exception {

        mockMvc.perform(get("/utility-vehicles/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("utility-vehicles/form"))
                .andExpect(model().attributeExists("utilityVehicle"))
                .andExpect(model().attribute(
                        "formAction", "/utility-vehicles"));
    }

    @Test
    void shouldRejectInvalidUtilityVehicleRegistration() throws Exception {

        mockMvc.perform(post("/utility-vehicles")
                        .param("licensePlate", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("utility-vehicles/form"));

        verify(utilityVehicleService, never()).saveUtilityVehicle(any());
    }

    @Test
    void shouldDeleteUtilityVehicle() throws Exception {

        mockMvc.perform(post("/utility-vehicles/delete/UT-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/utility-vehicles"));

        verify(utilityVehicleService).deleteUtilityVehicle("UT-123");
    }

    @Test
    void shouldDisplayEditFormWhenUtilityVehicleExists() throws Exception {

        UtilityVehicle utilityVehicle = new UtilityVehicle();
        utilityVehicle.setLicensePlate("UT-123");

        when(utilityVehicleService.getUtilityVehicleByLicensePlate("UT-123"))
                .thenReturn(Optional.of(utilityVehicle));

        mockMvc.perform(get("/utility-vehicles/edit/UT-123"))
                .andExpect(status().isOk())
                .andExpect(view().name("utility-vehicles/form"))
                .andExpect(model().attributeExists("utilityVehicle"))
                .andExpect(model().attribute(
                        "formAction", "/utility-vehicles/update/UT-123"));
    }

    @Test
    void shouldRedirectWhenEditingNonexistentUtilityVehicle() throws Exception {

        when(utilityVehicleService.getUtilityVehicleByLicensePlate("UNKNOWN"))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/utility-vehicles/edit/UNKNOWN"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/utility-vehicles"));
    }

    @Test
    void shouldRejectInvalidUtilityVehicleUpdate() throws Exception {

        mockMvc.perform(post("/utility-vehicles/update/UT-123")
                        .param("licensePlate", "")
                        .param("manufacturingYear", "0"))
                .andExpect(status().isOk())
                .andExpect(view().name("utility-vehicles/form"));

        verify(utilityVehicleService, never()).saveUtilityVehicle(any());
    }


    @Test
    void shouldSuccessfullyRegisterUtilityVehicle() throws Exception {

        mockMvc.perform(validUtilityVehicleRequest(
                        post("/utility-vehicles"), "UT-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/utility-vehicles"));

        verify(utilityVehicleService)
                .saveUtilityVehicle(any(UtilityVehicle.class));
    }

    @Test
    void shouldSuccessfullyUpdateUtilityVehicle() throws Exception {

        mockMvc.perform(validUtilityVehicleRequest(
                        post("/utility-vehicles/update/UT-123"), "UT-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/utility-vehicles"));

        verify(utilityVehicleService)
                .saveUtilityVehicle(any(UtilityVehicle.class));
    }

    @Test
    void shouldPreserveOriginalLicensePlateDuringUtilityVehicleUpdate()
            throws Exception {

        mockMvc.perform(validUtilityVehicleRequest(
                        post("/utility-vehicles/update/ORIGINAL-123"),
                        "DIFFERENT-999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/utility-vehicles"));

        ArgumentCaptor<UtilityVehicle> captor =
                ArgumentCaptor.forClass(UtilityVehicle.class);

        verify(utilityVehicleService).saveUtilityVehicle(captor.capture());

        assertEquals("ORIGINAL-123",
                captor.getValue().getLicensePlate());
    }

    private MockHttpServletRequestBuilder validUtilityVehicleRequest(
            MockHttpServletRequestBuilder request,
            String licensePlate) {

        return request
                .param("licensePlate", licensePlate)
                .param("insurance", "true")
                .param("brand", "Test Brand")
                .param("type", "Utility Vehicle")
                .param("manufacturingYear", "2025")
                .param("numberOfSeatsStanding", "10")

                .param("dimensions.vehicleMass", "5000")
                .param("dimensions.vehicleLength", "7.5")
                .param("dimensions.vehicleWidth", "2.5")

                .param("engine.engineSize", "3000")
                .param("engine.horsePower", "150")
                .param("engine.rpm", "3500")
                .param("engine.engineCode", "UTILITY-TEST")
                .param("engine.starterEngineKW", "2.0")
                .param("engine.mileage", "0")

                .param("emissions.emissionsClass", "EURO 6")
                .param("emissions.co2", "180")
                .param("emissions.parkedDecibels", "75")

                .param("fuelTank.fuelType", "Diesel")
                .param("fuelTank.tankCapacity", "100")

                .param("chassis.chassisCode", "CHASSIS-TEST")
                .param("chassis.axleWidth", "2.0")
                .param("chassis.numberOfAxles", "2")
                .param("chassis.maximumWeightOnAxles", "8000");
    }
}
