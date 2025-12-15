package com.employee.demo;

import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseV2Dto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeControllerV2Test {

    @Mock
    private EmployeeService service;

    @InjectMocks
    private EmployeeControllerV2 controller;

    @Test
    void testAddEmployeeV2() {
        EmployeeRequestDto req = new EmployeeRequestDto();
        req.setName("Armaan");

        EmployeeResponseV2Dto resp = new EmployeeResponseV2Dto();
        resp.setFullName("Armaan");

        when(service.saveEmployeeV2(req)).thenReturn(resp);

        EmployeeResponseV2Dto result = controller.addEmployee(req);

        assertEquals("Armaan", result.getFullName());
    }

    @Test
    void testGetAllEmployeesV2() {
        EmployeeResponseV2Dto r1 = new EmployeeResponseV2Dto();
        r1.setFullName("A");
        EmployeeResponseV2Dto r2 = new EmployeeResponseV2Dto();
        r2.setFullName("B");

        when(service.getAllEmployeesV2()).thenReturn(List.of(r1, r2));

        List<EmployeeResponseV2Dto> list = controller.getAllEmployees();

        assertEquals(2, list.size());
    }

    @Test
    void testGetEmployeeByIdV2() {
        EmployeeResponseV2Dto resp = new EmployeeResponseV2Dto();
        resp.setFullName("Armaan");

        when(service.getEmployeeByIdV2(1L)).thenReturn(resp);

        EmployeeResponseV2Dto result = controller.getEmployeeById(1L);

        assertEquals("Armaan", result.getFullName());
    }

    @Test
    void testUpdateEmployeeV2() {
        EmployeeRequestDto req = new EmployeeRequestDto();
        req.setName("Updated");

        EmployeeResponseV2Dto resp = new EmployeeResponseV2Dto();
        resp.setFullName("Updated");

        when(service.updateEmployeeV2(1L, req)).thenReturn(resp);

        EmployeeResponseV2Dto result = controller.updateEmployee(1L, req);

        assertEquals("Updated", result.getFullName());
    }

    @Test
    void testDeleteEmployeeV2() {
        doNothing().when(service).deleteEmployee(1L);

        String message = controller.deleteEmployee(1L);

        assertEquals("Employee deleted successfully! (v2)", message);
        verify(service).deleteEmployee(1L);
    }
}
