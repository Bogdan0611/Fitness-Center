public class PremiumSubscription extends Subscription {
    // 15% discount for premium members
    private static final double DISCOUNT_RATE = 0.15;

    public PremiumSubscription(String customerName, TrainingType trainingType) {
        super(customerName, trainingType);
    }

    @Override
    public double calculatePrice() {
        double basePrice = trainingType.getBasePrice();
        return basePrice - (basePrice * DISCOUNT_RATE);
    }
}
