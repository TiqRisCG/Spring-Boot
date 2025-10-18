package com.gorkemkilic.service;

import com.gorkemkilic.dto.DtoEmployee;


public interface IEmployeeService {
	
	public DtoEmployee findEmployeeById(Long id);
}
