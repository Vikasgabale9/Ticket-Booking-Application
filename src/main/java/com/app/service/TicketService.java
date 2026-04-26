package com.app.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import com.app.req.Passanger;
import com.app.res.Ticket;

import reactor.core.publisher.Mono;

@Service
public class TicketService {

	WebClient wc= WebClient.create();
	
	private final String url = "https://www.classes.ashokit.in/ticket";

	private final String urls = "https://www.classes.ashokit.in/tickets";
	public Ticket bookTicket(Passanger p){
	
		Mono<Ticket> t = wc.post().uri(url).bodyValue(p).retrieve().bodyToMono(Ticket.class);
		
		return t.block();
	}
	public Ticket[] getTickets() {
		 Mono<Ticket[]> mt = wc.get().uri(urls).retrieve().bodyToMono(Ticket[].class);
		 return mt.block();
	}
}
