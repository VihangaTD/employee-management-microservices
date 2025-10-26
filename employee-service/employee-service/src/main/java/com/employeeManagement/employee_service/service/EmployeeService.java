package com.employeeManagement.employee_service.service;

import com.employeeManagement.employee_service.dto.ApiResponseDto;
import com.employeeManagement.employee_service.dto.EmployeeDto;

public interface EmployeeService {
    EmployeeDto saveEmployee(EmployeeDto employeeDto);

    ApiResponseDto getEmployeeById(Long id);
}
