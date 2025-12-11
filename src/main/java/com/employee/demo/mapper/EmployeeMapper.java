package com.employee.demo.mapper;

import com.employee.demo.Employee;
import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // Map request DTO -> entity
    Employee toEntity(EmployeeRequestDto dto);

    // Map entity -> response DTO
    EmployeeResponseDto toResponseDto(Employee emp);
}
