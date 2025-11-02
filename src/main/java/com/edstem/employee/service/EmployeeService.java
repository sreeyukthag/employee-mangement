package com.edstem.employee.service;

import com.edstem.employee.Exception.EmployeeAlreadyExistsException;
import com.edstem.employee.Exception.EmployeeNotFoundException;
import com.edstem.employee.contract.request.EmployeeRequestDto;
import com.edstem.employee.contract.request.UpdateEmployeeRequestDto;
import com.edstem.employee.contract.response.EmployeeResponseDto;
import com.edstem.employee.model.Employee;
import com.edstem.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeResponseDto createEmployee(EmployeeRequestDto request) {
        employeeRepository.findByEmail(request.getEmail())
                .ifPresent(employee ->
                {throw new EmployeeAlreadyExistsException("Employee already exists");});

        Employee employee = Employee.builder()
                .name(request.getName())
                .email(request.getEmail())
                .salary(request.getSalary())
                .securityCode(request.getSecurityCode())
                .build();
        employeeRepository.save(employee);
        return toDto(employee);
    }

    public List<EmployeeResponseDto> findAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());

    }

    public EmployeeResponseDto findEmployeeById(Long id) {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->{throw new EmployeeNotFoundException("Employee not found");});

        return toDto(employee);
    }

    public EmployeeResponseDto updateEmployeeById(Long id, UpdateEmployeeRequestDto request) {
        Employee employee=employeeRepository.findById(id).
                orElseThrow(()->{throw new EmployeeNotFoundException("Employee not found");});

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());

        return  toDto(employeeRepository.save(employee));
    }

    public void deleteEmployeeById(Long id) {
        Employee employee=employeeRepository.findById(id)
                .orElseThrow(()->{throw new EmployeeNotFoundException("Employee not found");});
        employeeRepository.delete(employee);
    }

    private EmployeeResponseDto toDto(Employee employee) {
        return EmployeeResponseDto.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .salary(employee.getSalary())
                .build();
    }
}
