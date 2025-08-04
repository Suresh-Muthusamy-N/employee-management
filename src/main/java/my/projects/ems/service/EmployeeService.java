package my.projects.ems.service;

import java.util.List;
import java.util.UUID;

import my.projects.ems.dto.EmployeeRequestDto;
import my.projects.ems.dto.EmployeeResponseDto;

public interface EmployeeService {

    EmployeeResponseDto addEmployee(EmployeeRequestDto employeeRequestDto);
    
    List<EmployeeResponseDto> getAllEmployee();
    
    EmployeeResponseDto getEmployeeById(UUID id);
    
    EmployeeResponseDto updateEmployee(UUID id,EmployeeRequestDto employeeRequestDto);
    
    void deleteEmployee(UUID id);
}
