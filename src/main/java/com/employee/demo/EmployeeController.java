package com.employee.demo;

import org.springframework.beans.factory.annotation.Autowired; 

import org.springframework.web.bind.annotation.*;

import java.util.List; 

import java.util.Optional; 
import lombok.extern.slf4j.Slf4j;
import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

//@RestController
//public class HomeController{
//	@GetMapping("/")
//	public String home() {
//		return "Welcome Home";
//	}
//}
@RestController
@RequestMapping("/employees")
@Slf4j
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // CREATE
    @Operation(summary = "Add a new employee", description = "Creates a new employee record")
    @PostMapping("/add")
    public EmployeeResponseDto addEmployee(@RequestBody EmployeeRequestDto dto) {
        log.info("API called: POST /employees/add");
        return service.saveEmployee(dto);
    }

    // READ ALL
    @Operation(summary = "Get all employees")
    @GetMapping("/all")
    public List<EmployeeResponseDto> getAllEmployees() {
        log.info("API called: GET /employees/all");
        return service.getAllEmployees();
    }

    // READ ONE
    @Operation(summary = "Get an employee by id", responses = {
    	    @ApiResponse(responseCode = "200", description = "Found"),
    	    @ApiResponse(responseCode = "404", description = "Not found")
    	})
    @GetMapping("/{id}")
    public EmployeeResponseDto getEmployeeById(@PathVariable Long id) {
        log.info("API called: GET /employees/{}", id);
        return service.getEmployeeById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public EmployeeResponseDto updateEmployee(@PathVariable Long id, @RequestBody EmployeeRequestDto dto) {
        log.info("API called: PUT /employees/update/{}", id);
        return service.updateEmployee(id, dto);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        log.info("API called: DELETE /employees/delete/{}", id);
        service.deleteEmployee(id);
        return "Employee deleted successfully!";
    }
}
