package com.employee.demo;

import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import com.employee.demo.dto.EmployeeResponseV2Dto;
import com.employee.demo.Employee;
import com.employee.demo.mapper.EmployeeMapper;
import com.employee.demo.EmployeeRepository;
import com.employee.demo.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repo;

    @Mock
    private EmployeeMapper mapper;

    @InjectMocks
    private EmployeeService service;

    @Test
    void testSaveEmployee() {
        EmployeeRequestDto req = new EmployeeRequestDto();
        req.setName("Armaan");

        Employee entity = new Employee();
        entity.setName("Armaan");

        Employee saved = new Employee();
        saved.setId(1L);
        saved.setName("Armaan");

        EmployeeResponseDto resp = new EmployeeResponseDto();
        resp.setId(1L);
        resp.setName("Armaan");

        when(mapper.toEntity(req)).thenReturn(entity);
        when(repo.save(entity)).thenReturn(saved);
        when(mapper.toResponseDto(saved)).thenReturn(resp);

        EmployeeResponseDto result = service.saveEmployee(req);

        assertEquals(1L, result.getId());
    }

    @Test
    void testGetAllEmployees() {
        Employee emp = new Employee();
        emp.setId(1L);

        when(repo.findAll()).thenReturn(List.of(emp));

        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(1L);

        when(mapper.toResponseDto(emp)).thenReturn(dto);

        List<EmployeeResponseDto> result = service.getAllEmployees();

        assertEquals(1, result.size());
    }

    @Test
    void testGetEmployeeById() {
        Employee emp = new Employee();
        emp.setId(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(emp));

        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(1L);

        when(mapper.toResponseDto(emp)).thenReturn(dto);

        EmployeeResponseDto result = service.getEmployeeById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void testDeleteEmployee() {
        Employee emp = new Employee();
        emp.setId(1L);

        when(repo.findById(1L)).thenReturn(Optional.of(emp));

        doNothing().when(repo).delete(emp);

        service.deleteEmployee(1L);

        verify(repo).delete(emp);
    }
    @Test
    void testSaveEmployeeV2() {
        EmployeeRequestDto req = new EmployeeRequestDto();
        req.setName("Armaan");

        Employee emp = new Employee();
        emp.setName("Armaan");

        Employee saved = new Employee();
        saved.setId(1L);
        saved.setName("Armaan");

        EmployeeResponseV2Dto resp = new EmployeeResponseV2Dto();
        resp.setFullName("Armaan");

        when(mapper.toEntity(req)).thenReturn(emp);
        when(repo.save(emp)).thenReturn(saved);
        when(mapper.toV2Response(saved)).thenReturn(resp);

        EmployeeResponseV2Dto result = service.saveEmployeeV2(req);

        assertEquals("Armaan", result.getFullName());
    }

    @Test
    void testGetAllEmployeesV2() {
        Employee emp = new Employee();
        emp.setId(1L);

        EmployeeResponseV2Dto dto = new EmployeeResponseV2Dto();
        dto.setFullName("Armaan");

        when(repo.findAll()).thenReturn(List.of(emp));
        when(mapper.toV2Response(emp)).thenReturn(dto);

        List<EmployeeResponseV2Dto> result = service.getAllEmployeesV2();

        assertEquals(1, result.size());
    }

    @Test
    void testGetEmployeeByIdV2() {
        Employee emp = new Employee();
        emp.setId(1L);

        EmployeeResponseV2Dto dto = new EmployeeResponseV2Dto();
        dto.setFullName("Armaan");

        when(repo.findById(1L)).thenReturn(Optional.of(emp));
        when(mapper.toV2Response(emp)).thenReturn(dto);

        EmployeeResponseV2Dto result = service.getEmployeeByIdV2(1L);

        assertEquals("Armaan", result.getFullName());
    }

    @Test
    void testUpdateEmployeeV2() {
        EmployeeRequestDto req = new EmployeeRequestDto();
        req.setName("Updated");

        Employee emp = new Employee();
        emp.setId(1L);

        Employee updated = new Employee();
        updated.setId(1L);
        updated.setName("Updated");

        EmployeeResponseV2Dto dto = new EmployeeResponseV2Dto();
        dto.setFullName("Updated");

        when(repo.findById(1L)).thenReturn(Optional.of(emp));
        when(repo.save(emp)).thenReturn(updated);
        when(mapper.toV2Response(updated)).thenReturn(dto);

        EmployeeResponseV2Dto result = service.updateEmployeeV2(1L, req);

        assertEquals("Updated", result.getFullName());
    }
}