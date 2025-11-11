package com.example.demo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EmployeeManagerTest {

    @Test
    void testGetAllEmployees() {
        EmployeeManager manager = new EmployeeManager();
        Employees employees = manager.getAllEmployees();

        assertNotNull(employees);
        assertEquals(3, employees.getEmployeeList().size());
    }

    @Test
    void testAddEmployee() {
        EmployeeManager manager = new EmployeeManager();
        Employee newEmployee = new Employee(4, "Ana", "Garcia", "ana@example.com", "Tester");

        manager.addEmployee(newEmployee);

        assertEquals(4, manager.getAllEmployees().getEmployeeList().size());
    }

}