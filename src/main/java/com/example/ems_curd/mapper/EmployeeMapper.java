package com.example.ems_curd.mapper;

import com.example.ems_curd.dto.requestDto.EmployeeRequestDto;
import com.example.ems_curd.dto.responsedto.EmployeeResponseDto;
import com.example.ems_curd.entity.Employee;

public class EmployeeMapper {
    public static EmployeeResponseDto toDto(Employee employee){
        EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
        employeeResponseDto.setId(employee.getId());
        employeeResponseDto.setFirstName(employee.getFirstName());
        employeeResponseDto.setLastName(employee.getLastName());
        employeeResponseDto.setEmail(employee.getEmail());
        employeeResponseDto.setSalary(employee.getSalary());
        return employeeResponseDto;
    }

    public static Employee toEntity(EmployeeRequestDto employeeRequestDto){
        Employee employee = new Employee();
        employee.setFirstName(employeeRequestDto.getFirstName());
        employee.setLastName(employeeRequestDto.getLastName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setSalary(employeeRequestDto.getSalary());
        return employee;
    }
}
