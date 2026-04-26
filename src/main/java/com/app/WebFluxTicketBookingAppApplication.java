package com.app;

import java.util.Arrays;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.app.service.TicketService;

@SpringBootApplication
public class WebFluxTicketBookingAppApplication {

	public static void main(String[] args) {
		  ConfigurableApplicationContext ctc = SpringApplication.run(WebFluxTicketBookingAppApplication.class, args);
	
         TicketService tc= ctc.getBean(TicketService.class);
	    // tc.bookTicket(null);
      Arrays.stream( tc.getTickets()).forEach(a -> System.out.print(a+"  "));
      
	    
	
	
	}

}
