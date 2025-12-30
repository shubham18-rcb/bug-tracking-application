package com.bugtrackingapi.model;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class ReleaseVO {
    
	private int id;
	private String name;
    private Date releaseDate;
    private String status;
    private String comments;


	
}
