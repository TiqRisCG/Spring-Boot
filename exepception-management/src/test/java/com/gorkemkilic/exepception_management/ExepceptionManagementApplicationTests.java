package com.gorkemkilic.exepception_management;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.gorkemkilic.dto.DtoEmployee;
import com.gorkemkilic.service.IEmployeeService;
import com.gorkemkilic.starter.ExepceptionManagemenStarter;

@SpringBootTest(classes = {ExepceptionManagemenStarter.class})
class ExepceptionManagementApplicationTests {
	
	@Autowired
	private IEmployeeService employeeService;
	
	@BeforeEach
	public void beforeEach() {
		System.out.println("beforeEach çalıştı ");
	}
	
	@Test
	public void testFindEmployeeById() {
		DtoEmployee employee = employeeService.findEmployeeById(4L);
		
		assertNotNull(employee);
	}
	@AfterEach
	public void afterEach() {
		System.out.println("afterEach çalıştı ");
	}

}
