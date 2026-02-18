package com.example.ems_curd.testController;

package com.example.ems_curd.controller;

import com.example.ems_curd.controller.EmployeeController;
import com.example.ems_curd.dto.requestDto.EmployeeRequestDto;
import com.example.ems_curd.dto.responsedto.EmployeeResponseDto;
import com.example.ems_curd.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private EmployeeResponseDto responseDto;
    private EmployeeRequestDto requestDto;

    @BeforeEach
    void setUp() {
        responseDto = new EmployeeResponseDto();
        responseDto.setId(1L);
        responseDto.setFirstName("John");
        responseDto.setLastName("Doe");
        responseDto.setEmail("john.doe@example.com");
        responseDto.setSalary("75000.00");


        requestDto = new EmployeeRequestDto();
        responseDto.setFirstName("John");
        responseDto.setLastName("Doe");
        responseDto.setEmail("john.doe@example.com");
        responseDto.setSalary("75000.00");

    }

    @Test
    @DisplayName("GET all employees → should return list and 200 OK")
    void shouldReturnAllEmployees() throws Exception {
        when(employeeService.getAllEmployees())
                .thenReturn(List.of(responseDto));

        mockMvc.perform(get("/api/employees/all-employee")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("John Doe"))
                .andExpect(jsonPath("$[0].email").value("john.doe@example.com"));

        verify(employeeService, times(1)).getAllEmployees();
    }

    @Test
    @DisplayName("GET all employees → empty list should return 200 OK")
    void shouldReturnEmptyListWhenNoEmployees() throws Exception {
        when(employeeService.getAllEmployees()).thenReturn(List.of());

        mockMvc.perform(get("/api/employees/all-employee"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));

        verify(employeeService).getAllEmployees();
    }

    @Test
    @DisplayName("GET employee by id → should return employee and 200 OK")
    void shouldReturnEmployeeById() throws Exception {
        when(employeeService.getEmployeeById(1L)).thenReturn(responseDto);

        mockMvc.perform(get("/api/employees/employee/1")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.department").value("Engineering"));

        verify(employeeService).getEmployeeById(1L);
    }

    @Test
    @DisplayName("GET employee by id → not found should return 404")
    void shouldReturn404WhenEmployeeNotFound() throws Exception {
        when(employeeService.getEmployeeById(999L))
                .thenThrow(new RuntimeException("Employee not found")); // adapt to your real exception

        mockMvc.perform(get("/api/employees/employee/999"))
                .andExpect(status().isNotFound());   // or .isBadRequest() / .is5xxServerError() depending on your exception handling

        verify(employeeService).getEmployeeById(999L);
    }

    @Test
    @DisplayName("POST create employee → should return created employee and 200 OK")
    void shouldCreateEmployee() throws Exception {
        when(employeeService.createEmployee(any(EmployeeRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(post("/api/employees/create-employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john.doe@example.com"));

        verify(employeeService).createEmployee(any(EmployeeRequestDto.class));
    }

    @Test
    @DisplayName("POST create employee → invalid data should return 400")
    void shouldReturn400WhenCreateRequestIsInvalid() throws Exception {
        EmployeeRequestDto invalid = new EmployeeRequestDto();
        invalid.setName("");           // assuming @NotBlank
        invalid.setEmail("invalid");   // assuming email validation

        mockMvc.perform(post("/api/employees/create-employee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).createEmployee(any());
    }

    @Test
    @DisplayName("PUT update employee → should return updated employee and 200 OK")
    void shouldUpdateEmployee() throws Exception {
        when(employeeService.updateEmployee(eq(1L), any(EmployeeRequestDto.class)))
                .thenReturn(responseDto);

        mockMvc.perform(put("/api/employees/update-employee/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.department").value("Engineering"));

        verify(employeeService).updateEmployee(eq(1L), any(EmployeeRequestDto.class));
    }

    @Test
    @DisplayName("PUT update → invalid payload should return 400")
    void shouldReturn400OnInvalidUpdatePayload() throws Exception {
        EmployeeRequestDto invalid = new EmployeeRequestDto();
        invalid.setEmail("not-an-email");

        mockMvc.perform(put("/api/employees/update-employee/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest());

        verify(employeeService, never()).updateEmployee(anyLong(), any());
    }
    @Test
    @DisplayName("DELETE employee → should return 204 No Content")
    void shouldDeleteEmployee() throws Exception {
        doNothing().when(employeeService).deleteEmployee(1L);

        mockMvc.perform(delete("/api/employees/delete-employee/1"))
                .andExpect(status().isNoContent());

        verify(employeeService).deleteEmployee(1L);
    }

    @Test
    @DisplayName("DELETE non-existing employee → should return 404 or 500 (depends on service)")
    void shouldHandleDeleteNotFound() throws Exception {
        doThrow(new RuntimeException("Employee not found"))
                .when(employeeService).deleteEmployee(999L);

        mockMvc.perform(delete("/api/employees/delete-employee/999"))
                .andExpect(status().isNotFound());   // adjust according to your global exception handler

        verify(employeeService).deleteEmployee(999L);
    }
}
