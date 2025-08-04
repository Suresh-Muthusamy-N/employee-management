package my.projects.ems.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import my.projects.ems.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, UUID>{

}
