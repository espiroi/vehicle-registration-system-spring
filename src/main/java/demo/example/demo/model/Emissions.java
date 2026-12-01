package demo.example.demo.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.PositiveOrZero;

@Embeddable
public class Emissions {

    private String emissionsClass;

    @PositiveOrZero(message = "CO2 emissions cannot be negative.")
    private double co2;

    @PositiveOrZero(message = "Parked noise level cannot be negative.")
    private double parkedDecibels;

    // Required by JPA
    public Emissions() {
    }

    // Getters

    public String getEmissionsClass() {
        return emissionsClass;
    }

    public double getCo2() {
        return co2;
    }

    public double getParkedDecibels() {
        return parkedDecibels;
    }

    // Setters

    public void setEmissionsClass(String emissionsClass) {
        this.emissionsClass = emissionsClass;
    }

    public void setCo2(double co2) {
        this.co2 = co2;
    }

    public void setParkedDecibels(double parkedDecibels) {
        this.parkedDecibels = parkedDecibels;
    }
}
