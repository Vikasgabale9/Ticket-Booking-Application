package com.app.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Passanger {

	private String name	;             
	private String email;
	private String dob;
	private String gender;
	private String doj;
	private String source;
	private String destination;
	private String trainNum;
	 }
