class Employee {
    int id;
    String name;
    double salary;

    Employee() {
        id = 0;
        name = "Unknown";
        salary = 0;
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

class Manager extends Employee {
    double bonus;
    int teamSize;

    Manager() {
        super();
        bonus = 0;
        teamSize = 0;
    }

    Manager(int id, String name, double salary, double bonus, int teamSize) {
        super(id, name, salary);
        this.bonus = bonus;
        this.teamSize = teamSize;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

public class Main {
    public static void main(String[] args) {

        Manager m1 = new Manager(101, "Harish", 30000, 5000, 5);
        Manager m2 = new Manager();

        System.out.println("Manager 1:");
        m1.display();

        System.out.println("\nManager 2:");
        m2.display();
    }
}