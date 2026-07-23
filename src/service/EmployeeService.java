package service;

import dao.EmployeeDAO;
import model.Employee;

public class EmployeeService {

    private EmployeeDAO employeeDAO;

    public EmployeeService() {
        employeeDAO = new EmployeeDAO();
    }

    // Add Employee
    public void addEmployee(Employee employee) {

        // Employee ID Validation
        if (employee.getEmployeeId() <= 0) {
            System.out.println("Employee ID must be greater than 0.");
            return;
        }

        // Employee Name Validation
        if (employee.getEmployeeName() == null || employee.getEmployeeName().trim().isEmpty()) {
            System.out.println("Employee Name cannot be empty.");
            return;
        }

        // Department Validation
        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty()) {
            System.out.println("Department cannot be empty.");
            return;
        }

        // Salary Validation
        if (employee.getSalary() <= 0) {
            System.out.println("Salary must be greater than 0.");
            return;
        }

        // Email Validation
        String email = employee.getEmail();
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Invalid Email Address.");
            return;
        }

        // Phone Number Validation
        String phone = employee.getPhoneNumber();
        if (phone == null || !phone.matches("\\d{10}")) {
            System.out.println("Phone Number must contain exactly 10 digits.");
            return;
        }

        // Add Employee
        boolean added = employeeDAO.addEmployee(employee);

        if (added) {
            System.out.println("Employee added successfully.");
        } else {
            System.out.println("Employee could not be added. Employee ID may already exist.");
        }
    }

    // View All Employees
    public void viewAllEmployees() {
        employeeDAO.viewAllEmployees();
    }

    // Search Employee
    public void searchEmployeeById(int employeeId) {

        Employee employee = employeeDAO.searchEmployeeById(employeeId);

        if (employee != null) {

            System.out.println("-----------------------------------");
            System.out.println("Employee ID : " + employee.getEmployeeId());
            System.out.println("Name        : " + employee.getEmployeeName());
            System.out.println("Department  : " + employee.getDepartment());
            System.out.println("Salary      : " + employee.getSalary());
            System.out.println("Email       : " + employee.getEmail());
            System.out.println("Phone No.   : " + employee.getPhoneNumber());

        } else {
            System.out.println("Employee not found.");
        }
    }

    // Update Salary
    public void updateEmployeeSalary(int employeeId, double salary) {

        if (salary <= 0) {
            System.out.println("Salary must be greater than 0.");
            return;
        }

        boolean updated = employeeDAO.updateEmployeeSalary(employeeId, salary);

        if (updated) {
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    // Delete Employee
    public void deleteEmployee(int employeeId) {

        if (employeeId <= 0) {
            System.out.println("Employee ID must be greater than 0.");
            return;
        }

        boolean deleted = employeeDAO.deleteEmployee(employeeId);

        if (deleted) {
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }
}