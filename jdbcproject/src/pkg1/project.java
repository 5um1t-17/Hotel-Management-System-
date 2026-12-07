package pkg1;

import java.sql.*;
import java.util.Scanner;

public class project {

    static Scanner sc = new Scanner(System.in);

    static String url = "jdbc:mysql://localhost:3306/hms";
    static String username = "root";
    static String pwd = "your_password";

    public static void main(String[] args) {

        try (Connection con = DriverManager.getConnection(url, username, pwd)) {

            System.out.println("   HOSPITAL MANAGEMENT SYSTEM");

            int choice;

            do {
                System.out.println("\n========== MAIN MENU ==========");
                System.out.println("1. Insert Patient");
                System.out.println("2. Insert Doctor");
                System.out.println("3. Insert Appointment");
                System.out.println("4. Insert Billing");
                System.out.println("5. Insert Emergency Ward");
                System.out.println("6. Display Patients");
                System.out.println("7. Display Doctors");
                System.out.println("8. Display Appointments");
                System.out.println("9. Display Billing");
                System.out.println("10. Display Emergency Ward");
                System.out.println("0. Exit");
                System.out.println("===============================");

                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        insertPatient(con);
                        break;

                    case 2:
                        insertDoctor(con);
                        break;

                    case 3:
                        insertAppointment(con);
                        break;

                    case 4:
                        insertBilling(con);
                        break;

                    case 5:
                        insertEmergency(con);
                        break;

                    case 6:
                        displayTable(con, "PATIENT");
                        break;

                    case 7:
                        displayTable(con, "DOCTOR");
                        break;

                    case 8:
                        displayTable(con, "APPOINTMENT");
                        break;

                    case 9:
                        displayTable(con, "BILLING");
                        break;

                    case 10:
                        displayTable(con, "EMERGENCY_WARD");
                        break;

                    case 0:
                        System.out.println("Thank you for using HMS!");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while (choice != 0);

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
    

    // PATIENT 

    static void insertPatient(Connection con) throws SQLException {

        System.out.println("\nENTER PATIENT DETAILS :");

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Blood Group: ");
        String blood = sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        System.out.print("Enter Admission Date (YYYY-MM-DD): ");
        Date date = Date.valueOf(sc.nextLine());

        String query = "INSERT INTO PATIENT "
                + "(PATIENT_NAME, AGE, GENDER, PHONE_NO, EMAIL, ADDRESS, "
                + "BLOOD_GROUP, DISEASE, ADMISSION_DATE) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, email);
            ps.setString(6, address);
            ps.setString(7, blood);
            ps.setString(8, disease);
            ps.setDate(9, date);

            ps.executeUpdate();

            System.out.println("Patient inserted successfully!");
        }
    }
    

    // DOCTOR 

    static void insertDoctor(Connection con) throws SQLException {

        System.out.println("\nENTER DOCTOR DETAILS :");

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Experience (years): ");
        int experience = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        String query = "INSERT INTO DOCTOR "
                + "(DOCTOR_NAME, SPECIALIZATION, PHONE_NO, EMAIL, "
                + "EXPERIENCE, CONSULTATION_FEE) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setString(4, email);
            ps.setInt(5, experience);
            ps.setDouble(6, fee);

            ps.executeUpdate();

            System.out.println("Doctor inserted successfully!");
        }
    }

    // ================= APPOINTMENT =================

    static void insertAppointment(Connection con) throws SQLException {

        System.out.println("\nENTER APPOINTMENT DETAILS :");

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        Date date = Date.valueOf(sc.nextLine());

        System.out.print("Enter Appointment Time (HH:MM:SS): ");
        Time time = Time.valueOf(sc.nextLine());

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Reason: ");
        String reason = sc.nextLine();

        String query = "INSERT INTO APPOINTMENT "
                + "(PATIENT_ID, DOCTOR_ID, APPOINTMENT_DATE, "
                + "APPOINTMENT_TIME, STATUS, REASON) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setDate(3, date);
            ps.setTime(4, time);
            ps.setString(5, status);
            ps.setString(6, reason);

            ps.executeUpdate();

            System.out.println("Appointment inserted successfully!");
        }
    }

