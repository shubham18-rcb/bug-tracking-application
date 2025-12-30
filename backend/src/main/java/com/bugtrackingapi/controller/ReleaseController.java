package com.bugtrackingapi.controller;

import java.util.List;

import org.slf4j.Logger;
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

import com.bugtrackingapi.model.ReleaseRequest;
import com.bugtrackingapi.model.ReleaseVO;
import com.bugtrackingapi.service.IReleaseService;

@RestController
@RequestMapping("api/v1/release")

public class ReleaseController {
	private static final Logger LOGGER = LoggerFactory.getLogger(ReleaseController.class);

	@Autowired
	private IReleaseService releaseService;

	// fetching all releases
	@GetMapping
	public ResponseEntity<List<ReleaseVO>> getReleases() {
		LOGGER.info("Inside ReleaseController and calling the application");
		List<ReleaseVO> releaseVOS = null;

		try {
			releaseVOS = releaseService.findAll();
			LOGGER.info("Release response: {}", releaseVOS);

			if (CollectionUtils.isEmpty(releaseVOS)) {
				LOGGER.info("No release found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			LOGGER.error("Error while fetching", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<List<ReleaseVO>>(releaseVOS, HttpStatus.OK);
	}

	// get release by ID
	@GetMapping("/id")
	public ResponseEntity<ReleaseVO> getReleaseById(@PathVariable("id") int id) {
		LOGGER.info("Inside ReleaseCOntroller and calling getReleaseById method.....");
		ReleaseVO releaseVO = null;
		try {
			releaseVO = releaseService.findById(id);
			LOGGER.info("Release response:{}", releaseVO);
			if (releaseVO == null) {
				LOGGER.info("Release details are not found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception ex) {
			LOGGER.error("exception while calling releaseApplications", ex);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

		}
		return new ResponseEntity<ReleaseVO>(releaseVO, HttpStatus.OK);
	}

	// create a new release
	@PostMapping
	public ResponseEntity<ReleaseVO> save(@RequestBody ReleaseRequest releaseRequest) {
		LOGGER.info("Inside ReleaseController.save and releaseVO:{}", releaseRequest);
		if (releaseRequest == null) {
			LOGGER.info("Invalid release request");
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		ReleaseVO releaseVO = null;
		try {
			releaseVO = releaseService.save(releaseRequest);
			if (releaseVO == null) {
				LOGGER.info("Release details are not saved");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		} catch (Exception ex) {
			LOGGER.error("Exception while saving release");
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return new ResponseEntity<ReleaseVO>(releaseVO, HttpStatus.OK);

	}
	//update the existing release
	@PutMapping
	public ResponseEntity<ReleaseVO> update(@RequestBody ReleaseRequest releaseRequest){
		LOGGER.info("Inside ReleaseController.update and releaseVO:{}", releaseRequest);
		if(releaseRequest == null) {
			LOGGER.info("Invalid Release request");
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		ReleaseVO releaseVO = null;
		try {
			releaseVO = releaseService.save(releaseRequest);
			if(releaseVO == null) {
				LOGGER.info("Release details not found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}catch(Exception ex) {
			LOGGER.error("Exception while updating the release");
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		return new ResponseEntity<ReleaseVO>(releaseVO, HttpStatus.OK);
	}
	//find the release by its Name
	@GetMapping("/name")
	public ResponseEntity<ReleaseVO>getReleaseByName(@RequestParam("name")String name){
		LOGGER.info("Inside the releaseController.getReleaseByName");
		ReleaseVO releaseVO = null;
		try {
			releaseVO = releaseService.findByName(name);
			
			LOGGER.info("Release response:{}", releaseVO);
			if(releaseVO == null) {
				LOGGER.info("Release details not found");
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}
		}catch (Exception ex) {
			LOGGER.error("Exception while calling the release", ex);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<ReleaseVO>(releaseVO, HttpStatus.OK);
	}
}
