package com.avcoe.service;

import com.avcoe.*;
import com.avcoe.model.FacultyOperable;
import com.avcoe.util.DBConnection;

import java.util.List;
import java.util.Scanner;

public class FacultyManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FacultyOperable op = new OperableImplement(DBConnection.getConnection());

        int choice;
        do {
            System.out.println("\n----- Faculty Management System -----");
            System.out.println("1. Add Faculty Member");
            System.out.println("2. View All Faculty Members");
            System.out.println("3. View Faculty by ID");
            System.out.println("4. Update Faculty");
            System.out.println("5. Delete Faculty");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    op.addFaculty();
                    break;

                case 2:
                    List<Faculty> faculties = op.findAll();
                    if (faculties.isEmpty()) {
                        System.out.println("No faculty members found.");
                    } else {
                        System.out.println("+----+-----------------+---------------------------+-----------+----------------------+");
                        System.out.println("| ID | Name            | Email                     | Salary    | Department           |");
                        System.out.println("+----+-----------------+---------------------------+-----------+----------------------+");
                        for (Faculty faculty : faculties) {
                            System.out.printf("| %-2d | %-15s | %-25s | %-9d | %-20s |\n",
                                    faculty.getId(), faculty.getName(), faculty.getEmail(),
                                    faculty.getSalary(), faculty.getDepartment());
                        }
                        System.out.println("+----+-----------------+---------------------------+-----------+----------------------+");
                    }
                    break;

                case 3:
                    System.out.print("Enter the ID of the faculty member to view: ");
                    int facultyId = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    Faculty faculty = op.find(facultyId);
                    if (faculty != null) {
                        System.out.println("Faculty Details:");
                        System.out.println("ID: " + faculty.getId());
                        System.out.println("Name: " + faculty.getName());
                        System.out.println("Email: " + faculty.getEmail());
                        System.out.println("Salary: " + faculty.getSalary());
                        System.out.println("Department: " + faculty.getDepartment());
                    } else {
                        System.out.println("No faculty member found with the given ID.");
                    }
                    break;

                case 4:
                    op.updateFaculty();
                    break;

                case 5:
                    op.deleteFaculty();
                    break;

                case 6:
                    System.out.println("Exiting the program...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 6);

        DBConnection.closeConnection();
        sc.close();
    }
}
