public class Q1EmployeePayroll {
    static class Employee {
        int id; String name; double basicSalary;
        Employee() { this(0, "Not assigned", 0); }
        Employee(int id, String name, double basicSalary) {
            this.id = id; this.name = name; this.basicSalary = basicSalary;
        }
        void display() { System.out.printf("ID: %d, Name: %s, Basic salary: %.2f%n", id, name, basicSalary); }
    }
    static class Manager extends Employee {
        double bonusPercentage; int teamSize;
        Manager() { super(); }
        Manager(int id, String name, double basicSalary, double bonusPercentage, int teamSize) {
            super(id, name, basicSalary);
            this.bonusPercentage = bonusPercentage; this.teamSize = teamSize;
        }
        double totalSalary() { return basicSalary * (1 + bonusPercentage / 100); }
        @Override void display() {
            super.display();
            System.out.printf("Bonus: %.1f%%, Team size: %d, Total salary: %.2f%n", bonusPercentage, teamSize, totalSalary());
        }
    }
    public static void main(String[] args) {
        Manager complete = new Manager(101, "Asha", 50000, 20, 8);
        Manager pending = new Manager();
        complete.display(); pending.display();
        pending.id = 102; pending.name = "Ravi"; pending.basicSalary = 40000;
        pending.bonusPercentage = 10; pending.teamSize = 4;
        System.out.println("After details arrive:"); pending.display();
    }
}