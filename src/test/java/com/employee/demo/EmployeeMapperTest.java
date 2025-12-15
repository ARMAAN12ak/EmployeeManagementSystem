package com.employee.demo;

import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import com.employee.demo.dto.EmployeeResponseV2Dto;
import com.employee.demo.Employee;
import com.employee.demo.mapper.EmployeeMapper;
import com.employee.demo.mapper.EmployeeMapperImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeMapperTest {

    EmployeeMapper mapper = new EmployeeMapperImpl();

    @Test
    void testToEntity() {
        EmployeeRequestDto dto = new EmployeeRequestDto();
        dto.setName("Armaan");

        Employee e = mapper.toEntity(dto);

        assertNotNull(e);
        assertEquals("Armaan", e.getName());
    }

    @Test
    void testToResponseDto() {
        Employee emp = new Employee();
        emp.setId(1L);
        emp.setName("Armaan");

        EmployeeResponseDto dto = mapper.toResponseDto(emp);

        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("Armaan", dto.getName());
    }

    @Test
    void testToV2Response() {
        Employee emp = new Employee();
        emp.setId(1L);
        emp.setName("Armaan");

        EmployeeResponseV2Dto dto = mapper.toV2Response(emp);

        assertNotNull(dto);
        assertEquals("Armaan", dto.getFullName()); // mapped using @Mapping
    }
}
