package com.bugtrackingapi.controller;

import java.util.List;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bugtrackingapi.model.BugRequest;
import com.bugtrackingapi.model.BugVO;
import com.bugtrackingapi.service.IBugService;
import org.slf4j.Logger;


@RestController
@RequestMapping("api/v1/bugs")

public class BugController {
	private static final Logger LOGGER = LoggerFactory.getLogger(BugController.class);
	
	@Autowired
	private IBugService bugService;
	
	//fetching all bugs
	@GetMapping
	public ResponseEntity<List<BugVO>> getBugs(){
		LOGGER.info("Inside BugController and calling the application");
		List<BugVO> bugVOS = null;
		
		try {
			bugVOS = bugService.findAll();
			LOGGER.info("Bug response : {}", bugVOS);
			
			if(CollectionUtils.isEmpty(bugVOS)) {
				LOGGER.info("No Bug found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}catch (Exception e) {
			LOGGER.error("Error while fetching", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<List<BugVO>>(bugVOS, HttpStatus.OK);
	}
	
	//get the bug by ID
	@GetMapping("/id")
	public ResponseEntity<BugVO> getBugById(@PathVariable("id") int id){
		LOGGER.info("Inside BugController and calling getBugById method....");
		BugVO bugVO = null;
		try {
			bugVO = bugService.findById(id);
			LOGGER.info("Bug response:{}", bugVO);
			if(bugVO == null) {
				LOGGER.info("Bug details are not found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}catch (Exception ex) {
			LOGGER.error("exception while calling bugApplications", ex);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<BugVO>(bugVO, HttpStatus.OK);
	}
	
	
	//create a new bug
	@PostMapping
	public ResponseEntity<BugVO> save(@RequestBody BugRequest bugRequest){
		LOGGER.info("Inside BugController.save and bugVO:{}", bugRequest);
		if (bugRequest == null) {
			LOGGER.info("Invalid bug request");
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		BugVO bugVO = null;
		try {
			bugVO = bugService.save(bugRequest);
			if(bugVO == null) {
				LOGGER.info("Bug details are not saved");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}catch(Exception ex) {
			LOGGER.error("Exception while saving bug");
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	
		return new ResponseEntity<BugVO>(bugVO, HttpStatus.OK);
	}
	
	//update an existing bug
	@PutMapping
	public ResponseEntity<BugVO> update(@RequestBody BugRequest bugRequest){
		LOGGER.info("Inside BugController.update and bugVO:{}", bugRequest);
		if(bugRequest == null) {
			LOGGER.info("Invalid bug request");
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		BugVO bugVO = null;
		try {
			bugVO = bugService.save(bugRequest);
			if(bugVO == null) {
				LOGGER.info("Bug details are not found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}catch(Exception ex) {
			LOGGER.error("Exception while updating the bug");
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<BugVO>(bugVO, HttpStatus.OK);
	}
	//find an bug by its type
		//
		@GetMapping("/type")
		public ResponseEntity<BugVO>getBugByType(@RequestParam("type")String type){
			LOGGER.info("Inside the BugController.getBugByType");
			BugVO bugVO = null;
			try {
				bugVO = bugService.findByType(type);
				
				LOGGER.info("Bug response:{}", bugVO);
				if(bugVO == null) {
					LOGGER.info("Bug details not found");
					return new ResponseEntity<>(HttpStatus.NOT_FOUND);
				}
			}catch (Exception ex) {
				LOGGER.error("Exception while calling getBug", ex);
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
			return new ResponseEntity<BugVO>(bugVO, HttpStatus.OK);
		}
	}