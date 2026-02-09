import java.util.ArrayList;
import java.util.List;

public class FitnessCenterService {
    private List<TrainingType> trainingTypes = new ArrayList<>();
    private List<Trainer> trainers = new ArrayList<>();
    private List<Subscription> subscriptions = new ArrayList<>();

    public void addTrainingType(TrainingType trainingType) {
        trainingTypes.add(trainingType);
    }

    public List<TrainingType> getTrainingTypes() {
        return trainingTypes;
    }

    public void addTrainer(Trainer trainer) {
        trainers.add(trainer);
    }

    public List<Trainer> getTrainers() {
        return trainers;
    }

    public void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    public List<Subscription> getSubscriptions() {
        return subscriptions;
    }

    public void generateReport() {
        System.out.println("--- Raport Sala de Fitness ---");
        System.out.println("Tipuri de Antrenament și Antrenori Disponibili:");

        // List all trainings and find matching trainers
        for (TrainingType type : trainingTypes) {
            System.out.println("\nAntrenament: " + type.getName() + " (" + type.getIntensityLevel() + ")");
            System.out.println("  Preț de bază: " + type.getBasePrice() + " RON");
            System.out.println("  Antrenori pentru această specialitate:");
            boolean foundTrainer = false;
            for (Trainer trainer : trainers) {
                if (trainer.getSpecialty().getName().equals(type.getName())) {
                    System.out.println("    - " + trainer.getName() +
                        (trainer instanceof PermanentTrainer ? " (Permanent)" : " (Colaborator Extern)"));
                    foundTrainer = true;
                }
            }
            if (!foundTrainer) {
                System.out.println("    Niciun antrenor disponibil pentru acest tip de antrenament.");
            }
        }

        System.out.println("\nAbonamente Active:");
        for (Subscription sub : subscriptions) {
            System.out.println("  Client: " + sub.getCustomerName());
            System.out.println("    Tip Abonament: " + (sub instanceof PremiumSubscription ? "Premium" : "Standard"));
            System.out.println("    Antrenament: " + sub.getTrainingType().getName());
            System.out.println("    Preț Total: " + sub.calculatePrice() + " RON");
        }

        System.out.println("\n--- Sfârșitul Raportului ---");
    }
}
