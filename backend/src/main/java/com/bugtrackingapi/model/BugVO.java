package com.bugtrackingapi.model;

import java.util.Date;

import com.bugtrackingapi.entity.Application;
import com.bugtrackingapi.entity.Release;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter 

public class BugVO {


    private int id;

    private String type;

    private String applicationImpacted;

    
    private String assignedTo;

    
    private Date CreatedOn;

    private String createdBy;

    private String status;
    private String description;

    private Application application;
    private Release release;


}
