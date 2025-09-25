package edu.ccrm.cli;

import java.util.Scanner;
import edu.ccrm.domain.Student;
import edu.ccrm.service.StudentService; 

public class Main {
    private static StudentService studentService = new StudentService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        System.out.println("Welcome to the Campus Course & Records Manager (CCRM)");

        while (!exit) {
            printMenu();
            System.out.print("Enter your choice: ");
            String inputLine = scanner.nextLine();
            
            try {
                int choice = Integer.parseInt(inputLine);
                switch (choice) {
                    case 1:
                        addStudent(); 
                        break;
                    case 2:
                        listStudents();
                        break;
                    case 0:
                        exit = true;
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
        
        scanner.close(); 
    }

    private static void printMenu() {
        System.out.println("\n--- CCRM Menu ---");
        System.out.println("1. Add New Student");
        System.out.println("2. List All Students");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student full name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student email: ");
        String email = scanner.nextLine();
        System.out.print("Enter student registration number: ");
        String regNo = scanner.nextLine();

        studentService.addStudent(regNo, name, email);
        System.out.println("Student added successfully!");
    }

    private static void listStudents() {
        if (studentService.getAllStudents().isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- List of Students ---");
        for (Student student : studentService.getAllStudents()) {
            System.out.println(student.toString());
        }
    }
}