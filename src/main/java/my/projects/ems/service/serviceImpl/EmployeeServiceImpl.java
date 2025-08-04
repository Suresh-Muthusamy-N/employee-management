package my.projects.ems.service.serviceImpl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import my.projects.ems.dto.EmployeeRequestDto;
import my.projects.ems.dto.EmployeeResponseDto;
import my.projects.ems.entity.Employee;
import my.projects.ems.exception.EmployeeNotFoundException;
import my.projects.ems.mapper.EmployeeMapper;
import my.projects.ems.repository.EmployeeRepository;
import my.projects.ems.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	private EmployeeRepository employeeRepository;
	
	//Constructor Injection
	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	//Add Employee
	@Override
	public EmployeeResponseDto addEmployee(EmployeeRequestDto employeeRequestDto) {
		
		Employee employee = EmployeeMapper.mapToEmployee(employeeRequestDto);		
		Employee savedEmployee =  employeeRepository.save(employee);		
		EmployeeResponseDto employeeResponseDto = EmployeeMapper.mapToEmployeeResponseDto(savedEmployee);
		return employeeResponseDto;
	}

	//Get all employee
	@Override
	public List<EmployeeResponseDto> getAllEmployee() {
		
		List<Employee> emloyeeList = employeeRepository.findAll();
		
		List<EmployeeResponseDto> finalResponse = emloyeeList.stream()
															 .map((employee) -> EmployeeMapper.mapToEmployeeResponseDto(employee))
															 .collect(Collectors.toList());
		return finalResponse;
	}

	//Get employee by Id
	@Override
	public EmployeeResponseDto getEmployeeById(UUID id) {
		Employee employee = employeeRepository.findById(id)
											  .orElseThrow(() -> new EmployeeNotFoundException("Employee details not found with the id : " + id));
		EmployeeResponseDto responseDto = EmployeeMapper.mapToEmployeeResponseDto(employee);
		return responseDto;
	}

	@Override
	public EmployeeResponseDto updateEmployee(UUID id, EmployeeRequestDto employeeRequestDto) {
		Employee employee =  employeeRepository.findById(id)
						  					   .orElseThrow(() -> new EmployeeNotFoundException("Employee details not found with the id : " + id));
		employee.setFirstName(employeeRequestDto.getFirstName());
		employee.setLastName(employeeRequestDto.getLastName());
		employee.setEmail(employeeRequestDto.getEmail());
		Employee updateSaved = employeeRepository.save(employee);		
		
		return EmployeeMapper.mapToEmployeeResponseDto(updateSaved);
	}

	@Override
	public void deleteEmployee(UUID id) {
		employeeRepository.findById(id)
		   .orElseThrow(() -> new EmployeeNotFoundException("Employee details not found with the id : " + id));
		
		employeeRepository.deleteById(id);
		
	}

}