    // BILLING

    static void insertBilling(Connection con) throws SQLException {

        System.out.println("\nENTER BILLING DETAILS: ");

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Appointment ID (or press Enter if none): ");
        String appointmentInput = sc.nextLine();

        System.out.print("Enter Bill Date (YYYY-MM-DD): ");
        Date billDate = Date.valueOf(sc.nextLine());

        System.out.print("Enter Total Amount: ");
        double total = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Paid Amount: ");
        double paid = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Payment Method: ");
        String method = sc.nextLine();

        System.out.print("Enter Payment Status: ");
        String status = sc.nextLine();

        String query = "INSERT INTO BILLING "
                + "(PATIENT_ID, APPOINTMENT_ID, BILL_DATE, TOTAL_AMOUNT, "
                + "PAID_AMOUNT, PAYMENT_METHOD, PAYMENT_STATUS) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, patientId);

            if (appointmentInput.isEmpty()) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, Integer.parseInt(appointmentInput));
            }

            ps.setDate(3, billDate);
            ps.setDouble(4, total);
            ps.setDouble(5, paid);
            ps.setString(6, method);
            ps.setString(7, status);

            ps.executeUpdate();

            System.out.println("Billing record inserted successfully!");
        }
    }

    //EMERGENCY WARD 
    
    static void insertEmergency(Connection con) throws SQLException {

        System.out.println("\n--- ENTER EMERGENCY WARD DETAILS ---");

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Doctor ID (or press Enter if none): ");
        String doctorInput = sc.nextLine();

        System.out.print("Enter Admission Date and Time (YYYY-MM-DD HH:MM:SS): ");
        Timestamp admission = Timestamp.valueOf(sc.nextLine());

        System.out.print("Enter Discharge Date and Time (or press Enter if not discharged): ");
        String dischargeInput = sc.nextLine();

        System.out.print("Enter Emergency Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Severity: ");
        String severity = sc.nextLine();

        System.out.print("Enter Ward Number: ");
        String ward = sc.nextLine();

        System.out.print("Enter Bed Number: ");
        String bed = sc.nextLine();

        System.out.print("Enter Treatment Details: ");
        String treatment = sc.nextLine();

        System.out.print("Enter Status: ");
        String status = sc.nextLine();

        String query = "INSERT INTO EMERGENCY_WARD "
                + "(PATIENT_ID, DOCTOR_ID, ADMISSION_DATE, DISCHARGE_DATE, "
                + "EMERGENCY_TYPE, SEVERITY, WARD_NO, BED_NO, "
                + "TREATMENT_DETAILS, STATUS) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, patientId);

            if (doctorInput.isEmpty()) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, Integer.parseInt(doctorInput));
            }

            ps.setTimestamp(3, admission);

            if (dischargeInput.isEmpty()) {
                ps.setNull(4, Types.TIMESTAMP);
            } else {
                ps.setTimestamp(4, Timestamp.valueOf(dischargeInput));
            }

            ps.setString(5, type);
            ps.setString(6, severity);
            ps.setString(7, ward);
            ps.setString(8, bed);
            ps.setString(9, treatment);
            ps.setString(10, status);

            ps.executeUpdate();

            System.out.println("Emergency record inserted successfully!");
        }
    }

    // DISPLAY RECORDS 
    
    static void displayTable(Connection con, String table)
            throws SQLException {

        String query = "SELECT * FROM " + table;

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            ResultSetMetaData md = rs.getMetaData();

            int columns = md.getColumnCount();

            System.out.println("\n========== " + table + " RECORDS ==========");

            for (int i = 1; i <= columns; i++) {
                System.out.print(md.getColumnName(i) + "\t");
            }

            System.out.println();

            boolean found = false;

            while (rs.next()) {

                found = true;

                for (int i = 1; i <= columns; i++) {
                    System.out.print(rs.getString(i) + "\t");
                }

                System.out.println();
            }

            if (!found) {
                System.out.println("No records found.");
            }
        }
    }
}
