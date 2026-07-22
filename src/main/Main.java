package main;

import java.util.Scanner;

import model.Employee;
import service.EmployeeService;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID: ");
                int employeeId = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                System.out.print("Enter Employee Name: ");
                String employeeName = scanner.nextLine();

                System.out.print("Enter Department: ");
                String department = scanner.nextLine();

                System.out.print("Enter Salary: ");
                double salary = scanner.nextDouble();
                scanner.nextLine();

                System.out.print("Enter Email: ");
                String email = scanner.nextLine();

                System.out.print("Enter Phone Number: ");
                String phoneNumber = scanner.nextLine();

                Employee employee = new Employee(
                        employeeId,
                        employeeName,
                        department,
                        salary,
                        email,
                        phoneNumber);

                service.addEmployee(employee);
                break;

            case 2:

                service.viewAllEmployees();
                break;

            case 3:

                System.out.print("Enter Employee ID to Search: ");
                int searchId = scanner.nextInt();

                service.searchEmployeeById(searchId);
                break;

            case 4:

                System.out.print("Enter Employee ID: ");
                int updateId = scanner.nextInt();

                System.out.print("Enter New Salary: ");
                double newSalary = scanner.nextDouble();

                service.updateEmployeeSalary(updateId, newSalary);
                break;

            case 5:

                System.out.print("Enter Employee ID to Delete: ");
                int deleteId = scanner.nextInt();

                service.deleteEmployee(deleteId);
                break;

            case 6:

                System.out.println("Thank You! Application Closed.");
                break;

            default:

                System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}