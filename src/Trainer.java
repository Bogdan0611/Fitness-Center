public abstract class Trainer {
    protected String name;
    protected TrainingType specialty;

    public Trainer(String name, TrainingType specialty) {
        this.name = name;
        this.specialty = specialty;
    }

    public String getName() {
        return name;
    }

    public TrainingType getSpecialty() {
        return specialty;
    }
}
