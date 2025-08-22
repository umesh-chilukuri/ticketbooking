package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;
import in.ashokit.service.MakeMyTripService;

@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService makemytripservice;
	
	@GetMapping("/")
	public String index(Model model) {
		Ticket[] allTickets=makemytripservice.getAllTickets();
		model.addAttribute("alltickets",allTickets);
		return "index";
	}
	
	@GetMapping("/bookTicket")
	public String loadticketBookingPage(Model model) {
		Passenger p=new Passenger();
		model.addAttribute("p",p);
		return "bookticket";
	}
	
	
	@PostMapping("/bookTicket")
	public String handleticketBookingPage( @ModelAttribute("p") Passenger p,Model model) {
		Ticket ticket =makemytripservice.bookTicket(p);
		model.addAttribute("ticket",ticket);
		return "bookticket";
	}
	

}
