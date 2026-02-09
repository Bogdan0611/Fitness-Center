public class ExternalCollaborator extends Trainer {
    private double hourlyRate;

    public ExternalCollaborator(String name, TrainingType specialty, double hourlyRate) {
        super(name, specialty);
        this.hourlyRate = hourlyRate;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }
}
