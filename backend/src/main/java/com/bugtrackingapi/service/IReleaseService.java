package com.bugtrackingapi.service;

import java.util.List;

import com.bugtrackingapi.exception.ReleaseNotFoundException;
import com.bugtrackingapi.model.ReleaseRequest;
import com.bugtrackingapi.model.ReleaseVO;

public interface IReleaseService{
	
	List<ReleaseVO> findAll();
	
	//find release by id
	ReleaseVO findById(int id) throws ReleaseNotFoundException;
	
	//create or update the release
	ReleaseVO save(ReleaseRequest releaseRequest) throws ReleaseNotFoundException;
	
	//delete the release by id
	String delete (int id) throws ReleaseNotFoundException;
	
	//find release by name
	ReleaseVO findByName(String Name) throws ReleaseNotFoundException;
	
}
