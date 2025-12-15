package com.employee.demo.mapper;

import com.employee.demo.Employee;
import com.employee.demo.dto.EmployeeRequestDto;
import com.employee.demo.dto.EmployeeResponseDto;
import com.employee.demo.dto.EmployeeResponseV2Dto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    // DTO → Entity
    Employee toEntity(EmployeeRequestDto dto);

    // Entity → DTO (V1)
    EmployeeResponseDto toResponseDto(Employee emp);

    // Entity → DTO (V2)
    @Mapping(target = "fullName", source = "name")
    EmployeeResponseV2Dto toV2Response(Employee emp);
}
