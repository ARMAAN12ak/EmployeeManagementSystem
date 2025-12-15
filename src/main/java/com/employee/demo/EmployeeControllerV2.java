package com.employee.demo;

import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseV2Dto;
import com.employee.demo.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/employees")
@Tag(name = "Employees API V2", description = "Updated Employee API version returning fullName")
@Slf4j
public class EmployeeControllerV2 {

    private final EmployeeService service;

    public EmployeeControllerV2(EmployeeService service) {
        this.service = service;
    }

    @Operation(summary = "Add new employee (v2)")
    @PostMapping("/add")
    public EmployeeResponseV2Dto addEmployee(@Valid @RequestBody EmployeeRequestDto dto) {
        return service.saveEmployeeV2(dto);
    }

    @Operation(summary = "Get all employees (v2)")
    @GetMapping("/all")
    public List<EmployeeResponseV2Dto> getAllEmployees() {
        return service.getAllEmployeesV2();
    }

    @Operation(summary = "Get employee by ID (v2)")
    @GetMapping("/{id}")
    public EmployeeResponseV2Dto getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeByIdV2(id);
    }

    @Operation(summary = "Update employee (v2)")
    @PutMapping("/update/{id}")
    public EmployeeResponseV2Dto updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeRequestDto dto) {
        return service.updateEmployeeV2(id, dto);
    }

    @Operation(summary = "Delete employee (v2)")
    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id); // same delete behaviour
        return "Employee deleted successfully! (v2)";
    }
}
