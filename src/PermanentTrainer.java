public class PermanentTrainer extends Trainer {
    private double baseSalary;

    public PermanentTrainer(String name, TrainingType specialty, double baseSalary) {
        super(name, specialty);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}
