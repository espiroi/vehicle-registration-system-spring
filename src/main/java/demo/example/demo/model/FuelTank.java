
package demo.example.demo.model;
import jakarta.validation.constraints.Positive;
import jakarta.persistence.Embeddable;

@Embeddable
public class FuelTank {

    private String fuelType;

    @Positive(message = "Tank capacity must be greater than zero.")
    private double tankCapacity;

    // Required by JPA
    public FuelTank() {
    }

    // Getters

    public String getFuelType() {
        return fuelType;
    }

    public double getTankCapacity() {
        return tankCapacity;
    }

    // Setters

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public void setTankCapacity(double tankCapacity) {
        this.tankCapacity = tankCapacity;
    }
}
