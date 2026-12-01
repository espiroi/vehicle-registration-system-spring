package demo.example.demo.controller;

import demo.example.demo.model.Automobile;
import demo.example.demo.service.AutomobileService;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.Optional;

@Controller
public class AutomobileController {

    private final AutomobileService automobileService;

    // Constructor injection
    public AutomobileController(AutomobileService automobileService) {
        this.automobileService = automobileService;
    }

    // Display all automobiles
    @GetMapping("/automobiles")
    public String listAutomobiles(Model model) {

        model.addAttribute("automobiles",
                automobileService.getAllAutomobiles());

        return "automobiles/list";
    }

    // Display the registration form
    @GetMapping("/automobiles/new")
    public String showRegistrationForm(Model model) {

        model.addAttribute("automobile", new Automobile());
        model.addAttribute("formAction", "/automobiles");

        return "automobiles/form";
    }

    // Save a new automobile
    @PostMapping("/automobiles")
    public String saveAutomobile(
            @Valid @ModelAttribute("automobile") Automobile automobile,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/automobiles");
            return "automobiles/form";
        }

        automobileService.saveAutomobile(automobile);
        return "redirect:/automobiles";
    }

    @PostMapping("/automobiles/delete/{licensePlate}")
    public String deleteAutomobile(@PathVariable String licensePlate) {

        automobileService.deleteAutomobile(licensePlate);

        return "redirect:/automobiles";
    }

    // Display an existing automobile in the registration form
    @GetMapping("/automobiles/edit/{licensePlate}")
    public String editAutomobile(
            @PathVariable String licensePlate,
            Model model) {

        Optional<Automobile> automobile =
                automobileService.getAutomobileByLicensePlate(licensePlate);

        if (automobile.isEmpty()) {
            return "redirect:/automobiles";
        }

        model.addAttribute("automobile", automobile.get());
        model.addAttribute("formAction",
                "/automobiles/update/" + licensePlate);

        return "automobiles/form";
    }

    // Save the updated automobile

    @PostMapping("/automobiles/update/{licensePlate}")
    public String updateAutomobile(
            @PathVariable String licensePlate,
            @Valid @ModelAttribute("automobile") Automobile automobile,
            BindingResult result,
            Model model) {

        // Preserve the original primary key
        automobile.setLicensePlate(licensePlate);

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/automobiles/update/" + licensePlate);
            return "automobiles/form";
        }

        automobileService.saveAutomobile(automobile);

        return "redirect:/automobiles";
    }

}
