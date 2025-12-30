package com.bugtrackingapi.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bugtrackingapi.entity.Application;
import com.bugtrackingapi.exception.ApplicationNotFoundException;
import com.bugtrackingapi.model.ApplicationRequest;
import com.bugtrackingapi.model.ApplicationVO;
import com.bugtrackingapi.repository.ApplicationRepository;

@Service
public class ApplicationServiceImpl implements IApplicationService{
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationServiceImpl.class);
	
	
	@Autowired
	ApplicationRepository applicationRepository;
	
	@Override
	public List<ApplicationVO> findAll() {
		LOGGER.info("Inside ApplicationServiceImpl finalAll method....");
		List<Application>applications = applicationRepository.findAll();
		LOGGER.info("Fetching all applications response: {}", applications);
		
		List<ApplicationVO>applicationVOS = applications.parallelStream().map(application ->{
			ApplicationVO applicationVO = new ApplicationVO();
			
			applicationVO.setId(application.getId());
			applicationVO.setName(application.getName());
			applicationVO.setDescription(application.getDescription());
			applicationVO.setOwner(application.getOwner());
			//applicationVO.setcreatedOn(application.getcreatedOn());
			applicationVO.setCreatedOn(application.getCreatedOn());
			return applicationVO;
     		
		}).collect(Collectors.toList());
			return applicationVOS;
		
	}
	
	//retrieve an application by id
	@Override
	public ApplicationVO findById(int applicationId) throws ApplicationNotFoundException{
		LOGGER.info("Inside ApplicationServiceImpl findById method...");
		Optional<Application>application = applicationRepository.findById(applicationId);
		LOGGER.info("Fetching an application response: {}", application);
		
		if(!application.isPresent()) {
			LOGGER.error("No such application exists");
		}else {
			ApplicationVO applicationVO = new ApplicationVO();
			applicationVO.setId(application.get().getId());
			applicationVO.setName(application.get().getName());
			applicationVO.setDescription(application.get().getDescription());
			applicationVO.setOwner(application.get().getOwner());
			applicationVO.setCreatedOn(application.get().getCreatedOn());
		}
		return null;
	}
	
	//create or update an application
	@Override
	public ApplicationVO save(ApplicationRequest applicationRequest) throws ApplicationNotFoundException{
		LOGGER.info("Inside the ApplicationServiceImpl.save method and param, aplliationRequest:{}", applicationRequest);
		
		if(applicationRequest == null) {
			LOGGER.info("Invalid application request");
			throw new ApplicationNotFoundException("invalid application request");
		}
		
		Application application = new Application();
		if(applicationRequest.getId() > 0) {
			application.setId(applicationRequest.getId());	
		}
		application.setName(applicationRequest.getName());
	    application.setDescription(applicationRequest.getDescription());
	    application.setOwner(applicationRequest.getOwner());
	    application.setCreatedOn(applicationRequest.getCreatedOn());
	    
	    Application applicationResponse = applicationRepository.save(application);	
	    ApplicationVO applicationVO = null;
	    if(applicationResponse != null) {
	    	LOGGER.info("Application Response, applicationResponse:{}", applicationResponse);
	    	applicationVO = new ApplicationVO();
	    	applicationVO.setId(application.getId());
	    	applicationVO.setName(application.getName());
	    	applicationVO.setOwner(application.getOwner());
	    	applicationVO.setDescription(application.getDescription());
	    	applicationVO.setCreatedOn(application.getCreatedOn());
	    }
	    return applicationVO;
	    
	 }
	
	
	//deleting an application by id
	@Override
	public String delete(int id) throws ApplicationNotFoundException {
		LOGGER.info("Input to applicationServiceImpl.delete, id: {}", id);
		if(id < 0) {
			LOGGER.info("Invalid application id");
			throw new ApplicationNotFoundException("Invalid application id");
		}
		try {
			applicationRepository.deleteById(id);
		}catch(Exception ex) {
			LOGGER.error("Exception while delteing the application");
			throw new ApplicationNotFoundException("Exception while deleting application");
		}
		return "Application has been deleted";
	}
	
	
	//retrieve an application by name.
	@Override
	public ApplicationVO findByName(String name) throws ApplicationNotFoundException {
		LOGGER.info("Inside ApplicationServiceImpl.findByName and name:{}", name);
		ApplicationVO applicationVO = null;
		if(name == null) {
			LOGGER.info("Invalid application name: {}", name);
			throw new ApplicationNotFoundException("Application is not valid");
		}
		Optional<Application> application = applicationRepository.findByName(name);
		LOGGER.info("Default findByName invoked successfully!!!");
		
		if(application.isPresent()) {
			LOGGER.info("Application details for the name {} and the value: {}", name, application.get());
			applicationVO = new ApplicationVO() ;
		
			applicationVO.setId(application.get().getId());
			applicationVO.setName(application.get().getName());
			applicationVO.setOwner(application.get().getOwner());
			applicationVO.setDescription(application.get().getDescription());
			
		}
		return applicationVO;
	}
}
