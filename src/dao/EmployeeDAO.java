package dao;
/**
 * DAO (Data Access Object) class.
 * Handles all database operations using JDBC.
 *
 * @author Kalpesh Mahajan
 * @version 1.0
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.Employee;
import util.DBConnection;

public class EmployeeDAO {
	/**
	 * Adds an employee to the database.
	 *
	 * @param employee Employee object
	 * @return true if employee is added successfully, otherwise false
	 */
    public boolean addEmployee(Employee employee) {

        String sql = "INSERT INTO employee(employee_id, employee_name, department, salary, email, phone_number) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employee.getEmployeeId());
            ps.setString(2, employee.getEmployeeName());
            ps.setString(3, employee.getDepartment());
            ps.setDouble(4, employee.getSalary());
            ps.setString(5, employee.getEmail());
            ps.setString(6, employee.getPhoneNumber());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return false;
    }
    /**
     * Displays all employees from the database.
     */
    public void viewAllEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("-----------------------------------");
                System.out.println("Employee ID : " + rs.getInt("employee_id"));
                System.out.println("Name        : " + rs.getString("employee_name"));
                System.out.println("Department  : " + rs.getString("department"));
                System.out.println("Salary      : " + rs.getDouble("salary"));
                System.out.println("Email       : " + rs.getString("email"));
                System.out.println("Phone No.   : " + rs.getString("phone_number"));
            }

            if (!found) {
                System.out.println("No employees found.");
            }

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
    /**
     * Searches an employee using employee ID.
     *
     * @param employeeId Employee ID
     * @return Employee object if found, otherwise null
     */
    public Employee searchEmployeeById(int employeeId) {

        String sql = "SELECT * FROM employee WHERE employee_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("department"),
                        rs.getDouble("salary"),
                        rs.getString("email"),
                        rs.getString("phone_number"));
            }

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return null;
    }
    /**
     * Updates the salary of an employee.
     *
     * @param employeeId Employee ID
     * @param salary New salary
     * @return true if updated successfully, otherwise false
     */
    public boolean updateEmployeeSalary(int employeeId, double salary) {

        String sql = "UPDATE employee SET salary=? WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, employeeId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return false;
    }
    /**
     * Deletes an employee using employee ID.
     *
     * @param employeeId Employee ID
     * @return true if deleted successfully, otherwise false
     */
    public boolean deleteEmployee(int employeeId) {

        String sql = "DELETE FROM employee WHERE employee_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }

        return false;
    }
}