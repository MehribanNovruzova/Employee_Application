/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Acer
 */
package com.mycompany.employeeapp;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        service.addEmployee(new Employee(1, "Meleyke", "IT", 2700));
        service.addEmployee(new Employee(2, "Leyla", "HR", 1800));
        service.addEmployee(new Employee(3, "Aysu", "Finance", 2200));
        service.addEmployee(new Employee(4, "Mehriban", "IT", 2500));

        System.out.println("All employees:");
        for (Employee e : service.getAllEmployees()) {
            System.out.println(e);
        }

        System.out.println("\nEmployees in IT department:");
        for (Employee e : service.getEmployeesByDepartment("IT")) {
            System.out.println(e);
        }

        System.out.println("\nHighest paid employee:");
        System.out.println(service.getHighestPaidEmployee());

        System.out.println("\nAverage paid: " + service.getAverageSalary());

        System.out.println("\nEmployee with ID 2 is being deleted...");
        service.removeEmployeeById(2);

        System.out.println("\nAll employees after deletion:");
        for (Employee e : service.getAllEmployees()) {
            System.out.println(e);
        }
    }
}

