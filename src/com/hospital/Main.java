package com.hospital;

import java.util.*;

public class Main {

    static ArrayList<Patient> patients = new ArrayList<>();
    static ArrayList<Bed> beds = new ArrayList<>();
    static ArrayList<Doctor> doctors = new ArrayList<>();
    static ArrayList<Appointment> appointments = new ArrayList<>();
    static ArrayList<Bill> bills = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        FileManager.loadPatients(patients);
        FileManager.loadDoctors(doctors);
        FileManager.loadAppointments(appointments);

        // Create 10 beds
        for (int i = 1; i <= 10; i++) {
            beds.add(new Bed(i));
        }

        while (true) {

            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Patient");
            System.out.println("5. Delete Patient");
            System.out.println("6. View Bed Status");
            System.out.println("7. Add Doctor");
            System.out.println("8. View Doctors");
            System.out.println("9. Search Doctor");
            System.out.println("10. Delete Doctor");
            System.out.println("11. Book Appointment");
            System.out.println("12. View Appointments");
            System.out.println("13. Search Appointment");
            System.out.println("14. Cancel Appointment");
            System.out.println("15. Generate Bill");
            System.out.println("16. View Bills");
            System.out.println("17. Hospital Report");
            System.out.println("18. Exit");



            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    int id;

                    try {
                        System.out.print("Enter Patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                    }
                    catch (InputMismatchException e) {
                        System.out.println("Invalid Patient ID!");
                        sc.nextLine();
                        break;
                    }

                    // Duplicate ID check
                    boolean exists = false;

                    for (Patient pt : patients) {
                        if (pt.getPatientId() == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Patient ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    int assignedBed = assignBed();

                    if (assignedBed == -1) {
                        System.out.println("No Beds Available!");
                        break;
                    }

                    Patient patient = new Patient(
                            id,
                            name,
                            age,
                            gender,
                            phone,
                            disease,
                            assignedBed
                    );

                    patients.add(patient);
                    PatientDAO.addPatient(patient);

                    String patientData =
                            id + "," +
                                    name + "," +
                                    age + "," +
                                    gender + "," +
                                    phone + "," +
                                    disease + "," +
                                    assignedBed;

                    FileManager.savePatient(patientData);



                    System.out.println("Patient Added Successfully!");
                    System.out.println("Bed Assigned: " + assignedBed);

                    break;


                case 2:

                    PatientDAO.viewPatients();

                    break;



                case 3:

                    System.out.print("Enter Patient ID: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Patient p : patients) {

                        if (p.getPatientId() == searchId) {

                            p.displayPatient();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Patient Not Found!");
                    }

                    break;
                case 4:

                    System.out.print("Enter Patient ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    boolean updated = false;

                    for (Patient p : patients) {

                        if (p.getPatientId() == updateId) {

                            System.out.print("Enter New Name: ");
                            p.setName(sc.nextLine());

                            System.out.print("Enter New Age: ");
                            p.setAge(sc.nextInt());
                            sc.nextLine();

                            System.out.print("Enter New Gender: ");
                            p.setGender(sc.nextLine());

                            System.out.print("Enter New Phone Number: ");
                            p.setPhoneNumber(sc.nextLine());

                            System.out.print("Enter New Disease: ");
                            p.setDisease(sc.nextLine());

                            System.out.println("Patient Updated Successfully!");
                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Patient Not Found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Patient ID to Delete: ");
                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for (int i = 0; i < patients.size(); i++) {

                        if (patients.get(i).getPatientId() == deleteId) {

                            releaseBed(patients.get(i).getBedNumber());

                            patients.remove(i);

                            deleted = true;

                            System.out.println("Patient Deleted Successfully!");
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Patient Not Found!");
                    }

                    break;

                case 6:

                    showBeds();
                    break;
                case 7:

                    System.out.print("Enter Doctor ID: ");
                    int doctorId = sc.nextInt();
                    sc.nextLine();

                    // Check duplicate Doctor ID
                    boolean doctorExists = false;

                    for (Doctor d : doctors) {
                        if (d.getDoctorId() == doctorId) {
                            doctorExists = true;
                            break;
                        }
                    }

                    if (doctorExists) {
                        System.out.println("Doctor ID already exists!");
                        break;
                    }

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();

                    System.out.print("Enter Experience (Years): ");
                    int experience = sc.nextInt();
                    sc.nextLine();

                    Doctor doctor = new Doctor(
                            doctorId,
                            doctorName,
                            specialization,
                            experience
                    );

                    doctors.add(doctor);
                    DoctorDAO.addDoctor(doctor);

                    // Save doctor to file
                    String doctorData =
                            doctorId + "," +
                                    doctorName + "," +
                                    specialization + "," +
                                    experience;

                    FileManager.saveDoctor(doctorData);

                    System.out.println("Doctor Added Successfully!");

                    break;


                case 8:

                    DoctorDAO.viewDoctors();



                    break;
                case 9:

                    System.out.print("Enter Doctor ID to Search: ");
                    int searchDoctorId = sc.nextInt();

                    boolean doctorFound = false;

                    for (Doctor d : doctors) {

                        if (d.getDoctorId() == searchDoctorId) {

                            System.out.println("\nDoctor Found!");
                            d.displayDoctor();

                            doctorFound = true;
                            break;
                        }
                    }

                    if (!doctorFound) {

                        System.out.println("Doctor Not Found!");

                    }

                    break;
                case 10:

                    System.out.print("Enter Doctor ID to Delete: ");
                    int deleteDoctorId = sc.nextInt();

                    boolean doctorDeleted = false;

                    for (int i = 0; i < doctors.size(); i++) {

                        if (doctors.get(i).getDoctorId() == deleteDoctorId) {

                            doctors.remove(i);

                            doctorDeleted = true;

                            System.out.println("Doctor Deleted Successfully!");

                            break;
                        }
                    }

                    if (!doctorDeleted) {

                        System.out.println("Doctor Not Found!");

                    }

                    break;
                case 11:

                    System.out.print("Enter Appointment ID: ");
                    int appointmentId = sc.nextInt();

                    System.out.print("Enter Patient ID: ");
                    int patientId = sc.nextInt();
                    boolean patientFound = false;

                    for (Patient p : patients) {

                        if (p.getPatientId() == patientId) {

                            patientFound = true;
                            break;
                        }
                    }

                    if (!patientFound) {

                        System.out.println("Patient ID does not exist!");
                        break;
                    }

                    System.out.print("Enter Doctor ID: ");
                    int appointmentDoctorId = sc.nextInt();
                    boolean doctorAppointment = false;

                    for (Doctor d : doctors) {

                        if (d.getDoctorId() == appointmentDoctorId) {

                            doctorAppointment = true;
                            break;
                        }
                    }

                    if (!doctorAppointment) {

                        System.out.println("Doctor ID does not exist!");
                        break;
                    }
                    sc.nextLine();

                    System.out.print("Enter Appointment Date (dd/mm/yyyy): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time: ");
                    String time = sc.nextLine();

                    Appointment appointment = new Appointment(
                            appointmentId,
                            patientId,
                            appointmentDoctorId,
                            date,
                            time,
                            "Scheduled"
                    );


                    appointments.add(appointment);
                    AppointmentDAO.addAppointment(appointment);

                    // Save appointment to file
                    String appointmentData =
                            appointmentId + "," +
                                    patientId + "," +
                                    appointmentDoctorId + "," +
                                    date + "," +
                                    time + "," +
                                    "Scheduled";

                    FileManager.saveAppointment(appointmentData);

                    System.out.println("Appointment Booked Successfully!");

                    break;
                case 12:

                    AppointmentDAO.viewAppointments();

                    break;
                case 13:

                    System.out.print("Enter Appointment ID to Search: ");
                    int searchAppointmentId = sc.nextInt();

                    boolean appointmentFound = false;

                    for (Appointment a : appointments) {

                        if (a.getAppointmentId() == searchAppointmentId) {

                            System.out.println("\nAppointment Found!");
                            a.displayAppointment();

                            appointmentFound = true;
                            break;
                        }
                    }

                    if (!appointmentFound) {

                        System.out.println("Appointment Not Found!");

                    }

                    break;
                case 14:

                    System.out.print("Enter Appointment ID to Cancel: ");
                    int cancelAppointmentId = sc.nextInt();

                    boolean cancelled = false;

                    for (Appointment a : appointments) {

                        if (a.getAppointmentId() == cancelAppointmentId) {

                            a.setStatus("Cancelled");

                            System.out.println("Appointment Cancelled Successfully!");

                            cancelled = true;
                            break;
                        }
                    }

                    if (!cancelled) {

                        System.out.println("Appointment Not Found!");

                    }

                    break;
                case 15:

                    System.out.print("Enter Bill ID: ");
                    int billId = sc.nextInt();

                    System.out.print("Enter Patient ID: ");
                    int billPatientId = sc.nextInt();
                    boolean patientExists = false;

                    for (Patient p : patients) {

                        if (p.getPatientId() == billPatientId) {

                            patientExists = true;
                            break;
                        }
                    }

                    if (!patientExists) {

                        System.out.println("Patient ID does not exist!");
                        break;
                    }

                    System.out.print("Enter Consultation Fee: ");
                    double consultationFee = sc.nextDouble();

                    System.out.print("Enter Room Charge: ");
                    double roomCharge = sc.nextDouble();

                    System.out.print("Enter Medicine Charge: ");
                    double medicineCharge = sc.nextDouble();

                    Bill bill = new Bill(
                            billId,
                            billPatientId,
                            consultationFee,
                            roomCharge,
                            medicineCharge
                    );

                    bills.add(bill);

// Save Bill to MySQL
                    BillDAO.addBill(bill);

// (Optional) Keep file handling as backup
// String billData =
//         billId + "," +
//         billPatientId + "," +
//         consultationFee + "," +
//         roomCharge + "," +
//         medicineCharge;
//
// FileManager.saveBill(billData);

                    System.out.println("Bill Generated Successfully!");
                case 16:

                    BillDAO.viewBills();

                    break;
                case 17:

                    showHospitalReport();

                    break;
                case 18:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Automatically assign the first free bed
    static int assignBed() {

        for (Bed b : beds) {

            if (!b.isOccupied()) {

                b.occupy();
                return b.getBedNumber();
            }
        }

        return -1;
    }

    // Free a bed when patient is deleted
    static void releaseBed(int bedNo) {

        for (Bed b : beds) {

            if (b.getBedNumber() == bedNo) {

                b.free();
                return;
            }
        }
    }

    // Display all beds
    static void showBeds() {

        System.out.println("\n========== BED STATUS ==========");

        int free = 0;
        int occupied = 0;

        for (Bed b : beds) {

            if (b.isOccupied()) {

                System.out.println("Bed " + b.getBedNumber() + " : OCCUPIED");
                occupied++;

            } else {

                System.out.println("Bed " + b.getBedNumber() + " : FREE");
                free++;
            }
        }

        System.out.println("-------------------------------");
        System.out.println("Total Beds      : " + beds.size());
        System.out.println("Occupied Beds   : " + occupied);
        System.out.println("Available Beds  : " + free);
    }
    static void showHospitalReport() {

        int occupied = 0;

        for (Bed b : beds) {
            if (b.isOccupied()) {
                occupied++;
            }
        }

        int available = beds.size() - occupied;

        System.out.println("\n========== Hospital Report ==========");
        System.out.println("Total Patients      : " + patients.size());
        System.out.println("Total Doctors       : " + doctors.size());
        System.out.println("Total Appointments  : " + appointments.size());
        System.out.println("Total Bills         : " + bills.size());
        System.out.println("Total Beds          : " + beds.size());
        System.out.println("Occupied Beds       : " + occupied);
        System.out.println("Available Beds      : " + available);
        System.out.println("=====================================");
    }
}
