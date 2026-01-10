import java.io.*;
import java.util.*;

public class AttendanceSystem {

    static final String FILE_NAME = "attendance.txt";
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== Student Attendance Management System =====");
            System.out.println("1. Add Student and Mark Attendance");
            System.out.println("2. View Attendance Records");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        addAttendance();
                        break;
                    case 2:
                        viewAttendance();
                        break;
                    case 3:
                        System.out.println("Exiting system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                scanner.nextLine();
                choice = 0;
            }

        } while (choice != 3);
    }

    // Method to add student attendance
    public static void addAttendance() {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {

            System.out.print("Enter Student Name: ");
            String name = scanner.nextLine();

            System.out.print("Mark Attendance (P/A): ");
            String status = scanner.nextLine().toUpperCase();

            if (!status.equals("P") && !status.equals("A")) {
                System.out.println("Invalid attendance status!");
                return;
            }

            bw.write("Student Name: " + name + " | Attendance: " +
                    (status.equals("P") ? "Present" : "Absent"));
            bw.newLine();

            System.out.println("Attendance recorded successfully!");

        } catch (IOException e) {
            System.out.println("Error while saving attendance.");
        }
    }

    // Method to view attendance
    public static void viewAttendance() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No attendance records found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            System.out.println("\n----- Attendance Records -----");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error while reading attendance file.");
        }
    }
}
