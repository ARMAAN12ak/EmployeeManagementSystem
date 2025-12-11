package com.employee.demo;

import org.springframework.beans.factory.annotation.Autowired; 

import org.springframework.stereotype.Service;

import java.util.List; 

import java.util.Optional; 
import lombok.extern.slf4j.Slf4j;
import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import com.employee.demo.mapper.EmployeeMapper;

 

@Service 
@Slf4j
public class EmployeeService { 

 

@Autowired 

private final EmployeeRepository repository;
private final EmployeeMapper mapper;

public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
    this.repository = repository;
    this.mapper = mapper;
}
 

// Create Employee 

public EmployeeResponseDto saveEmployee(EmployeeRequestDto dto) {
    log.info("Saving new employee: {}", dto.getName());
    Employee emp = mapper.toEntity(dto);
    Employee saved = repository.save(emp);
    return mapper.toResponseDto(saved);
}
 

// Get All Employees 

public List<EmployeeResponseDto> getAllEmployees() {
    log.info("Fetching all employees");
    return repository.findAll()
            .stream()
            .map(mapper::toResponseDto)
            .toList();
}


 

// Get Employee By ID 

public EmployeeResponseDto getEmployeeById(Long id) {
    log.info("Fetching employee id={}", id);
    Employee emp = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    return mapper.toResponseDto(emp);
}


 

// Update Employee 

public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto dto) {
    log.info("Updating employee id={}", id);

    Employee emp = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));

    emp.setName(dto.getName());
    emp.setDepartment(dto.getDepartment());
    emp.setSalary(dto.getSalary());

    Employee updated = repository.save(emp);
    return mapper.toResponseDto(updated);
}


 

// Delete Employee 

public void deleteEmployee(Long id) {
    log.warn("Deleting employee id={}", id);
    Employee emp = repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
    repository.delete(emp);
}
}