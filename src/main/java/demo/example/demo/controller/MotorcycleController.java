package demo.example.demo.controller;

import demo.example.demo.model.Motorcycle;
import demo.example.demo.service.MotorcycleService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.Optional;

@Controller
public class MotorcycleController {

    private final MotorcycleService motorcycleService;

    public MotorcycleController(MotorcycleService motorcycleService) {
        this.motorcycleService = motorcycleService;
    }

    // Display all registered motorcycles
    @GetMapping("/motorcycles")
    public String listMotorcycles(Model model) {

        model.addAttribute("motorcycles",
                motorcycleService.getAllMotorcycles());

        return "motorcycles/list";
    }

    // Display the motorcycle registration form
    @GetMapping("/motorcycles/new")
    public String showRegistrationForm(Model model) {

        model.addAttribute("motorcycle", new Motorcycle());
        model.addAttribute("formAction", "/motorcycles");

        return "motorcycles/form";
    }

    // Save a new motorcycle
    @PostMapping("/motorcycles")
    public String saveMotorcycle(
            @Valid @ModelAttribute("motorcycle") Motorcycle motorcycle,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/motorcycles");
            return "motorcycles/form";
        }

        motorcycleService.saveMotorcycle(motorcycle);
        return "redirect:/motorcycles";
    }


    // Display an existing motorcycle in the registration form
    @GetMapping("/motorcycles/edit/{id}")
    public String editMotorcycle(
            @PathVariable Long id,
            Model model) {

        Optional<Motorcycle> motorcycle =
                motorcycleService.getMotorcycleById(id);

        if (motorcycle.isEmpty()) {
            return "redirect:/motorcycles";
        }

        model.addAttribute("motorcycle", motorcycle.get());
        model.addAttribute("formAction", "/motorcycles/update/" + id);

        return "motorcycles/form";
    }

    // Save the updated motorcycle

    @PostMapping("/motorcycles/update/{id}")
    public String updateMotorcycle(
            @PathVariable Long id,
            @Valid @ModelAttribute("motorcycle") Motorcycle motorcycle,
            BindingResult result,
            Model model) {

        // Preserve the original database ID
        motorcycle.setId(id);

        if (result.hasErrors()) {
            model.addAttribute("formAction", "/motorcycles/update/" + id);
            return "motorcycles/form";
        }

        motorcycleService.saveMotorcycle(motorcycle);

        return "redirect:/motorcycles";
    }


    @PostMapping("/motorcycles/delete/{id}")
    public String deleteMotorcycle(@PathVariable Long id) {

        motorcycleService.deleteMotorcycle(id);

        return "redirect:/motorcycles";
    }

}

