import java.util.Scanner;

/**
 * MIP Homework 1
 * Fitness Center Management App
 */
public class Main {
    private static FitnessCenterService service = new FitnessCenterService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-populate with some data for testing
        initializeData();

        while (true) {
            printMenu();
            int choice = -1;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (Exception e) {
                System.out.println("Error: Please enter a valid number.");
                scanner.nextLine(); // clear buffer
                continue;
            }

            switch (choice) {
                case 1:
                    addTrainingType();
                    break;
                case 2:
                    addTrainer();
                    break;
                case 3:
                    addSubscription();
                    break;
                case 4:
                    displaySubscriptions();
                    break;
                case 5:
                    service.generateReport();
                    break;
                case 6:
                    System.out.println("Ieșire din aplicație.");
                    return;
                default:
                    System.out.println("Alegere invalidă. Vă rugăm să încercați din nou.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Meniu FitZone+ ---");
        System.out.println("1. Adaugă Tip Antrenament");
        System.out.println("2. Adaugă Antrenor");
        System.out.println("3. Adaugă Abonament");
        System.out.println("4. Afișează Abonamente");
        System.out.println("5. Generează Raport");
        System.out.println("6. Ieșire");
        System.out.print("Introduceți alegerea dumneavoastră: ");
    }

    private static void initializeData() {
         TrainingType yoga = new TrainingType("Yoga", IntensityLevel.USOR, 100);
        TrainingType crossfit = new TrainingType("CrossFit", IntensityLevel.GREU, 150);
        TrainingType pilates = new TrainingType("Pilates", IntensityLevel.MEDIU, 120);

        service.addTrainingType(yoga);
        service.addTrainingType(crossfit);
        service.addTrainingType(pilates);

        service.addTrainer(new PermanentTrainer("Maria Popescu", yoga, 5000));
        service.addTrainer(new ExternalCollaborator("Alex Baitoc", crossfit, 50));
        service.addTrainer(new PermanentTrainer("Ana Stefanescu", pilates, 5500));
    }

    private static void addTrainingType() {
        System.out.print("Introduceți numele antrenamentului: ");
        String name = scanner.nextLine();

        System.out.print("Introduceți nivelul de intensitate (USOR, MEDIU, GREU): ");
        IntensityLevel intensity = IntensityLevel.valueOf(scanner.nextLine().toUpperCase());

        System.out.print("Introduceți prețul de bază: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        service.addTrainingType(new TrainingType(name, intensity, price));
        System.out.println("Tipul de antrenament a fost adăugat cu succes.");
    }

    private static void addTrainer() {
        System.out.print("Introduceți numele antrenorului: ");
        String name = scanner.nextLine();

        System.out.println("Tipuri de antrenament disponibile:");
        for (int i = 0; i < service.getTrainingTypes().size(); i++) {
            System.out.println((i + 1) + ". " + service.getTrainingTypes().get(i).getName());
        }
        System.out.print("Alegeți specialitatea (număr): ");
        int specialtyIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        TrainingType specialty = service.getTrainingTypes().get(specialtyIndex);

        System.out.print("Antrenorul este angajat permanent sau colaborator extern? (permanent/extern): ");
        String type = scanner.nextLine();

        if ("permanent".equalsIgnoreCase(type)) {
            System.out.print("Introduceți salariul de bază: ");
            double salary = scanner.nextDouble();
            scanner.nextLine();
            service.addTrainer(new PermanentTrainer(name, specialty, salary));
        } else {
            System.out.print("Introduceți tariful orar: ");
            double rate = scanner.nextDouble();
            scanner.nextLine();
            service.addTrainer(new ExternalCollaborator(name, specialty, rate));
        }
        System.out.println("Antrenorul a fost adăugat cu succes.");
    }

    private static void addSubscription() {
        System.out.print("Introduceți numele clientului: ");
        String customerName = scanner.nextLine();

        System.out.println("Tipuri de antrenament disponibile:");
        for (int i = 0; i < service.getTrainingTypes().size(); i++) {
            System.out.println((i + 1) + ". " + service.getTrainingTypes().get(i).getName());
        }
        System.out.print("Alegeți tipul de antrenament (număr): ");
        int trainingIndex = scanner.nextInt() - 1;
        scanner.nextLine();
        TrainingType trainingType = service.getTrainingTypes().get(trainingIndex);

        System.out.print("Introduceți tipul de abonament (standard/premium): ");
        String subType = scanner.nextLine();

        if ("premium".equalsIgnoreCase(subType)) {
            service.addSubscription(new PremiumSubscription(customerName, trainingType));
        } else {
            service.addSubscription(new StandardSubscription(customerName, trainingType));
        }
        System.out.println("Abonamentul a fost adăugat cu succes.");
    }

    private static void displaySubscriptions() {
        System.out.println("\n--- Abonamente Curente ---");
        if (service.getSubscriptions().isEmpty()) {
            System.out.println("Niciun abonament de afișat.");
            return;
        }
        for (Subscription sub : service.getSubscriptions()) {
            String subType = sub instanceof PremiumSubscription ? "Premium" : "Standard";
            System.out.println("Client: " + sub.getCustomerName() +
                    ", Antrenament: " + sub.getTrainingType().getName() +
                    ", Tip: " + subType +
                    ", Preț: " + sub.calculatePrice());
        }
    }
}
