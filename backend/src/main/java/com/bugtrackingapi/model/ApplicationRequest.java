package com.bugtrackingapi.model;

import java.util.Date;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationRequest {

    private int id;
    private String name;
    private Date CreatedOn;
    private String description;
    private String owner;
    
    

  


}
