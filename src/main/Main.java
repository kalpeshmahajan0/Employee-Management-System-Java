package main;

import java.util.Scanner;

import model.Employee;
import service.EmployeeService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {

            System.out.println("\n========== Employee Management System ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Update Employee Salary");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Phone Number: ");
                String phone = sc.nextLine();

                Employee employee = new Employee(id, name, department, salary, email, phone);

                service.addEmployee(employee);
                break;

            case 2:

                service.viewAllEmployees();
                break;

            case 3:

                System.out.print("Enter Employee ID: ");
                int searchId = sc.nextInt();

                service.searchEmployeeById(searchId);
                break;

            case 4:

                System.out.print("Enter Employee ID: ");
                int updateId = sc.nextInt();

                System.out.print("Enter New Salary: ");
                double newSalary = sc.nextDouble();

                service.updateEmployeeSalary(updateId, newSalary);
                break;

            case 5:

                System.out.print("Enter Employee ID: ");
                int deleteId = sc.nextInt();

                service.deleteEmployee(deleteId);
                break;

            case 6:

                System.out.println("Thank you for using Employee Management System.");
                sc.close();
                System.exit(0);
                break;

            default:

                System.out.println("Invalid Choice! Please try again.");
            }
        }
    }
}