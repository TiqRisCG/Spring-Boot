package com.gorkemkilic.controller;

import com.gorkemkilic.dto.DtoEmployee;
import com.gorkemkilic.model.RootEntity;

public interface RestEmployeeController {
	
	public RootEntity<DtoEmployee> findEmployeeById(Long id);

}
