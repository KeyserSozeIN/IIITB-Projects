import java.sql.*;
import java.util.Scanner;

public class HospitalManagement {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hospitaldb";
        String user = "root";
        String password = "4455"; // Replace with your MySQL password

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            while (true) {
                System.out.println("\n==== Hospital Management ====");
                System.out.println("1. Register Patient");
                System.out.println("2. Assign Room");
                System.out.println("3. Generate Discharge Summary");
                System.out.println("4. Schedule Appointment");
                System.out.println("5. Update Medical Records");
                System.out.println("6. Exit");
                System.out.print("Choose option: ");
                int choice = sc.nextInt(); sc.nextLine();

                switch (choice) {
                    case 1 -> registerPatient(conn);
                    case 2 -> assignRoom(conn);
                    case 3 -> generateDischargeSummary(conn);
                    case 4 -> scheduleAppointment(conn);
                    case 5 -> updateMedicalRecords(conn);
                    case 6 -> System.exit(0);
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void registerPatient(Connection conn) throws SQLException {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine();
        System.out.print("Enter contact number: ");
        String contact = sc.nextLine();
        System.out.print("Enter medical history: ");
        String history = sc.nextLine();

        String checkQuery = "SELECT * FROM patients WHERE name = ? AND contact = ? AND medical_history = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, name);
        checkStmt.setString(2, contact);
        checkStmt.setString(3, history);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            System.out.println("Patient already registered.");
        } else {
            String insertQuery = "INSERT INTO patients (name, contact, medical_history) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertQuery);
            ps.setString(1, name);
            ps.setString(2, contact);
            ps.setString(3, history);
            ps.executeUpdate();
            System.out.println("Patient registered successfully.");
        }
    }

   static void assignRoom(Connection conn) throws SQLException {
    System.out.print("Enter patient name: ");
    String name = sc.nextLine(); sc.nextLine();
    System.out.print("Enter contact : ");
    String contact = sc.nextLine(); sc.nextLine();
    String gettingpatientid = "SELECT patient_id FROM patients WHERE name = ? AND contact = ?";
    PreparedStatement gettingpatientidStmt = conn.prepareStatement(gettingpatientid);
    gettingpatientidStmt.setString(1, name);
    gettingpatientidStmt.setString(2, contact);
    ResultSet patientidRs = gettingpatientidStmt.executeQuery();
    if(patientidRs.next()){
        int id = patientidRs.getInt("patient_id");
    }
    else{
        System.out.print("There is no patient with that name and contact registered.");
        return;
    }

    System.out.print("Enter room number: ");
    String room = sc.nextLine();

    // Check if the patient is already assigned to a room
    String checkAssignedRoomQuery = "SELECT room_number FROM rooms WHERE patient_id = ?";
    PreparedStatement checkAssignedRoomStmt = conn.prepareStatement(checkAssignedRoomQuery);
    checkAssignedRoomStmt.setInt(1, id);
    ResultSet assignedRoomRs = checkAssignedRoomStmt.executeQuery();

    if (assignedRoomRs.next()) {
        System.out.println("Patient is already assigned to room " + assignedRoomRs.getString("room_number") + ".");
        return; // If the patient is already assigned to a room, exit the method
    }

    // Check if the room is already assigned to another patient
    String checkRoomQuery = "SELECT * FROM rooms WHERE room_number = ?";
    PreparedStatement checkRoomStmt = conn.prepareStatement(checkRoomQuery);
    checkRoomStmt.setString(1, room);
    ResultSet roomRs = checkRoomStmt.executeQuery();

    if (roomRs.next()) {
        System.out.println("Room not available. Please choose a different room.");
    } else {
        // Assign the room to the patient
        String assignRoomQuery = "INSERT INTO rooms (patient_id, room_number) VALUES (?, ?)";
        PreparedStatement assignRoomStmt = conn.prepareStatement(assignRoomQuery);
        assignRoomStmt.setInt(1, id);
        assignRoomStmt.setString(2, room);
        assignRoomStmt.executeUpdate();
        System.out.println("Room " + room + " assigned to patient successfully.");
    }
}

    static void generateDischargeSummary(Connection conn) throws SQLException {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine(); sc.nextLine();
        System.out.print("Enter contact : ");
        String contact = sc.nextLine(); sc.nextLine();
        String gettingpatientid = "SELECT patient_id FROM patients WHERE name = ? AND contact = ?";
        PreparedStatement gettingpatientidStmt = conn.prepareStatement(gettingpatientid);
        gettingpatientidStmt.setString(1, name);
        gettingpatientidStmt.setString(2, contact);
        ResultSet patientidRs = gettingpatientidStmt.executeQuery();
        if(patientidRs.next()){
            int id = patientidRs.getInt("patient_id");
        }
    else{
        System.out.print("There is no patient with that name and contact registered.");
        return;
    }
    // Fetch the most recent medical record for the patient
    String fetchQuery = "SELECT diagnosis, treatment_details FROM medical_records WHERE patient_id = ? ORDER BY record_id DESC LIMIT 1";
    PreparedStatement fetchStmt = conn.prepareStatement(fetchQuery);
    fetchStmt.setInt(1, id);
    ResultSet rs = fetchStmt.executeQuery();

    if (rs.next()) {
        String diagnosis = rs.getString("diagnosis");
        String treatment = rs.getString("treatment_details");

        System.out.println("=== Discharge Summary ===");
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Treatment Given: " + treatment);

        // Release the room after generating the discharge summary
        String checkRoomQuery = "SELECT room_number FROM rooms WHERE patient_id = ?";
        PreparedStatement checkRoomStmt = conn.prepareStatement(checkRoomQuery);
        checkRoomStmt.setInt(1, id);
        ResultSet roomRs = checkRoomStmt.executeQuery();

        if (roomRs.next()) {
            String room = roomRs.getString("room_number");
            System.out.println("Patient has been assigned to room: " + room);

            // Delete the room record from the rooms table to release it
            String deleteRoomQuery = "DELETE FROM rooms WHERE patient_id = ?";
            PreparedStatement deleteRoomStmt = conn.prepareStatement(deleteRoomQuery);
            deleteRoomStmt.setInt(1, id);
            deleteRoomStmt.executeUpdate();
            System.out.println("Room " + room + " has been released and deleted successfully.");
        } else {
            System.out.println("No room assigned to the patient or room already released.");
        }
    } else {
        System.out.println("No medical records found for this patient.");
    }
}

    static void scheduleAppointment(Connection conn) throws SQLException {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine(); sc.nextLine();
        System.out.print("Enter contact : ");
        String contact = sc.nextLine(); sc.nextLine();
        String gettingpatientid = "SELECT patient_id FROM patients WHERE name = ? AND contact = ?";
        PreparedStatement gettingpatientidStmt = conn.prepareStatement(gettingpatientid);
        gettingpatientidStmt.setString(1, name);
        gettingpatientidStmt.setString(2, contact);
        ResultSet patientidRs = gettingpatientidStmt.executeQuery();
        if(patientidRs.next()){
            int id = patientidRs.getInt("patient_id");
        }
    else{
        System.out.print("There is no patient with that name and contact registered.");
        return;
    }
        System.out.print("Available doctors : \n 1)Dr. Sarah Johnson \n 2)Dr. Emily Chen \n 3)Dr. Michael Lee 4)Dr. Robert Garcia \n 5)Dr. Lisa Patel");
        System.out.print("\nEnter doctor name: ");
        String doctor = sc.nextLine();
        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Enter appointment time (HH:MM): ");
        String time = sc.nextLine();

        String checkQuery = "SELECT * FROM appointments WHERE doctor_name = ? AND appointment_date = ? AND appointment_time = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, doctor);
        checkStmt.setString(2, date);
        checkStmt.setString(3, time);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            System.out.println("Appointment slot already booked by someone.");
        } else {
            String insertQuery = "INSERT INTO appointments (patient_id, doctor_name, appointment_date, appointment_time) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(insertQuery);
            ps.setInt(1, id);
            ps.setString(2, doctor);
            ps.setString(3, date);
            ps.setString(4, time);
            ps.executeUpdate();
            System.out.println("Appointment scheduled successfully.");
        }
    }

