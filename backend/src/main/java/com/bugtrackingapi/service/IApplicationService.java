package com.bugtrackingapi.service;

import java.util.List;

import com.bugtrackingapi.exception.ApplicationNotFoundException;
import com.bugtrackingapi.model.ApplicationRequest;
import com.bugtrackingapi.model.ApplicationVO;

public interface IApplicationService {
	
	List<ApplicationVO>findAll(); 
	
	//find an application by its ID
	ApplicationVO findById(int id) throws ApplicationNotFoundException;
	
	//create or update the application
	ApplicationVO save(ApplicationRequest applicationRequest) throws ApplicationNotFoundException;
	
	//delete an application by ID
	String delete (int id) throws ApplicationNotFoundException;
	
	//find an application by its name
	ApplicationVO findByName(String name) throws ApplicationNotFoundException;
	
}
