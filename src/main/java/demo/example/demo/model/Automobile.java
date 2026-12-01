
package demo.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity
@Table(name = "Automobiles")
@Inheritance(strategy = InheritanceType.JOINED)
public class Automobile extends Vehicle {

    @Id
    @Column(name = "license_plate")
    @NotBlank(message = "License plate is required.")
    private String licensePlate;

    private boolean insurance;
    private String brand;
    private String type;

    @Min(value = 1886, message = "Manufacturing year must be 1886 or later.")
    @Max(value = 2026, message = "Manufacturing year cannot be in the future.")
    private int manufacturingYear;

    // Required by JPA
    public Automobile() {
        super();
    }

    // Constructor
    public Automobile(
            String licensePlate,
            boolean insurance,
            String brand,
            String type,
            int manufacturingYear,
            VehicleDimensions dimensions,
            Engine engine,
            Emissions emissions,
            FuelTank fuelTank,
            Chassis chassis) {

        super(dimensions, engine, emissions, fuelTank, chassis);

        this.licensePlate = licensePlate;
        this.insurance = insurance;
        this.brand = brand;
        this.type = type;
        this.manufacturingYear = manufacturingYear;
    }

    // Getters

    public String getLicensePlate() {
        return licensePlate;
    }

    public boolean getInsurance() {
        return insurance;
    }

    public String getBrand() {
        return brand;
    }

    public String getType() {
        return type;
    }

    public int getManufacturingYear() {
        return manufacturingYear;
    }

    // Setters

    public void setInsurance(boolean insurance) {
        this.insurance = insurance;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setManufacturingYear(int manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }
}
