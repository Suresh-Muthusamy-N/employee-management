package my.projects.ems.mapper;

import my.projects.ems.dto.EmployeeRequestDto;
import my.projects.ems.dto.EmployeeResponseDto;
import my.projects.ems.entity.Employee;

public class EmployeeMapper {

	public static Employee mapToEmployee(EmployeeRequestDto employeeRequestDto) {
		
		Employee employee  = new Employee();
		employee.setFirstName(employeeRequestDto.getFirstName());
		employee.setLastName(employeeRequestDto.getLastName());
		employee.setEmail(employeeRequestDto.getEmail());
		return employee;
		
	}
	
	public static EmployeeResponseDto mapToEmployeeResponseDto(Employee employee) {
		EmployeeResponseDto employeeResponseDto = new EmployeeResponseDto();
		
		employeeResponseDto.setEmployeeId(employee.getId());
		employeeResponseDto.setFirstName(employee.getFirstName());
		employeeResponseDto.setLastName(employee.getLastName());
		employeeResponseDto.setEmail(employee.getEmail());
		
		return employeeResponseDto;
	}
}
