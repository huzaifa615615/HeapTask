import java.util.*;

class Patient {
    String name;
    int severity;
    int age;

    public Patient(String name, int severity, int age) {
        this.name = name;
        this.severity = severity;
        this.age = age;
    }

    public String toString() {
        return name + " (Severity: " + severity + ", Age: " + age + ")";
    }
}

class PatientComparator implements Comparator<Patient> {
    public int compare(Patient p1, Patient p2) {
        if (p1.severity != p2.severity) {
            return p2.severity - p1.severity;
        }
        return p2.age - p1.age;
    }
}

class HospitalEmergencySystem {
    PriorityQueue<Patient> pq;

    public HospitalEmergencySystem() {
        pq = new PriorityQueue<>(new PatientComparator());
    }

    public void addPatient(Patient p) {
        pq.add(p);
        System.out.println("Added: " + p);
    }

    public void treatPatient() {
        if (pq.isEmpty()) {
            System.out.println("No patients available");
        } else {
            System.out.println("Treating patient: " + pq.poll());
        }
    }

    public void viewNextPatient() {
        if (pq.isEmpty()) {
            System.out.println("No patients available");
        } else {
            System.out.println("Next patient: " + pq.peek());
        }
    }

    public void displayAllPatients() {
        if (pq.isEmpty()) {
            System.out.println("No patients available");
            return;
        }

        PriorityQueue<Patient> temp = new PriorityQueue<>(pq);

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }
}

public class task {
    public static void main(String[] args) {
        HospitalEmergencySystem hospital = new HospitalEmergencySystem();

        hospital.addPatient(new Patient("Ali", 5, 45));
        hospital.addPatient(new Patient("Sara", 9, 30));
        hospital.addPatient(new Patient("Usman", 9, 50));
        hospital.addPatient(new Patient("Ayesha", 3, 60));

        hospital.viewNextPatient();
        hospital.displayAllPatients();
        hospital.treatPatient();
        hospital.treatPatient();
        hospital.displayAllPatients();
    }
}
