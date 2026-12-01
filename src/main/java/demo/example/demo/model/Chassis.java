package demo.example.demo.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Embeddable
public class Chassis {

    private String chassisCode;
    @Positive(message = "Axle width must be greater than zero.")
    private double axleWidth;

    @Positive(message = "Number of axles must be greater than zero.")
    private int numberOfAxles;

    @Positive(message = "Maximum weight on axles must be greater than zero.")
    private double maximumWeightOnAxles;

    // Required by JPA
    public Chassis() {
    }

    // Getters

    public String getChassisCode() {
        return chassisCode;
    }

    public double getAxleWidth() {
        return axleWidth;
    }

    public int getNumberOfAxles() {
        return numberOfAxles;
    }

    public double getMaximumWeightOnAxles() {
        return maximumWeightOnAxles;
    }

    // Setters

    public void setChassisCode(String chassisCode) {
        this.chassisCode = chassisCode;
    }

    public void setAxleWidth(double axleWidth) {
        this.axleWidth = axleWidth;
    }

    public void setNumberOfAxles(int numberOfAxles) {
        this.numberOfAxles = numberOfAxles;
    }

    public void setMaximumWeightOnAxles(double maximumWeightOnAxles) {
        this.maximumWeightOnAxles = maximumWeightOnAxles;
    }
}
