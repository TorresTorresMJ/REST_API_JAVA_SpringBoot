package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeManager employeeManager;

    // Test para GET /employees/
    @Test
    void getEmployees_success() throws Exception { 
        // Preparar datos de prueba
        Employees employees = new Employees();
        employees.getEmployeeList().add(new Employee(1, "Prem", "Tiwari", "prem@gmail.com", "Project Manager"));
        employees.getEmployeeList().add(new Employee(2, "Vikash", "Kumar", "vikash@gmail.com", "Scrum Master"));

        //Configurar el mock 
        when(employeeManager.getAllEmployees()).thenReturn(employees);

        //Ejecutar y verificar 
        mockMvc.perform(get("/employees/")
            .contentType(MediaType.APPLICATION_JSON))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.employeeList", hasSize(2)))
            .andExpect(jsonPath("$.employeeList[0].first_name", is("Prem")))
            .andExpect(jsonPath("$.employeeList[1].first_name", is("Vikash")));
    }
    
    // Test para POST /employees/
    @Test
    void addEmployee_success() throws Exception {
        Employees employees = new Employees();
        employees.getEmployeeList().add(new Employee(1, "Test", "User", "test@example.com", "Tester"));

        when(employeeManager.getAllEmployees()).thenReturn(employees);


        mockMvc.perform(post("/employees/")
            .contentType(MediaType.APPLICATION_JSON)
            .content("{\"first_name\":\"Ana\", \"last_name\":\"Garcia\",\"email\":\"ana@test.com\",\"title\":\"Tester\"}"))
            .andExpect(status().isCreated());
    }
}