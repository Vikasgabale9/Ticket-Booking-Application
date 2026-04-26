package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.app.req.Passanger;
import com.app.res.Ticket;
import com.app.service.TicketService;

@Controller
public class TicketBookingController {

    @Autowired
    private TicketService ticketService;

    // Show booking form
    @GetMapping("/book-form")
    public String showBookForm(Model model) {
        model.addAttribute("passanger", new Passanger());
        return "bookform"; // bookform.html in templates
    }

    // Show all tickets
    @GetMapping("/tickets")
    public String getAllTickets(Model model) {
        Ticket[] tickets = ticketService.getTickets();
        model.addAttribute("tickets", tickets);
        return "index"; // index.html in templates
    }

    // Handle booking form submission
    @PostMapping("/book")
    public String bookTicket(Passanger passanger, Model model) {
        Ticket ticket = ticketService.bookTicket(passanger);
        model.addAttribute("ticket", ticket);
        return "bookticket"; // bookticket.html in templates
    }
}
