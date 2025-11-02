package com.edstem.employee.controller;

import com.edstem.employee.contract.request.EmployeeRequestDto;
import com.edstem.employee.contract.request.UpdateEmployeeRequestDto;
import com.edstem.employee.contract.response.EmployeeResponseDto;
import com.edstem.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequiredArgsConstructor
@Controller
@RequestMapping("/api/employee")
public class EmployeeController {


    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeResponseDto> createEmployee(@RequestBody @Valid EmployeeRequestDto Dto){
        return ResponseEntity.ok(employeeService.createEmployee(Dto));
    }
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees(){
        return ResponseEntity.ok(employeeService.findAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id){
        return ResponseEntity.ok(employeeService.findEmployeeById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> updateEmployee(@PathVariable Long id, @RequestBody @Valid UpdateEmployeeRequestDto RequestDto){
        return ResponseEntity.ok(employeeService.updateEmployeeById(id,RequestDto));
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployeeById(id);
    }


}
