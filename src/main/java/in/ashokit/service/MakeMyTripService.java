package in.ashokit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;

@Service
public class MakeMyTripService {

	private static final String BOOK_TICKET_URL="https://www.classes.ashokit.in/ticket";
	private static final String ALL_TICKET_URL="https://www.classes.ashokit.in/tickets";
	
    public Ticket bookTicket( Passenger passenger) {
    	RestTemplate rt=new RestTemplate();
    	ResponseEntity<Ticket> ticketResponseEntity = rt.postForEntity(BOOK_TICKET_URL, passenger,Ticket.class);
    	Ticket body = ticketResponseEntity.getBody();
    	return body;	
    }
    
    
    public Ticket[] getAllTickets() {
    	RestTemplate rt =new RestTemplate();
    	ResponseEntity<Ticket[]> forEntity = rt.getForEntity(ALL_TICKET_URL, Ticket[].class);
    	System.out.println(forEntity);
    	Ticket[] body = forEntity.getBody();
    	return body;
    }
    
	
}
