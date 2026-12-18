public class Employee {

    static class Employe {
        private static int nextEmployeeId = 1001;
        private static int totalEmployees = 0;

        private final int employeeId;
        private String name;
        private double salary;

        public Employe(String name, double salary) {
            this.employeeId = nextEmployeeId++;
            this.name = name;
            this.salary = salary;
            totalEmployees++;
        }

        public int getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        public static int getTotalEmployees() {
            return totalEmployees;
        }

        public static void displayTotalEmployees() {
            System.out.println("Total Employees in Organization: " + totalEmployees);
        }

        public void displayDetails() {
            System.out.printf("ID: %d | Name: %-15s | Salary: %.2f%n", employeeId, name, salary);
        }
    }

    public static void main(String[] args) {
        Employe emp1 = new Employe("Ananya Sharma", 65000.00);
        Employe emp2 = new Employe("Rohan Verma", 72000.50);
        Employe emp3 = new Employe("Meera Nair", 58500.00);
        Employe emp4 = new Employe("Karthik Iyer", 81000.75);
        Employe emp5 = new Employe("Priya Menon", 69000.00);

        System.out.println("--- Employee Records ---");
        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
        emp4.displayDetails();
        emp5.displayDetails();

        System.out.println();
        // Accessed directly on the class without needing any Employe instance
        Employe.displayTotalEmployees();
    }
}