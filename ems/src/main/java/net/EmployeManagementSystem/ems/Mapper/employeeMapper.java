package net.EmployeManagementSystem.ems.Mapper;

import net.EmployeManagementSystem.ems.dto.employeeDto;
import net.EmployeManagementSystem.ems.entity.employee;

public class employeeMapper {

    public static employeeDto maptoemployeeDto(employee employee){
        return new employeeDto(
                employee.getId(),
                employee.getFirstname(),
                employee.getLastname(),
                employee.getEmail()
        );
    }

    public static employee mapToemployee(employeeDto employeeDto){
        return new employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }
}
