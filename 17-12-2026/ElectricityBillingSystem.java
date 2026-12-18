public class ElectricityBillingSystem {

    static class Consumer {
        private static double pricePerUnit = 5.50;

        private final int consumerNumber;
        private double unitsConsumed;

        public Consumer(int consumerNumber, double unitsConsumed) {
            if (unitsConsumed < 0) {
                throw new IllegalArgumentException("Units consumed cannot be negative.");
            }
            this.consumerNumber = consumerNumber;
            this.unitsConsumed = unitsConsumed;
        }

        // Calculates bill amount for any unit count without needing a Consumer object
        public static double calculateBillForUnits(double units) {
            if (units < 0) {
                throw new IllegalArgumentException("Units cannot be negative.");
            }
            return units * pricePerUnit;
        }

        // Revises the tariff for all consumers across the board
        public static void revisePricePerUnit(double newPricePerUnit) {
            if (newPricePerUnit < 0) {
                throw new IllegalArgumentException("Price per unit cannot be negative.");
            }
            pricePerUnit = newPricePerUnit;
        }

        public static double getPricePerUnit() {
            return pricePerUnit;
        }

        public int getConsumerNumber() {
            return consumerNumber;
        }

        public double getUnitsConsumed() {
            return unitsConsumed;
        }

        public void addUnits(double additionalUnits) {
            if (additionalUnits < 0) {
                throw new IllegalArgumentException("Additional units cannot be negative.");
            }
            this.unitsConsumed += additionalUnits;
        }

        public double getBillAmount() {
            return calculateBillForUnits(this.unitsConsumed);
        }

        public void displayBill() {
            System.out.printf("Consumer No: %d | Units: %.1f | Rate: ₹%.2f/unit | Bill: ₹%.2f%n",
                    consumerNumber, unitsConsumed, pricePerUnit, getBillAmount());
        }
    }

    public static void main(String[] args) {
        // Standalone tariff calculation without any Consumer instance
        System.out.printf("Standalone bill for 150 units at ₹%.2f/unit: ₹%.2f%n%n",
                Consumer.getPricePerUnit(), Consumer.calculateBillForUnits(150));

        Consumer c1 = new Consumer(101, 120);
        Consumer c2 = new Consumer(102, 245.5);
        Consumer c3 = new Consumer(103, 80);

        System.out.println("--- Bills Before Tariff Revision ---");
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        // Revise rate across all consumers
        Consumer.revisePricePerUnit(6.75);

        System.out.printf("%n--- Bills After Tariff Revision (₹%.2f/unit) ---%n",
                Consumer.getPricePerUnit());
        c1.displayBill();
        c2.displayBill();
        c3.displayBill();

        System.out.printf("%nStandalone bill for 150 units at revised rate: ₹%.2f%n",
                Consumer.calculateBillForUnits(150));
    }
}