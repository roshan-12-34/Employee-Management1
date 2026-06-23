package in.kce.main;

import java.util.Scanner;

import in.kce.service.EmployeeService;


import java.util.Scanner;

import in.kce.service.EmployeeService;

public class TestEmployee {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Employee Management =====");
        System.out.println("1. Store Employee");
        System.out.println("2. Update Employee");
        System.out.println("3. Fetch One Employee");
        System.out.println("4. Fetch All Employees");
        System.out.println("5. Delete Employee");

        System.out.print("Enter your choice: ");
        int option = sc.nextInt();

        switch (option) {

        case 1:

            System.out.print("Enter Employee ID: ");
            int empId = sc.nextInt();

            sc.nextLine(); // consume newline

            System.out.print("Enter Employee Name: ");
            String empName = sc.nextLine();

            System.out.print("Enter Designation: ");
            String desig = sc.nextLine();

            EmployeeService employeeService = new EmployeeService();

            boolean result =
                    employeeService.saveEmployee(empId, empName, desig);

            if (result) {
                System.out.println("Employee Saved Successfully");
            } else {
                System.out.println("Employee Save Failed");
            }

            break;

        default:
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}