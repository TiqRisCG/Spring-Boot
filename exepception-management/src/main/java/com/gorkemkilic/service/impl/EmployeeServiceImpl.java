package com.gorkemkilic.service.impl;

import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gorkemkilic.dto.DtoDepartment;
import com.gorkemkilic.dto.DtoEmployee;
import com.gorkemkilic.exception.BaseException;
import com.gorkemkilic.exception.ErrorMessage;
import com.gorkemkilic.exception.MessageType;
import com.gorkemkilic.model.Department;
import com.gorkemkilic.model.Employee;
import com.gorkemkilic.repository.EmployeeRepository;
import com.gorkemkilic.service.IEmployeeService;

@Service
public class EmployeeServiceImpl implements IEmployeeService {
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override
	public DtoEmployee findEmployeeById(Long id) {
		DtoEmployee dtoEmployee = new DtoEmployee ();
		DtoDepartment dtoDepartment = new DtoDepartment();
		
		Optional<Employee> optional = employeeRepository.findById(id);
		if(optional.isEmpty()) {
			throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,id.toString()));
			
		}
		Employee employee = optional.get();
		Department department = employee.getDepartment();
		BeanUtils.copyProperties(employee, dtoEmployee);
		BeanUtils.copyProperties(department, dtoDepartment);
		
		dtoEmployee.setDepartment(dtoDepartment);
		
		return dtoEmployee;
	}

}
