package com.bugtrackingapi.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bugtrackingapi.entity.Application;
import com.bugtrackingapi.entity.Bug;
import com.bugtrackingapi.exception.ApplicationNotFoundException;
import com.bugtrackingapi.exception.BugNotFoundException;
import com.bugtrackingapi.model.ApplicationRequest;
import com.bugtrackingapi.model.ApplicationVO;
import com.bugtrackingapi.model.BugRequest;
import com.bugtrackingapi.model.BugVO;
import com.bugtrackingapi.repository.BugRepository;

@Service
public class BugServiceImpl implements IBugService{
	
	private static final Logger LOGGER = LoggerFactory.getLogger(BugServiceImpl.class);

	
	@Autowired
	BugRepository bugRepository;
	
	@Override
	public List<BugVO> findAll() {
        LOGGER.info("Inside BugServiceImpl findAll() method...");
        List<Bug> bugs = bugRepository.findAll();
        LOGGER.info("Fetching all bugs response: {}", bugs);

        //return bugs.stream().map(bug -> {
        List<BugVO>bugVOS = bugs.parallelStream().map(bug ->{
            BugVO bugVO = new BugVO();
            bugVO.setId(bug.getId());
            bugVO.setType(bug.getType());
            bugVO.setApplicationImpacted(bug.getApplicationImpacted());
            bugVO.setAssignedTo(bug.getAssignedTo());
            bugVO.setCreatedOn(bug.getCreatedOn());
            bugVO.setCreatedBy(bug.getCreatedBy());
            bugVO.setStatus(bug.getStatus());
            bugVO.setDescription(bug.getDescription());
            bugVO.setApplication(bug.getApplication());
            bugVO.setRelease(bug.getRelease());
            return bugVO;
        }).collect(Collectors.toList());
		return bugVOS;
       
    }
	
	//retrieve the bug by id
	@Override
	public BugVO findById(int bugId) throws BugNotFoundException{
		LOGGER.info("Inside BugServiceImpl findById method...");
		Optional<Bug>bug = bugRepository.findById(bugId);
		LOGGER.info("Fetching an bug response: {}", bug);
		
		if(!bug.isPresent()) {
			LOGGER.error("No such bug exists");
		}else {
			BugVO bugVO = new BugVO();
			bugVO.setId(bug.get().getId());
			bugVO.setType(bug.get().getType());
			bugVO.setApplicationImpacted(bug.get().getApplicationImpacted());
			bugVO.setAssignedTo(bug.get().getAssignedTo());
            bugVO.setCreatedOn(bug.get().getCreatedOn());
            bugVO.setCreatedBy(bug.get().getCreatedBy());
            bugVO.setStatus(bug.get().getStatus());
            bugVO.setDescription(bug.get().getDescription());
            bugVO.setApplication(bug.get().getApplication());
            bugVO.setRelease(bug.get().getRelease());
            return bugVO;
		}
		return null;
	}
	
	//create or update the bug
	@Override
	public BugVO save(BugRequest bugRequest) throws BugNotFoundException{
		LOGGER.info("Inside the BugServiceImpl.save method and param, bugRequest:{}", bugRequest);
		
		if(bugRequest == null) {
			LOGGER.info("Invalid bug request");
			throw new BugNotFoundException("invalid bug request");
		}
		
		Bug bug = new Bug();
		if(bugRequest.getId() > 0) {
			bug.setId(bugRequest.getId());	
		}
		bug.setType(bugRequest.getType());
		bug.setApplicationImpacted(bugRequest.getApplicationImpacted());
		bug.setApplicationImpacted(bugRequest.getApplicationImpacted());
		bug.setAssignedTo(bugRequest.getAssignedTo());
		bug.setCreatedBy(bugRequest.getCreatedBy());
		bug.setDescription(bugRequest.getDescription());
		
	    
	    Bug bugResponse = bugRepository.save(bug);	
	    BugVO bugVO = null;
	    if(bugResponse != null) {
	    	LOGGER.info("Bug Response, bugResponse:{}", bugResponse);
	    	bugVO = new BugVO();
	    	 bugVO.setId(bug.getId());
	            bugVO.setType(bug.getType());
	            bugVO.setApplicationImpacted(bug.getApplicationImpacted());
	            bugVO.setAssignedTo(bug.getAssignedTo());
	            bugVO.setCreatedOn(bug.getCreatedOn());
	            bugVO.setCreatedBy(bug.getCreatedBy());
	            bugVO.setStatus(bug.getStatus());
	            bugVO.setDescription(bug.getDescription());
	            bugVO.setApplication(bug.getApplication());
	            bugVO.setRelease(bug.getRelease());
	            
	    }
	    return bugVO;
	    
	}

	//deleting the bug by id
	@Override
	public String delete(int id) throws BugNotFoundException {
		LOGGER.info("Input to bugServiceImpl.delete, id: {}", id);
		if(id < 0) {
			LOGGER.info("Invalid bug id");
			throw new BugNotFoundException("Invalid bug id");
		}
		try {
			bugRepository.deleteById(id);
		}catch(Exception ex) {
			LOGGER.error("Exception while delteing the bug");
			throw new BugNotFoundException("Exception while deleting bug");
		}
		return "Bug has been deleted";
	}

	//retrieve bug by type
	@Override
	public BugVO findByType(String type) throws BugNotFoundException {
		LOGGER.info("Inside BugServiceImpl.findByType and type:{}", type);
		BugVO bugVO = null;
		if(type == null) {
			LOGGER.info("Invalid bug type: {}", type);
			throw new BugNotFoundException("Bug is not valid");
		}
		Optional<Bug> bug = bugRepository.findByType(type);
		LOGGER.info("Default findByType invoked successfully!!!");
		
		if(bug.isPresent()) {
			LOGGER.info("Bug details for the type {} and the value: {}", type, bug.get());
			bugVO = new BugVO() ;
		
			bugVO.setType(bug.get().getType());
            bugVO.setApplicationImpacted(bug.get().getApplicationImpacted());
            bugVO.setAssignedTo(bug.get().getAssignedTo());
            bugVO.setCreatedOn(bug.get().getCreatedOn());
            bugVO.setCreatedBy(bug.get().getCreatedBy());
            bugVO.setStatus(bug.get().getStatus());
            bugVO.setDescription(bug.get().getDescription());
            bugVO.setApplication(bug.get().getApplication());
            bugVO.setRelease(bug.get().getRelease());
			
		}
		return bugVO;
	}
}
