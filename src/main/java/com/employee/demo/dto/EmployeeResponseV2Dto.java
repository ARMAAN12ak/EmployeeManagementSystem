package com.employee.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @NoArgsConstructor @AllArgsConstructor
public class EmployeeResponseV2Dto {
    private Long id;
    private String fullName;   // changed from 'name' to 'fullName'
    private String department;
    // intentionally omit salary in v2 to demonstrate a breaking change example
}
