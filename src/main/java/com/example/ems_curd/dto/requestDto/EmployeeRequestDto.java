package com.example.ems_curd.dto.requestDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data

public class EmployeeRequestDto {

    @NotBlank
    @Size(max = 150, message = "The Characters should not exceed 50")
    private String firstName;

    @NotBlank
    @Size(max = 150, message = "The Characters should not exceed 50")
    private String lastName;

    @NotBlank
    @Email(message = "Email is required")
    private String email;

    @NotBlank(message = "Email is required")
    private String salary;
}
