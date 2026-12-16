public class Q5OnlineShoppingProductChain {
    static class Product {
        int id; String name; double price;
        Product(int id, String name, double price) { this.id = id; this.name = name; this.price = price; }
        double finalPrice() { return price; } // Start with the listed price.
    }
    static class ElectronicProduct extends Product {
        int warrantyMonths; String brand;
        ElectronicProduct(int id, String name, double price, int warrantyMonths, String brand) {
            super(id, name, price); this.warrantyMonths = warrantyMonths; this.brand = brand;
        }
        @Override double finalPrice() { return super.finalPrice() * 1.18; } // Add 18% GST.
    }
    static class Smartphone extends ElectronicProduct {
        int ramGB, storageGB, batteryMAh; double exchangeDiscount;
        Smartphone(int id, String name, double price, int warrantyMonths, String brand,
                   int ramGB, int storageGB, int batteryMAh, double exchangeDiscount) {
            super(id, name, price, warrantyMonths, brand);
            this.ramGB = ramGB; this.storageGB = storageGB; this.batteryMAh = batteryMAh;
            this.exchangeDiscount = exchangeDiscount;
        }
        @Override double finalPrice() { return Math.max(0, super.finalPrice() - exchangeDiscount); } // Subtract flat exchange discount after GST.
    }
    public static void main(String[] args) {
        Smartphone phone = new Smartphone(1, "Model X", 20000, 12, "Example", 8, 128, 5000, 2000);
        System.out.printf("%s final price: ₹%.2f%n", phone.name, phone.finalPrice());
    }
}
