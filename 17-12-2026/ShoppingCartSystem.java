public class ShoppingCartSystem {

    static class Customer {
        private static int totalProductsAcrossAllCustomers = 0;

        private final String customerName;
        private int cartProductCount;

        public Customer(String customerName) {
            this.customerName = customerName;
            this.cartProductCount = 0;
        }

        // Adds a single product to this customer's cart and updates the global count
        public void addProduct() {
            addProducts(1);
        }

        // Adds a specified quantity of products to this customer's cart and updates the global count
        public void addProducts(int quantity) {
            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than zero.");
            }
            this.cartProductCount += quantity;
            totalProductsAcrossAllCustomers += quantity;
        }

        public String getCustomerName() {
            return customerName;
        }

        public int getCartProductCount() {
            return cartProductCount;
        }

        public void displayCartDetails() {
            System.out.println("Customer: " + customerName + " | Products in Cart: " + cartProductCount);
        }

        // Accessible directly on the Customer class without referencing any specific customer object
        public static int getTotalProductsAcrossAllCustomers() {
            return totalProductsAcrossAllCustomers;
        }

        public static void displayTotalProductsAcrossAllCustomers() {
            System.out.println("Total Products Added Across All Customers: " + totalProductsAcrossAllCustomers);
        }
    }

    public static void main(String[] args) {
        Customer c1 = new Customer("Aarav Krishnan");
        Customer c2 = new Customer("Diya Patel");
        Customer c3 = new Customer("Vikram Sethi");

        c1.addProducts(3);
        c1.addProduct();

        c2.addProducts(2);

        c3.addProducts(5);
        c3.addProducts(2);

        System.out.println("--- Individual Cart Details ---");
        c1.displayCartDetails();
        c2.displayCartDetails();
        c3.displayCartDetails();

        System.out.println();
        Customer.displayTotalProductsAcrossAllCustomers();
    }
}