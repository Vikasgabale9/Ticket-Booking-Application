package com.app.res;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;

@Data
@AllArgsConstructor
@ToString
public class Ticket {

	
	 private Integer ticketId;
	  private String ticketStatus;
	  private String trainNum;
	  private String name;
	  private String email;
	  
	  private String dob;
	  
	  private String gender;
	  
	  private String doj;
	  private String source;
	  private String destination;

}
