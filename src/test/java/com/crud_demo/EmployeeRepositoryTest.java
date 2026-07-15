package com.crud_demo;

import com.crud_demo.entity.Employee;
import com.crud_demo.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmployeeRepositoryTest {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Test
	void saveEmployee() {

		Employee emp = new Employee();
		emp.setName("John");
		emp.setEmailid("john@gmail.com");
		emp.setMobile("1234567890");

		employeeRepository.save(emp);

		System.out.println("Employee saved");
	}
}