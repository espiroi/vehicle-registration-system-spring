package demo.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "Motorcycles")
public class Motorcycle extends Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Database-generated identifier

    @Positive(message = "Mass-power ratio must be greater than zero.")
    private double massPowerRatio;

    // Required by JPA
    public Motorcycle() {
        super();
    }

    // Constructor
    public Motorcycle(
            double massPowerRatio,
            VehicleDimensions dimensions,
            Engine engine,
            Emissions emissions,
            FuelTank fuelTank,
            Chassis chassis) {

        super(dimensions, engine, emissions, fuelTank, chassis);
        this.massPowerRatio = massPowerRatio;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public double getMassPowerRatio() {
        return massPowerRatio;
    }

    // Setters

    public void setId(Long id) {
        this.id = id;
    }

    public void setMassPowerRatio(double massPowerRatio) {
        this.massPowerRatio = massPowerRatio;
    }
}
