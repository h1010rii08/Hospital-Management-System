import java.util.ArrayList;
import java.util.Scanner;

//PATIENT CLASS
abstract class Patient {

    private String patientId;
    private String name;
    private int age;

    public Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract void displayDetails();

    public abstract double calculateBill();
}


//OUTPATIENT CLASS
class Outpatient extends Patient {

    private double consultantFee;
    private double testFee;

    public Outpatient(String patientId, String name, int age, double consultantFee, double testFee) {

        super(patientId, name, age);

        this.consultantFee = consultantFee;
        this.testFee = testFee;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- OUTPATIENT DETAILS ---");
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Consultant Fee: " + consultantFee);
        System.out.println("Test Fee: " + testFee);
        System.out.println("Patient Type: Outpatient");
    }

    @Override
    public double calculateBill() {
        return consultantFee + testFee;
    }
}


//INPATIENT CLASS
class Inpatient extends Patient {

    private double roomCharge;
    private int daysAdmitted;

    public Inpatient(String patientId, String name, int age, double roomCharge, int daysAdmitted) {

        super(patientId, name, age);

        this.roomCharge = roomCharge;
        this.daysAdmitted = daysAdmitted;
    }

    @Override
    public void displayDetails() {

        System.out.println("\n--- INPATIENT DETAILS ---");
        System.out.println("Patient ID: " + getPatientId());
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Room Charge: " + roomCharge);
        System.out.println("Days Admitted: " + daysAdmitted);
        System.out.println("Patient Type: Inpatient");
    }

    @Override
    public double calculateBill() {
        return roomCharge * daysAdmitted;
    }
}


//PATIENT MANAGEMENT
class PatientManagement {

    private ArrayList<Patient> patients = new ArrayList<>();

    //Add Patient
    public void addPatient(Patient patient) {

        if (searchPatient(patient.getPatientId()) != null) {
            System.out.println("Patient ID already exists!");
            return;
        }

        patients.add(patient);

        System.out.println("Patient added successfully!");
    }

    //Display All Patients
    public void displayPatients() {

        if (patients.isEmpty()) {
            System.out.println("No patients found!");
            return;
        }

        for (Patient p : patients) {

            p.displayDetails();

            System.out.println("Bill Amount: Rs. " + p.calculateBill());

            System.out.println("--------------------------------");
        }
    }

    //Search Patient
    public Patient searchPatient(String patientId) {

        for (Patient p : patients) {

            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                return p;
            }
        }

        return null;
    }

    //Update Patient
    public void updatePatient(String patientId, String name, int age) {

        Patient p = searchPatient(patientId);

        if (p != null) {

            p.setName(name);
            p.setAge(age);

            System.out.println("Patient updated successfully!");

        } else {

            System.out.println("Patient not found!");
        }
    }

    //Delete Patient
    public void deletePatient(String patientId) {

        Patient p = searchPatient(patientId);

        if (p != null) {

            patients.remove(p);

            System.out.println("Patient deleted successfully!");

        } else {

            System.out.println("Patient not found!");
        }
    }
}

//MAIN CLASS
public class HospitalManagementSystem {

    static Scanner input = new Scanner(System.in);

    static PatientManagement pm = new PatientManagement();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("       HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Register Outpatient");
            System.out.println("2. Register Inpatient");
            System.out.println("3. Display All Patients");
            System.out.println("4. Search Patient");
            System.out.println("5. Update Patient");
            System.out.println("6. Delete Patient");
            System.out.println("7. Calculate Patient Bill");
            System.out.println("8. Exit");

            System.out.println("======================================");

            System.out.print("Enter Your Choice: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    registerOutpatient();
                    break;

                case 2:
                    registerInpatient();
                    break;

                case 3:
                    pm.displayPatients();
                    break;

                case 4:
                    searchPatient();
                    break;

                case 5:
                    updatePatient();
                    break;

                case 6:
                    deletePatient();
                    break;

                case 7:
                    calculateBill();
                    break;

                case 8:
                    System.out.println("Thank you for using Hospital Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 8);

        input.close();
    }


    //Register Outpatient
    public static void registerOutpatient() {

        System.out.println("\n--- REGISTER OUTPATIENT ---");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = input.nextLine();

        System.out.print("Enter Patient Age: ");
        int age = input.nextInt();

        System.out.print("Enter Consultant Fee: ");
        double consultantFee = input.nextDouble();

        System.out.print("Enter Test Fee: ");
        double testFee = input.nextDouble();

        input.nextLine();

        Outpatient op = new Outpatient(
            id, name, age, consultantFee, testFee
        );

        pm.addPatient(op);
    }


    //Register Inpatient
    public static void registerInpatient() {

        System.out.println("\n--- REGISTER INPATIENT ---");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        System.out.print("Enter Patient Name: ");
        String name = input.nextLine();

        System.out.print("Enter Patient Age: ");
        int age = input.nextInt();

        System.out.print("Enter Room Charge Per Day: ");
        double roomCharge = input.nextDouble();

        System.out.print("Enter Number of Days: ");
        int days = input.nextInt();

        input.nextLine();

        Inpatient ip = new Inpatient(
            id, name, age, roomCharge, days
        );

        pm.addPatient(ip);
    }


    //Search Patient
    public static void searchPatient() {

        System.out.println("\n--- SEARCH PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient p = pm.searchPatient(id);

        if (p != null) {

            p.displayDetails();

            System.out.println("Bill Amount: Rs. " + p.calculateBill());

        } else {

            System.out.println("Patient not found!");
        }
    }


    //Update Patient
    public static void updatePatient() {

        System.out.println("\n--- UPDATE PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        System.out.print("Enter New Name: ");
        String name = input.nextLine();

        System.out.print("Enter New Age: ");
        int age = input.nextInt();

        input.nextLine();

        pm.updatePatient(id, name, age);
    }


    //Delete Patient
    public static void deletePatient() {

        System.out.println("\n--- DELETE PATIENT ---");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        pm.deletePatient(id);
    }


    //Calculate Bill
    public static void calculateBill() {

        System.out.println("\n--- CALCULATE PATIENT BILL ---");

        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();

        Patient p = pm.searchPatient(id);

        if (p != null) {

            System.out.println("Patient Name: " + p.getName());

            System.out.println("Total Bill: Rs. "
                               + p.calculateBill());

        } else {

            System.out.println("Patient not found!");
        }
    }
}
