public abstract class Subscription {
    protected String customerName;
    protected TrainingType trainingType;

    public Subscription(String customerName, TrainingType trainingType) {
        this.customerName = customerName;
        this.trainingType = trainingType;
    }

    public String getCustomerName() {
        return customerName;
    }

    public TrainingType getTrainingType() {
        return trainingType;
    }

    public abstract double calculatePrice();
}
