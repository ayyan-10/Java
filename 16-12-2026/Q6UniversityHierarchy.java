public class Q6UniversityHierarchy {
    static class Institution implements AutoCloseable {
        String name, location;
        Institution(String name, String location) { this.name = name; this.location = location; System.out.println("Building Institution"); }
        @Override public void close() { System.out.println("Cleaning Institution"); }
    }
    static class College extends Institution {
        String university; int departments;
        College(String name, String location, String university, int departments) {
            super(name, location); this.university = university; this.departments = departments;
            System.out.println("Building College");
        }
        @Override public void close() { System.out.println("Cleaning College"); super.close(); }
    }
    static class Department extends College {
        String departmentName, hod;
        Department(String name, String location, String university, int departments, String departmentName, String hod) {
            super(name, location, university, departments);
            this.departmentName = departmentName; this.hod = hod;
            System.out.println("Building Department");
        }
        @Override public void close() { System.out.println("Cleaning Department"); super.close(); }
    }
    // Cleanup starts at the most specific object, then calls each parent's cleanup.
    // Java does not guarantee when garbage collection happens, so close() makes this order observable.
    public static void main(String[] args) {
        try (Department department = new Department("City College", "Delhi", "State University", 5, "CS", "Dr. Rao")) {
            System.out.println("Using department: " + department.departmentName);
        }
    }
}
