
package demo.example.demo.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Positive;

@Embeddable
public class VehicleDimensions {

    @Positive(message = "Vehicle mass must be greater than zero.")
    private double vehicleMass;

    @Positive(message = "Vehicle length must be greater than zero.")
    private double vehicleLength;

    @Positive(message = "Vehicle width must be greater than zero.")
    private double vehicleWidth;

    // Required by JPA
    public VehicleDimensions() {
    }

    // Getters

    public double getVehicleMass() {
        return vehicleMass;
    }

    public double getVehicleLength() {
        return vehicleLength;
    }

    public double getVehicleWidth() {
        return vehicleWidth;
    }

    // Setters

    public void setVehicleMass(double vehicleMass) {
        this.vehicleMass = vehicleMass;
    }

    public void setVehicleLength(double vehicleLength) {
        this.vehicleLength = vehicleLength;
    }

    public void setVehicleWidth(double vehicleWidth) {
        this.vehicleWidth = vehicleWidth;
    }
}