    static void updateMedicalRecords(Connection conn) throws SQLException {
        System.out.print("Enter patient name: ");
        String name = sc.nextLine(); sc.nextLine();
        System.out.print("Enter contact : ");
        String contact = sc.nextLine(); sc.nextLine();
        String gettingpatientid = "SELECT patient_id FROM patients WHERE name = ? AND contact = ?";
        PreparedStatement gettingpatientidStmt = conn.prepareStatement(gettingpatientid);
        gettingpatientidStmt.setString(1, name);
        gettingpatientidStmt.setString(2, contact);
        ResultSet patientidRs = gettingpatientidStmt.executeQuery();
        if(patientidRs.next()){
            int id = patientidRs.getInt("patient_id");
        }
    else{
        System.out.print("There is no patient with that name and contact registered.");
        return;
    }
        System.out.print("Enter diagnosis: ");
        String diagnosis = sc.nextLine();
        System.out.print("Enter treatment details: ");
        String treatment = sc.nextLine();
      //  System.out.print("Enter record date (YYYY-MM-DD): ");
      //  String date = sc.nextLine();

        String insertQuery = "INSERT INTO medical_records (patient_id, diagnosis, treatment_details) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(insertQuery);
        ps.setInt(1, id);
        ps.setString(2, diagnosis);
        ps.setString(3, treatment);
       // ps.setString(4, date);
        ps.executeUpdate();
        System.out.println("Medical record updated successfully.");
    }
}
