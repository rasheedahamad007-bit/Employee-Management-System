package net.EmployeManagementSystem.ems.service.impl;

import lombok.AllArgsConstructor;
import net.EmployeManagementSystem.ems.Mapper.employeeMapper;
import net.EmployeManagementSystem.ems.dto.employeeDto;
import net.EmployeManagementSystem.ems.entity.employee;
import net.EmployeManagementSystem.ems.exception.ResourceNotFoundException;
import net.EmployeManagementSystem.ems.repository.repository;
import net.EmployeManagementSystem.ems.service.employeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class employeeServiceImpl implements employeeService {

    private repository repository;
    @Override
    public employeeDto createEmployee(employeeDto employeeDto) {

        employee employee = employeeMapper.mapToemployee(employeeDto);
        employee savedemployee = repository.save(employee);
        return employeeMapper.maptoemployeeDto(savedemployee);
    }

    @Override
    public employeeDto getemployeebyId(Long employeeId) {
        employee employee = repository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee Do not exist with the given id : " + employeeId));
        return employeeMapper.maptoemployeeDto(employee);
    }

    @Override
    public List<employeeDto> getAllEmployees() {
        List <employee> employees = repository.findAll();
        return employees.stream().map((employee) -> employeeMapper.maptoemployeeDto(employee))
                .collect(Collectors.toList());
    }

    @Override
    public employeeDto updateEmployee(Long employeeId, employeeDto updatedEmployee) {
        employee employee = repository.findById(employeeId).orElseThrow(
                ()-> new ResourceNotFoundException("Employee doesn't exist with the given id:" + employeeId)
        );

        employee.setFirstname(updatedEmployee.getFirstName());
        employee.setLastname(updatedEmployee.getLastName());
        employee.setEmail(updatedEmployee.getEmail());

        employee updatedEmployeeObj = repository.save(employee);

        return employeeMapper.maptoemployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeId) {

        employee employee = repository.findById(employeeId).orElseThrow(
                ()-> new ResourceNotFoundException("Employee doesn't exist with the given id:" + employeeId)
        );

        repository.deleteById(employeeId);
    }
}