package com.employee.demo;

import com.employee.demo.EmployeeController;
import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import com.employee.demo.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeControllerTest {

    @Mock
    private EmployeeService service;

    @InjectMocks
    private EmployeeController controller;

    @Test
    void testAddEmployee() {
        EmployeeRequestDto req = new EmployeeRequestDto();
        req.setName("Armaan");

        EmployeeResponseDto resp = new EmployeeResponseDto();
        resp.setId(1L);
        resp.setName("Armaan");

        when(service.saveEmployee(req)).thenReturn(resp);

        ResponseEntity<EmployeeResponseDto> response = controller.addEmployee(req);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Armaan", response.getBody().getName());
        verify(service, times(1)).saveEmployee(req);
    }

    @Test
    void testGetAllEmployees() {
        EmployeeResponseDto r1 = new EmployeeResponseDto(); r1.setId(1L); r1.setName("A");
        EmployeeResponseDto r2 = new EmployeeResponseDto(); r2.setId(2L); r2.setName("B");
        List<EmployeeResponseDto> list = new ArrayList<>();
        list.add(r1); list.add(r2);

        when(service.getAllEmployees()).thenReturn(list);

        ResponseEntity<java.util.List<EmployeeResponseDto>> response = controller.getAllEmployees();

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(2, response.getBody().size());
        verify(service, times(1)).getAllEmployees();
    }

    @Test
    void testGetEmployeeById() {
        EmployeeResponseDto resp = new EmployeeResponseDto();
        resp.setId(1L); resp.setName("Armaan");

        when(service.getEmployeeById(1L)).thenReturn(resp);

        ResponseEntity<EmployeeResponseDto> response = controller.getEmployeeById(1L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1L, response.getBody().getId());
        verify(service, times(1)).getEmployeeById(1L);
    }

    @Test
    void testUpdateEmployee() {
        EmployeeRequestDto req = new EmployeeRequestDto(); req.setName("Updated");
        EmployeeResponseDto resp = new EmployeeResponseDto(); resp.setId(1L); resp.setName("Updated");

        when(service.updateEmployee(1L, req)).thenReturn(resp);

        ResponseEntity<EmployeeResponseDto> response = controller.updateEmployee(1L, req);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Updated", response.getBody().getName());
        verify(service, times(1)).updateEmployee(1L, req);
    }

    @Test
    void testDeleteEmployee() {
        doNothing().when(service).deleteEmployee(1L);

        ResponseEntity<String> response = controller.deleteEmployee(1L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals("Employee deleted successfully!", response.getBody());
        verify(service, times(1)).deleteEmployee(1L);
    }
}
