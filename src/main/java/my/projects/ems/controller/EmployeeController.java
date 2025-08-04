package my.projects.ems.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import my.projects.ems.dto.EmployeeRequestDto;
import my.projects.ems.dto.EmployeeResponseDto;
import my.projects.ems.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	
	private EmployeeService employeeService;
	
	//Constructor Injection
	public EmployeeController(EmployeeService employeeService) {
		super();
		this.employeeService = employeeService;
	}

	
	@PostMapping()
	public ResponseEntity<EmployeeResponseDto> addEmployee(@RequestBody EmployeeRequestDto employeeRequestDto){
		EmployeeResponseDto responseDto = employeeService.addEmployee(employeeRequestDto);		
		return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeResponseDto>> getAllEmployee(){
		List<EmployeeResponseDto> responseList = employeeService.getAllEmployee();
		return new ResponseEntity<>(responseList, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable("id") UUID id){
		EmployeeResponseDto response = employeeService.getEmployeeById(id);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@PutMapping("/{id}/update")
	public ResponseEntity<EmployeeResponseDto> updateEmployee(@PathVariable("id") UUID id, @RequestBody EmployeeRequestDto employeeRequestDto){		
		EmployeeResponseDto response = employeeService.updateEmployee(id, employeeRequestDto);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}/delete")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") UUID id){
		employeeService.deleteEmployee(id);
		return ResponseEntity.ok("Employee deleted Successfully");		
	}
}
