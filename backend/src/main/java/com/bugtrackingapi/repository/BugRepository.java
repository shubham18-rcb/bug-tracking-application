package com.bugtrackingapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bugtrackingapi.entity.Bug;

public interface BugRepository extends JpaRepository<Bug, Integer> {
	
	
	//find the bug by type
	Optional<Bug> findByType(String type);//this was not in the JPA repository so we created our own 

	//custom query to find an application by its type using typed parameter
		//Example usage: bugRepository.findBugByTypeCustom("BugType")
		@Query(value = "SELECT bug FROM Bug bug WHERE bug.type = :type")
		Optional<Bug>findBugByTypeCustom(@Param("type")String type);
}

/*
 * Optional <Bug> findByName(String Name):
 * 
 * 
 * This method is used to find an application by its name.
 * It uses spring data JPA's query generation feature, so u dont need to provide a custom query
 * the name parameter is the name u want to search for.
 * it returns the Optional<Application> which may or may not contain the found application.
 * @Query annotation:
 * 
 * This annotation is used to define a custom JPQL(JAVA persistence query language) query.
 * Select app from Application app where name=:name is the JPQL query defined here.
 * Select app specifies that u want to want to select an application entity.
 * from application app specifies the entity you are selecting from and assigns it the alias app.
 * 
 * 
 * */

