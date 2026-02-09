public class StandardSubscription extends Subscription {
    public StandardSubscription(String customerName, TrainingType trainingType) {
        super(customerName, trainingType);
    }

    @Override
    public double calculatePrice() {
        return trainingType.getBasePrice();
    }
}
