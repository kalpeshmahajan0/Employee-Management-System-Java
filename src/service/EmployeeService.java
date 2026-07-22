package service;

import java.util.ArrayList;
import model.Employee;

public class EmployeeService {

    // Store all employees
    private ArrayList<Employee> employeeList = new ArrayList<>();

    // Add Employee
    public void addEmployee(Employee employee) {
        employeeList.add(employee);
        System.out.println("Employee added successfully!");
    }

    // View All Employees
    public void viewAllEmployees() {

        if (employeeList.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        for (Employee employee : employeeList) {
            System.out.println(employee);
        }
    }

    // Search Employee
    public void searchEmployeeById(int employeeId) {

        for (Employee employee : employeeList) {

            if (employee.getEmployeeId() == employeeId) {
                System.out.println(employee);
                return;
            }

        }

        System.out.println("Employee not found.");
    }

 // Update Employee Salary
    public void updateEmployeeSalary(int employeeId, double newSalary) {

        for (Employee employee : employeeList) {

            if (employee.getEmployeeId() == employeeId) {

                employee.setSalary(newSalary);

                System.out.println("Employee salary updated successfully!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }
    
    
 // Delete Employee
    public void deleteEmployee(int employeeId) {

        for (Employee employee : employeeList) {

            if (employee.getEmployeeId() == employeeId) {

                employeeList.remove(employee);

                System.out.println("Employee deleted successfully!");
                return;
            }
        }

        System.out.println("Employee not found.");
    }
}