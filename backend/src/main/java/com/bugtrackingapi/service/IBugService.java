package com.bugtrackingapi.service;

import java.util.List;

import com.bugtrackingapi.exception.BugNotFoundException;
import com.bugtrackingapi.model.BugRequest;
import com.bugtrackingapi.model.BugVO;

public interface IBugService {
	
	List<BugVO> findAll();
	
	//find bug by id
	BugVO findById(int id) throws BugNotFoundException;
	
	//create or update the bug
	BugVO save(BugRequest bugRequest) throws BugNotFoundException;
	
	//delete the bug by id
	String delete (int id) throws BugNotFoundException;
	
	//find bug by type
	BugVO findByType(String type) throws BugNotFoundException;
	
	

}
