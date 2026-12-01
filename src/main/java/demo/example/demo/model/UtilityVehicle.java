
package demo.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "UtilityVehicles")
@PrimaryKeyJoinColumn(name = "license_plate")
public class UtilityVehicle extends Automobile {

    @PositiveOrZero(message = "Number of standing seats cannot be negative.")
    private int numberOfSeatsStanding;

    // Required by JPA
    public UtilityVehicle() {
        super();
    }

    // Constructor
    public UtilityVehicle(
            String licensePlate,
            boolean insurance,
            String brand,
            String type,
            int manufacturingYear,
            int numberOfSeatsStanding,
            VehicleDimensions dimensions,
            Engine engine,
            Emissions emissions,
            FuelTank fuelTank,
            Chassis chassis) {

        super(
                licensePlate,
                insurance,
                brand,
                type,
                manufacturingYear,
                dimensions,
                engine,
                emissions,
                fuelTank,
                chassis
        );

        this.numberOfSeatsStanding = numberOfSeatsStanding;
    }

    // Getter

    public int getNumberOfSeatsStanding() {
        return numberOfSeatsStanding;
    }

    // Setter

    public void setNumberOfSeatsStanding(int numberOfSeatsStanding) {
        this.numberOfSeatsStanding = numberOfSeatsStanding;
    }
}
