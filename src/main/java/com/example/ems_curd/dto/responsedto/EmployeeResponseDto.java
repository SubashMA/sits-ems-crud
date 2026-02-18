package com.example.ems_curd.dto.responsedto;

import lombok.Data;

@Data
public class EmployeeResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String salary;

}
