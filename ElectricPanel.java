public class ElectricPanel {
    private String panelId;

    public ElectricPanel(String panelId) {
        this.panelId = panelId;
    }

    public void payForCharging(String customerId, double amount, PaymentMethod paymentMethod) {
        // Logic to process payment for charging
        System.out.println("Payment of " + amount + " received from customer " + customerId + " via " + paymentMethod);
    }

    public void startCharging(String vehicleId) {
        // Logic to start charging the vehicle
        System.out.println("Charging started for vehicle " + vehicleId + " at panel " + panelId);
    }

    public void stopCharging(String vehicleId) {
        // Logic to stop charging the vehicle
        System.out.println("Charging stopped for vehicle " + vehicleId + " at panel " + panelId);
    }
}

