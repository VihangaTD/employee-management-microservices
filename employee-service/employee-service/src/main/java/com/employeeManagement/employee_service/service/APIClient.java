package com.employeeManagement.employee_service.service;

import com.employeeManagement.employee_service.dto.DepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8080",value = "DEPARTMENT-SERVICE")
@FeignClient(name = "department-service")
public interface APIClient {

    @GetMapping("api/department/{department-code}")
    DepartmentDto getDepartment(@PathVariable(value = "department-code")String departmentCode);

}
