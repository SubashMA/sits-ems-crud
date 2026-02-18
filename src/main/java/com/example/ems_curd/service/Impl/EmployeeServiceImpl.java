package com.example.ems_curd.service.Impl;

import com.example.ems_curd.dto.requestDto.EmployeeRequestDto;
import com.example.ems_curd.dto.responsedto.EmployeeResponseDto;
import com.example.ems_curd.entity.Employee;
import com.example.ems_curd.exception.EmailExist;
import com.example.ems_curd.mapper.EmployeeMapper;
import com.example.ems_curd.repository.EmployeeRepository;
import com.example.ems_curd.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<EmployeeResponseDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeResponseDto> employeeResponseDtos = employees.stream().map(employee -> EmployeeMapper.toDto(employee)).toList();
        return employeeResponseDtos;
    }

    public EmployeeResponseDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException(("Employee not found with id: " + id)));
        return EmployeeMapper.toDto(employee);
    }

    public EmployeeResponseDto createEmployee(EmployeeRequestDto employeeRequestDto) {
        if(employeeRepository.existsByEmail(employeeRequestDto.getEmail())){
            throw new EmailExist("A Employee With this Email already Exists" + employeeRequestDto.getEmail());
        }
        Employee createEmployee = employeeRepository.save(EmployeeMapper.toEntity(employeeRequestDto));
        return EmployeeMapper.toDto(createEmployee);
    }

    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {
        if(employeeRepository.existsByEmailAndIdNot(employeeRequestDto.getEmail(), id)){
            throw new EmailExist("A Employee With this Email already Exists" + employeeRequestDto.getEmail());
        }
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException(("Employee not found with id: " + id)));
        employee.setFirstName(employeeRequestDto.getFirstName());
        employee.setLastName(employeeRequestDto.getLastName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setSalary(employeeRequestDto.getSalary());
        Employee updateEmployee = employeeRepository.save(employee);
        return EmployeeMapper.toDto(updateEmployee);
    }

    public void deleteEmployee(Long id){
        employeeRepository.deleteById(id);
    }
}