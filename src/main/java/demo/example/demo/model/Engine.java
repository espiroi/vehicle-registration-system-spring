
package demo.example.demo.model;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Positive;

@Embeddable
public class Engine {

    @Positive(message = "Engine size must be greater than zero.")
    private double engineSize;

    @Positive(message = "Horse power must be greater than zero.")
    private int horsePower;

    @Positive(message = "RPM must be greater than zero.")
    private int rpm;


    private String engineCode;
    private String starterEngineKW;

    @PositiveOrZero(message = "Mileage cannot be negative.")
    private double mileage;

    // Required by JPA
    public Engine() {
    }

    // Getters

    public double getEngineSize() {
        return engineSize;
    }

    public int getHorsePower() {
        return horsePower;
    }

    public int getRpm() {
        return rpm;
    }

    public String getEngineCode() {
        return engineCode;
    }

    public String getStarterEngineKW() {
        return starterEngineKW;
    }

    public double getMileage() {
        return mileage;
    }

    // Setters

    public void setEngineSize(double engineSize) {
        this.engineSize = engineSize;
    }

    public void setHorsePower(int horsePower) {
        this.horsePower = horsePower;
    }

    public void setRpm(int rpm) {
        this.rpm = rpm;
    }

    public void setEngineCode(String engineCode) {
        this.engineCode = engineCode;
    }

    public void setStarterEngineKW(String starterEngineKW) {
        this.starterEngineKW = starterEngineKW;
    }

    public void setMileage(double mileage) {
        this.mileage = mileage;
    }
}
