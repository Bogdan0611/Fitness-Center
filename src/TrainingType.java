public class TrainingType {
    private String name;
    private IntensityLevel intensityLevel;
    private double basePrice;

    public TrainingType(String name, IntensityLevel intensityLevel, double basePrice) {
        this.name = name;
        this.intensityLevel = intensityLevel;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public IntensityLevel getIntensityLevel() {
        return intensityLevel;
    }

    public double getBasePrice() {
        return basePrice;
    }
}
