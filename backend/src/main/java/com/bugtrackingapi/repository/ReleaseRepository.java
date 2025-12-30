package com.bugtrackingapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bugtrackingapi.entity.Release;

public interface ReleaseRepository extends JpaRepository<Release, Integer> {
	
	//find the release by name
	Optional<Release> findByName(String Name);//this was not in the JPA repository so we created our own

	//custom query to find an application by its type using typed parameter
	//example usage: releaseRepository.findReleaseByNameCustom("ReleaseType")
	@Query(value = "SELECT release FROM Release release WHERE release.name = :name")
	Optional<Release>findReleaseByNameCustom(@Param("name")String name);

}

/*
 Optional <Release> findByName(String Name):
 
 This method is used to find the release by its name.
 It uses spring data JPA's query generation feature, so i dont need to provide a custom query
 the name parameter is the name u want to search for.
 it returns the Optional<Release> which may or may not contain the found release.
 @Query annotation
 
 This annotation is used to define a custom JPQL(JAVA persistence query language) query.
 Select release from release release where name=:name is the JPQL query defined here
 Select release specifies that u want to select an release entity.
 from Release release specifies the entity you are selecting from and assigns it the alias release.
 
 
 
*/
