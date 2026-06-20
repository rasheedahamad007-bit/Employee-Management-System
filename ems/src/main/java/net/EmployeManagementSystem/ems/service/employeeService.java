package net.EmployeManagementSystem.ems.service;

import net.EmployeManagementSystem.ems.dto.employeeDto;

import java.util.List;

public interface employeeService {
    employeeDto createEmployee(employeeDto employeeDto);

    employeeDto getemployeebyId(Long employeeId);

    List<employeeDto> getAllEmployees();

    employeeDto updateEmployee(Long employeeId, employeeDto updatedEmployee);

    void deleteEmployee(Long employeeId);
}
