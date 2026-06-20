package net.EmployeManagementSystem.ems.repository;

import net.EmployeManagementSystem.ems.entity.employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repository extends JpaRepository <employee, Long>{
}
