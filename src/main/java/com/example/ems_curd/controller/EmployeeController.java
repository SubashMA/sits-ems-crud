package com.example.ems_curd.controller;

import com.example.ems_curd.dto.requestDto.EmployeeRequestDto;
import com.example.ems_curd.dto.responsedto.EmployeeResponseDto;
import com.example.ems_curd.service.EmployeeService;
import jakarta.validation.groups.Default;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")

public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/all-employee")
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees(){
        List<EmployeeResponseDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok().body(employees);
    }

    @GetMapping("/employee/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
        EmployeeResponseDto employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @PostMapping("/create-employee")
    public ResponseEntity<EmployeeResponseDto>createEmployee(@Validated({Default.class}) @RequestBody EmployeeRequestDto employeeRequestDto){
        EmployeeResponseDto createEmployee = employeeService.createEmployee(employeeRequestDto);
        return ResponseEntity.ok(createEmployee);
    }
    @PutMapping("/update-employee/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(@Validated({Default.class}) @RequestBody EmployeeRequestDto employeeRequestDto, @PathVariable Long id){
        EmployeeResponseDto updateEmployee = employeeService.updateEmployee(id, employeeRequestDto);
        return ResponseEntity.ok(updateEmployee);
    }
    @DeleteMapping("/delete-employee/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
