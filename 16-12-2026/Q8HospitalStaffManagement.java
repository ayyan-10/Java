import java.util.List;

public class Q8HospitalStaffManagement {
    static abstract class Staff {
        int id; String name; double salary;
        Staff(int id, String name, double salary) { this.id = id; this.name = name; this.salary = salary; }
        abstract double pay();
    }
    static class Doctor extends Staff {
        String specialization; double consultationFee; int patientsSeen;
        Doctor(int id, String name, double salary, String specialization, double consultationFee, int patientsSeen) {
            super(id, name, salary); this.specialization = specialization;
            this.consultationFee = consultationFee; this.patientsSeen = patientsSeen;
        }
        @Override double pay() { return salary + consultationFee * patientsSeen; }
    }
    static class Nurse extends Staff {
        String shift; int wardNumber; double nightAllowance;
        Nurse(int id, String name, double salary, String shift, int wardNumber, double nightAllowance) {
            super(id, name, salary); this.shift = shift; this.wardNumber = wardNumber; this.nightAllowance = nightAllowance;
        }
        @Override double pay() { return salary + (shift.equalsIgnoreCase("night") ? nightAllowance : 0); }
    }
    static class Technician extends Staff {
        String labName; int certifications; double bonusPerCertification;
        Technician(int id, String name, double salary, String labName, int certifications, double bonusPerCertification) {
            super(id, name, salary); this.labName = labName; this.certifications = certifications;
            this.bonusPerCertification = bonusPerCertification;
        }
        @Override double pay() { return salary + certifications * bonusPerCertification; }
    }
    public static void main(String[] args) {
        List<Staff> staff = List.of(
            new Doctor(1, "Dr. Asha", 60000, "Cardiology", 500, 12),
            new Nurse(2, "Ravi", 30000, "Night", 4, 2500),
            new Technician(3, "Nina", 28000, "Pathology", 3, 1000));
        System.out.println("ID | Name | Role | Pay");
        for (Staff member : staff)
            System.out.printf("%d | %s | %s | ₹%.2f%n", member.id, member.name, member.getClass().getSimpleName(), member.pay());
    }
}
