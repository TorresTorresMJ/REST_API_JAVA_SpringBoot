package com.example.demo;

import org.springframework.stereotype.Repository;
//import java.util.ArrayList;
//import java.util.List;

@Repository
public class EmployeeManager {

        private static Employees employees = new Employees();

        static {
            // Initializing with sample employees
            employees.getEmployeeList()
                .add(new Employee(1, "Prem", "Tiwari", "prem@gmail.com", "Project Manager"));
            employees.getEmployeeList()
                .add(new Employee(2, "Vikash", "Kumar", "vikash@gmail.com", "Scrum Master"));
            employees.getEmployeeList()
                .add(new Employee(3, "Ritesh", "Ojha", "ritesh@gmail.com", "Software Engineer"));
        }

        // Retrieving all employees
        public Employees getAllEmployees() {
            return employees;
        }

        // Adding an employee
        public void addEmployee(Employee employee) {
            employees.getEmployeeList().add(employee);
        }
    }