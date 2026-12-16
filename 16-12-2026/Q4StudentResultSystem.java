public class Q4StudentResultSystem {
    static class Person {
        String name; int age;
        Person(String name, int age) { this.name = name; this.age = age; }
        void display() { System.out.printf("Name: %s, Age: %d%n", name, age); }
    }
    static class Student extends Person {
        int rollNumber; String department;
        Student(String name, int age, int rollNumber, String department) {
            super(name, age); this.rollNumber = rollNumber; this.department = department;
        }
        @Override void display() { super.display(); System.out.printf("Roll: %d, Department: %s%n", rollNumber, department); }
    }
    static class GraduateStudent extends Student {
        double cgpa; String thesisTitle;
        GraduateStudent(String name, int age, int rollNumber, String department, double cgpa, String thesisTitle) {
            super(name, age, rollNumber, department); this.cgpa = cgpa; this.thesisTitle = thesisTitle;
        }
        String result() { return cgpa >= 8.5 ? "Distinction" : cgpa >= 7 ? "First Class" : "Pass"; }
        @Override void display() { super.display(); System.out.printf("CGPA: %.1f, Thesis: %s, Result: %s%n", cgpa, thesisTitle, result()); }
    }
    public static void main(String[] args) {
        GraduateStudent[] students = {
            new GraduateStudent("Asha", 23, 1, "CS", 9.1, "AI"),
            new GraduateStudent("Ravi", 24, 2, "Physics", 7.8, "Optics"),
            new GraduateStudent("Nina", 22, 3, "Math", 6.5, "Graphs")
        };
        for (GraduateStudent student : students) { student.display(); System.out.println(); }
    }
}
