
package demo.example.demo.controller;

import demo.example.demo.model.Automobile;
import demo.example.demo.service.AutomobileService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.mockito.ArgumentCaptor;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.util.Collections;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AutomobileController.class)
class AutomobileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AutomobileService automobileService;

    @Test
    void shouldDisplayAutomobileList() throws Exception {

        when(automobileService.getAllAutomobiles())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/automobiles"))
                .andExpect(status().isOk())
                .andExpect(view().name("automobiles/list"))
                .andExpect(model().attributeExists("automobiles"));
    }

    @Test
    void shouldDisplayRegistrationForm() throws Exception {

        mockMvc.perform(get("/automobiles/new"))
                .andExpect(status().isOk())
                .andExpect(view().name("automobiles/form"))
                .andExpect(model().attributeExists("automobile"))
                .andExpect(model().attribute("formAction", "/automobiles"));
    }

    @Test
    void shouldRejectInvalidAutomobileRegistration() throws Exception {

        mockMvc.perform(post("/automobiles")
                        .param("licensePlate", "")
                        .param("manufacturingYear", "0"))
                .andExpect(status().isOk())
                .andExpect(view().name("automobiles/form"));

        verify(automobileService, never()).saveAutomobile(any());
    }

    @Test
    void shouldDeleteAutomobile() throws Exception {

        mockMvc.perform(post("/automobiles/delete/TEST-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/automobiles"));

        verify(automobileService).deleteAutomobile("TEST-123");
    }

    @Test
    void shouldDisplayEditFormWhenAutomobileExists() throws Exception {

        Automobile automobile = new Automobile();
        automobile.setLicensePlate("TEST-123");

        when(automobileService.getAutomobileByLicensePlate("TEST-123"))
                .thenReturn(Optional.of(automobile));

        mockMvc.perform(get("/automobiles/edit/TEST-123"))
                .andExpect(status().isOk())
                .andExpect(view().name("automobiles/form"))
                .andExpect(model().attributeExists("automobile"))
                .andExpect(model().attribute(
                        "formAction", "/automobiles/update/TEST-123"));
    }

    @Test
    void shouldRedirectWhenEditingNonexistentAutomobile() throws Exception {

        when(automobileService.getAutomobileByLicensePlate("UNKNOWN"))
                .thenReturn(Optional.empty());

        mockMvc.perform(get("/automobiles/edit/UNKNOWN"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/automobiles"));
    }


    @Test
    void shouldSuccessfullyRegisterAutomobile() throws Exception {

        mockMvc.perform(validAutomobileRequest(
                        post("/automobiles"), "TEST-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/automobiles"));

        verify(automobileService).saveAutomobile(any(Automobile.class));
    }

    @Test
    void shouldSuccessfullyUpdateAutomobile() throws Exception {

        mockMvc.perform(validAutomobileRequest(
                        post("/automobiles/update/TEST-123"), "TEST-123"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/automobiles"));

        verify(automobileService).saveAutomobile(any(Automobile.class));
    }

    @Test
    void shouldPreserveOriginalLicensePlateDuringUpdate() throws Exception {

        mockMvc.perform(validAutomobileRequest(
                        post("/automobiles/update/ORIGINAL-123"),
                        "DIFFERENT-999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/automobiles"));

        ArgumentCaptor<Automobile> captor =
                ArgumentCaptor.forClass(Automobile.class);

        verify(automobileService).saveAutomobile(captor.capture());

        assertEquals("ORIGINAL-123",
                captor.getValue().getLicensePlate());
    }

    private MockHttpServletRequestBuilder validAutomobileRequest(
            MockHttpServletRequestBuilder request,
            String licensePlate) {

        return request
                .param("licensePlate", licensePlate)
                .param("insurance", "true")
                .param("brand", "Test Brand")
                .param("type", "Sedan")
                .param("manufacturingYear", "2025")

                .param("dimensions.vehicleMass", "1500")
                .param("dimensions.vehicleLength", "4.5")
                .param("dimensions.vehicleWidth", "1.8")

                .param("engine.engineSize", "2000")
                .param("engine.horsePower", "150")
                .param("engine.rpm", "6000")
                .param("engine.engineCode", "TEST-ENGINE")
                .param("engine.starterEngineKW", "1.5")
                .param("engine.mileage", "0")

                .param("emissions.emissionsClass", "EURO 6")
                .param("emissions.co2", "120")
                .param("emissions.parkedDecibels", "70")

                .param("fuelTank.fuelType", "Gasoline")
                .param("fuelTank.tankCapacity", "50")

                .param("chassis.chassisCode", "TEST-CHASSIS")
                .param("chassis.axleWidth", "1.6")
                .param("chassis.numberOfAxles", "2")
                .param("chassis.maximumWeightOnAxles", "2000");

    }
}

