package com.example.ems_curd.service;

import com.example.ems_curd.dto.requestDto.EmployeeRequestDto;
import com.example.ems_curd.dto.responsedto.EmployeeResponseDto;

import java.util.List;
import java.util.UUID;

public interface EmployeeService {
    public List<EmployeeResponseDto> getAllEmployees();
    public EmployeeResponseDto getEmployeeById(Long id);
    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto);
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);
    void deleteEmployee(Long id);




}
