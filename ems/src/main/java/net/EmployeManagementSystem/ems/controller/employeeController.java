package net.EmployeManagementSystem.ems.controller;

import lombok.AllArgsConstructor;
import net.EmployeManagementSystem.ems.dto.employeeDto;
import net.EmployeManagementSystem.ems.service.employeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class employeeController {

    private employeeService employeeService;

    //Build Add Employee REST API
    @PostMapping
    public ResponseEntity<employeeDto> createEmployee(@RequestBody employeeDto employeeDto){
        employeeDto savedemployee = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedemployee, HttpStatus.CREATED);
    }

    //Build Get Employee REST API
    @GetMapping("{id}")
    public ResponseEntity<employeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
        employeeDto employeeDto = employeeService.getemployeebyId(employeeId);
        return ResponseEntity.ok(employeeDto);
    }

    //BUILD GET ALL EMPLOYEES REST API
    @GetMapping
    public ResponseEntity<List<employeeDto>> getAllEmployees(){
        List<employeeDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    //BUILD UPDATE EMPLOYEE REST API
    @PutMapping("{id}")
    public ResponseEntity<employeeDto> updateEmployee(@PathVariable("id") Long employeeId, @RequestBody employeeDto updatedEmployee){
        employeeDto employeeDto = employeeService.updateEmployee(employeeId, updatedEmployee);
        return ResponseEntity.ok(employeeDto);
    }

    //BUILD DELETE EMPLOYEE REST API
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeId){
        employeeService.deleteEmployee(employeeId);
        return ResponseEntity.ok("Employee deleted successfully!");
    }
}
