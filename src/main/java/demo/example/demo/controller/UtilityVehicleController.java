
package demo.example.demo.controller;

import demo.example.demo.model.UtilityVehicle;
import demo.example.demo.service.UtilityVehicleService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import java.util.Optional;

@Controller
public class UtilityVehicleController {

    private final UtilityVehicleService utilityVehicleService;

    public UtilityVehicleController(UtilityVehicleService utilityVehicleService) {
        this.utilityVehicleService = utilityVehicleService;
    }

    // Display all registered utility vehicles
    @GetMapping("/utility-vehicles")
    public String listUtilityVehicles(Model model) {

        model.addAttribute("utilityVehicles",
                utilityVehicleService.getAllUtilityVehicles());

        return "utility-vehicles/list";
    }

    // Display the utility vehicle registration form
    @GetMapping("/utility-vehicles/new")
    public String showRegistrationForm(Model model) {

        model.addAttribute("utilityVehicle", new UtilityVehicle());
        model.addAttribute("formAction", "/utility-vehicles");

        return "utility-vehicles/form";
    }

    // Save a new utility vehicle
    @PostMapping("/utility-vehicles")
    public String saveUtilityVehicle(
            @Valid @ModelAttribute("utilityVehicle") UtilityVehicle utilityVehicle,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/utility-vehicles");
            return "utility-vehicles/form";
        }

        utilityVehicleService.saveUtilityVehicle(utilityVehicle);
        return "redirect:/utility-vehicles";
    }

    @GetMapping("/utility-vehicles/edit/{licensePlate}")
    public String editUtilityVehicle(
            @PathVariable String licensePlate, Model model) {

        Optional<UtilityVehicle> utilityVehicle =
                utilityVehicleService.getUtilityVehicleByLicensePlate(licensePlate);

        if (utilityVehicle.isEmpty()) {
            return "redirect:/utility-vehicles";
        }

        model.addAttribute("utilityVehicle", utilityVehicle.get());
        model.addAttribute("formAction",
                "/utility-vehicles/update/" + licensePlate);

        return "utility-vehicles/form";
    }


    @PostMapping("/utility-vehicles/update/{licensePlate}")
    public String updateUtilityVehicle(
            @PathVariable String licensePlate,
            @Valid @ModelAttribute("utilityVehicle") UtilityVehicle utilityVehicle,
            BindingResult result,
            Model model) {

        // Preserve the original primary key
        utilityVehicle.setLicensePlate(licensePlate);

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/utility-vehicles/update/" + licensePlate);
            return "utility-vehicles/form";
        }

        utilityVehicleService.saveUtilityVehicle(utilityVehicle);

        return "redirect:/utility-vehicles";
    }


    @PostMapping("/utility-vehicles/delete/{licensePlate}")
    public String deleteUtilityVehicle(@PathVariable String licensePlate) {

        utilityVehicleService.deleteUtilityVehicle(licensePlate);

        return "redirect:/utility-vehicles";
    }
}
