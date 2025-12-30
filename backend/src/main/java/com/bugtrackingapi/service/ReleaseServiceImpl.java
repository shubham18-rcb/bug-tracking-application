package com.bugtrackingapi.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bugtrackingapi.entity.Release;
import com.bugtrackingapi.exception.ReleaseNotFoundException;
import com.bugtrackingapi.model.ReleaseRequest;
import com.bugtrackingapi.model.ReleaseVO;
import com.bugtrackingapi.repository.ReleaseRepository;


@Service
public class ReleaseServiceImpl implements IReleaseService {
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ReleaseServiceImpl.class);
	
	@Autowired
	ReleaseRepository releaseRepository;
	
	@Override
	public List<ReleaseVO> findAll() {
		LOGGER.info("Inside ReleaseServiceImpl findAll() method...");
		List<Release> releases = releaseRepository.findAll();
		LOGGER.info("Fetching all release response: {}", releases);
		
		List<ReleaseVO>releaseVOS = releases.parallelStream().map(release ->{
			ReleaseVO releaseVO = new ReleaseVO();
			releaseVO.setId(release.getId());
			releaseVO.setName(release.getName());
			releaseVO.setReleaseDate(release.getReleaseDate());
			releaseVO.setStatus(release.getStatus());
			releaseVO.setComments(release.getComments());
			return releaseVO;
		}).collect(Collectors.toList());
		return releaseVOS;
	}
	
	//retrieve the release by id
	@Override
	public ReleaseVO findById(int releaseId) throws ReleaseNotFoundException{
		LOGGER.info("Indside ReleaseServiceImpl findById method....");
		Optional<Release>release = releaseRepository.findById(releaseId);
		LOGGER.info("Fetching a release response: {}", release);
		
		if(!release.isPresent()) {
			LOGGER.error("No such release exist");
		}else {
			ReleaseVO releaseVO = new ReleaseVO();
			releaseVO.setId(release.get().getId());
			releaseVO.setName(release.get().getName());
			releaseVO.setReleaseDate(release.get().getReleaseDate());
			releaseVO.setStatus(release.get().getStatus());
			releaseVO.setComments(release.get().getComments());
			return releaseVO;
			
		}
		return null;
	}
	
	
	//create or update the release
	@Override
	public ReleaseVO save(ReleaseRequest releaseRequest) throws ReleaseNotFoundException{
		LOGGER.info("Inside the ReleaseServiceImpl.save method and param, releaseRequest: {}", releaseRequest);
		
		if(releaseRequest == null) {
			LOGGER.info("Invalid Release request");
			throw new ReleaseNotFoundException("invalid release request");
		}
		
		Release release = new Release();
		if(releaseRequest.getId() > 0) {
			release.setId(releaseRequest.getId());
		}
		release.setName(releaseRequest.getName());
		release.setComments(releaseRequest.getComments());
		release.setReleaseDate(releaseRequest.getReleaseDate());
		release.setStatus(releaseRequest.getStatus());
		
		Release releaseResponse = releaseRepository.save(release);
		ReleaseVO releaseVO = null;
		if(releaseResponse != null) {
			LOGGER.info("Release resopnse, releaseResponse:{}", releaseResponse);
			releaseVO = new ReleaseVO();
			releaseVO.setId(release.getId());
			releaseVO.setName(release.getName());
			releaseVO.setComments(release.getComments());
			releaseVO.setReleaseDate(release.getReleaseDate());
			releaseVO.setStatus(release.getStatus());
		}
		return releaseVO;
		
	}
	
	//deleting the release by id
	@Override
	public String delete(int id) throws ReleaseNotFoundException{
		LOGGER.info("Input to releaseServiceImpl.delete, id: {}", id);
		if(id < 0) {
			LOGGER.info("Invalid release id");
			throw new ReleaseNotFoundException("Invalis release id");
		}
		try {
			releaseRepository.deleteById(id);
		}catch(Exception ex) {
			LOGGER.error("Exception while deleting the release");
			throw new ReleaseNotFoundException("Exception while deleting release");
		}
		return "Release has been deleted";
	}
	
	//retrieve release by name
	@Override
	public ReleaseVO findByName(String name)throws ReleaseNotFoundException{
		LOGGER.info("Inside ReleaseServiceImpl.findByName and name:{}", name);
		ReleaseVO releaseVO = null;
		if(name == null) {
			LOGGER.info("Invalid Release name: {}", name);
			throw new ReleaseNotFoundException("Release is not valid");
		}
		Optional<Release> release = releaseRepository.findByName(name);
		LOGGER.info("Default findByName invoke successfully!!!");
		
		if(release.isPresent()) {
			LOGGER.info("Release details for the type {} and the value: {}",name, release.get());
			releaseVO = new ReleaseVO();
			
			releaseVO.setName(release.get().getName());
			releaseVO.setReleaseDate(release.get().getReleaseDate());
			releaseVO.setComments(release.get().getComments());
			releaseVO.setStatus(release.get().getStatus());
			releaseVO.setId(release.get().getId());
		}
		return releaseVO; 
	}
}
