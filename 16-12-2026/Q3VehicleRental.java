public class Q3VehicleRental {
    static class Vehicle {
        String registrationNumber, brand; double rentPerDay;
        Vehicle() { this("Pending", "Pending", 0); }
        Vehicle(String registrationNumber, String brand, double rentPerDay) {
            System.out.println("Building Vehicle");
            this.registrationNumber = registrationNumber; this.brand = brand; this.rentPerDay = rentPerDay;
        }
        Vehicle(Vehicle other) { this(other.registrationNumber, other.brand, other.rentPerDay); }
        double rent(int days) { if (days < 0) throw new IllegalArgumentException("Negative days"); return days * rentPerDay; }
    }
    static class Car extends Vehicle {
        int seats; boolean ac;
        Car() { this("Pending", "Pending", 0, 0, false); }
        Car(String registrationNumber, String brand, double rentPerDay, int seats, boolean ac) {
            super(registrationNumber, brand, rentPerDay);
            System.out.println("Building Car"); this.seats = seats; this.ac = ac;
        }
        Car(Car other) {
            super(other);
            System.out.println("Building cloned Car"); seats = other.seats; ac = other.ac;
        }
        @Override double rent(int days) { return super.rent(days) * (ac ? 1.10 : 1); }
    }
    public static void main(String[] args) {
        Car full = new Car("KA01AB1234", "Honda", 1000, 5, true);
        Car placeholder = new Car();
        Car branchCopy = new Car(full);
        System.out.printf("Full: %.2f, placeholder: %.2f, clone: %.2f%n", full.rent(3), placeholder.rent(3), branchCopy.rent(3));
    }
}