package my.projects.ems.dto;

import java.util.UUID;

public class EmployeeResponseDto {
	
	private UUID employeeId;
	private String firstName;
	private String lastName;
	private String email;
	
	//All args constructor
	public EmployeeResponseDto(UUID employeeId, String firstName, String lastName, String email) {
		super();
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

	//No args constructor
	public EmployeeResponseDto() {
		super();
	}

	
	//Getters and Setters
	public UUID getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(UUID employeeId) {
		this.employeeId = employeeId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
}
