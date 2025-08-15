package com.avcoe.service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.avcoe.Faculty;
import com.avcoe.model.FacultyOperable;

public class OperableImplement implements FacultyOperable {

    private Connection con;
    private final Scanner sc = new Scanner(System.in);

    public OperableImplement(Connection con) {
        this.con = con;
    }

    @Override
    public void addFaculty() {
        Faculty faculty = new Faculty();

        System.out.print("Enter ID: ");
        faculty.setId(sc.nextInt());
        sc.nextLine(); // Consume newline
        System.out.print("Enter Name: ");
        faculty.setName(sc.nextLine());
        System.out.print("Enter Department: ");
        faculty.setDepartment(sc.nextLine());
        System.out.print("Enter Email: ");
        faculty.setEmail(sc.nextLine());
        System.out.print("Enter Salary: ");
        faculty.setSalary(sc.nextInt());
        sc.nextLine(); // Consume newline

        try {
            String query = "INSERT INTO employee (id, name, department, email, salary) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, faculty.getId());
            pstmt.setString(2, faculty.getName());
            pstmt.setString(3, faculty.getDepartment());
            pstmt.setString(4, faculty.getEmail());
            pstmt.setInt(5, faculty.getSalary());

            pstmt.executeUpdate();
            System.out.println("Faculty added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding faculty.");
            e.printStackTrace();
        }
    }

    @Override
    public List<Faculty> findAll() {
        List<Faculty> faculties = new ArrayList<>();
        try {
            String query = "SELECT * FROM employee";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Faculty faculty = new Faculty();
                faculty.setId(rs.getInt("id"));
                faculty.setName(rs.getString("name"));
                faculty.setDepartment(rs.getString("department"));
                faculty.setEmail(rs.getString("email"));
                faculty.setSalary(rs.getInt("salary"));
                faculties.add(faculty);
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving faculties.");
            e.printStackTrace();
        }
        return faculties;
    }

    @Override
    public Faculty find(int id) {
        Faculty faculty = null;
        try {
            String query = "SELECT * FROM faculty WHERE id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                faculty = new Faculty();
                faculty.setId(rs.getInt("id"));
                faculty.setName(rs.getString("name"));
                faculty.setDepartment(rs.getString("department"));
                faculty.setEmail(rs.getString("email"));
                faculty.setSalary(rs.getInt("salary"));
            }
        } catch (SQLException e) {
            System.out.println("Error retrieving faculty by ID.");
            e.printStackTrace();
        }
        return faculty;
    }

    @Override
    public void updateFaculty() {
        System.out.print("Enter the ID of the faculty to update: ");
        int facultyId = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.println("What do you want to update?");
        System.out.println("1. Name");
        System.out.println("2. Email");
        System.out.println("3. Salary");
        System.out.println("4. Department");
        System.out.println("5. Update All");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // Consume newline

        try {
            String query = null;
            PreparedStatement pstmt = null;

            switch (choice) {
                case 1: // Update Name
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    query = "UPDATE faculty SET name = ? WHERE id = ?";
                    pstmt = con.prepareStatement(query);
                    pstmt.setString(1, newName);
                    pstmt.setInt(2, facultyId);
                    break;

                case 2: // Update Email
                    System.out.print("Enter new email: ");
                    String newEmail = sc.nextLine();
                    query = "UPDATE faculty SET email = ? WHERE id = ?";
                    pstmt = con.prepareStatement(query);
                    pstmt.setString(1, newEmail);
                    pstmt.setInt(2, facultyId);
                    break;

                case 3: // Update Salary
                    System.out.print("Enter new salary: ");
                    int newSalary = sc.nextInt();
                    query = "UPDATE faculty SET salary = ? WHERE id = ?";
                    pstmt = con.prepareStatement(query);
                    pstmt.setInt(1, newSalary);
                    pstmt.setInt(2, facultyId);
                    break;

                case 4: // Update Department
                    System.out.print("Enter new department: ");
                    String newDepartment = sc.nextLine();
                    query = "UPDATE faculty SET department = ? WHERE id = ?";
                    pstmt = con.prepareStatement(query);
                    pstmt.setString(1, newDepartment);
                    pstmt.setInt(2, facultyId);
                    break;

                case 5: // Update All Fields
                    System.out.print("Enter new name: ");
                    String allName = sc.nextLine();
                    System.out.print("Enter new email: ");
                    String allEmail = sc.nextLine();
                    System.out.print("Enter new salary: ");
                    int allSalary = sc.nextInt();
                    sc.nextLine(); // Consume newline
                    System.out.print("Enter new department: ");
                    String allDepartment = sc.nextLine();
                    query = "UPDATE faculty SET name = ?, email = ?, salary = ?, department = ? WHERE id = ?";
                    pstmt = con.prepareStatement(query);
                    pstmt.setString(1, allName);
                    pstmt.setString(2, allEmail);
                    pstmt.setInt(3, allSalary);
                    pstmt.setString(4, allDepartment);
                    pstmt.setInt(5, facultyId);
                    break;

                default:
                    System.out.println("Invalid choice. Please select a valid option.");
                    return;
            }

            // Execute the update query
            int rowsUpdated = pstmt.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Faculty updated successfully.");
            } else {
                System.out.println("No faculty found with the given ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error updating faculty.");
            e.printStackTrace();
        }
    }

    @Override
    public void deleteFaculty() {
        System.out.print("Enter the ID of the faculty to delete: ");
        int facultyId = sc.nextInt();

        try {
            String query = "DELETE FROM faculty WHERE id = ?";
            PreparedStatement pstmt = con.prepareStatement(query);
            pstmt.setInt(1, facultyId);

            int rowsDeleted = pstmt.executeUpdate();

            if (rowsDeleted > 0) {
                System.out.println("Faculty deleted successfully.");
            } else {
                System.out.println("No faculty found with the given ID.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting faculty.");
            e.printStackTrace();
        }
    }
}
