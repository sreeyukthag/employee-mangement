package com.edstem.employee.contract.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequestDto {

    @NotBlank(message = "Name field cannot be empty")
    private String name;

    @Email
    @NotBlank(message = "Email field cannot be empty")
    private String email;

    @NotNull(message = "salary cannot be null")
    private double salary;

    @NotBlank(message = "security code field cannot be empty")
    private String securityCode;
}
