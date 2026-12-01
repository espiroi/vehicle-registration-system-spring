package demo.example.demo.model;

import jakarta.persistence.Embedded;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.Valid;

@MappedSuperclass
public abstract class Vehicle {

    @Embedded
    @Valid
    protected VehicleDimensions dimensions;

    @Embedded
    @Valid
    protected Engine engine;

    @Embedded
    @Valid
    protected Emissions emissions;

    @Embedded
    @Valid
    protected FuelTank fuelTank;

    @Embedded
    @Valid
    protected Chassis chassis;

    // Required by JPA
    public Vehicle() {
        this.dimensions = new VehicleDimensions();
        this.engine = new Engine();
        this.emissions = new Emissions();
        this.fuelTank = new FuelTank();
        this.chassis = new Chassis();
    }

    // Constructor
    public Vehicle(
            VehicleDimensions dimensions,
            Engine engine,
            Emissions emissions,
            FuelTank fuelTank,
            Chassis chassis) {

        this.dimensions = dimensions;
        this.engine = engine;
        this.emissions = emissions;
        this.fuelTank = fuelTank;
        this.chassis = chassis;
    }

    // Getters

    public VehicleDimensions getDimensions() {
        return dimensions;
    }

    public Engine getEngine() {
        return engine;
    }

    public Emissions getEmissions() {
        return emissions;
    }

    public FuelTank getFuelTank() {
        return fuelTank;
    }

    public Chassis getChassis() {
        return chassis;
    }

    // Setters

    public void setDimensions(VehicleDimensions dimensions) {
        this.dimensions = dimensions;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void setEmissions(Emissions emissions) {
        this.emissions = emissions;
    }

    public void setFuelTank(FuelTank fuelTank) {
        this.fuelTank = fuelTank;
    }

    public void setChassis(Chassis chassis) {
        this.chassis = chassis;
    }
}



