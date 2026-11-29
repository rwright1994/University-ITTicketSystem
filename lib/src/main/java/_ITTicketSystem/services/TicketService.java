package _ITTicketSystem.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import _ITTicketSystem.models.Ticket;
import _ITTicketSystem.models.TicketBuilder;
import _ITTicketSystem.models.TicketCategory;
import _ITTicketSystem.models.TicketStatus;
import _ITTicketSystem.models.User;
import _ITTicketSystem.repository.TicketRepository;

public class TicketService {

	private final TicketRepository repository;
	private int nextId = 1;
	
	public TicketService(TicketRepository repository) {
		this.repository = repository;
		if(repository.getNextTicketId() != 0) this.nextId = repository.getNextTicketId();
	}
	
	
	public Ticket issueTicket(String title, String description, TicketCategory category, String userID) {
		Ticket ticket = new TicketBuilder()
				.ticketID(String.valueOf(nextId))
				.title(title)
				.description(description)
				.category(category)
				.status(TicketStatus.NEW)
				.submissionDate(LocalDateTime.now())
				.userID(userID)
				.build();
		nextId++;
		return ticket;
	}
	
	public List<Ticket> findAllTickets(){
		return repository.findAllTickets();
	}
	
	public Optional<Ticket> findTicketById(String ticketId){
		return repository.findTicketById(ticketId);
	}
	
	public Optional<List<Ticket>> findTicketsByUserId(String id){
		return repository.findAllByUserId(id);
	}

	
	public void save(Ticket ticket) {
		repository.save(ticket);
	}
	
	public void update(Ticket ticket) {
		repository.findTicketAndUpdate(ticket);
	}
	
	public Ticket delete(String ticketId){
		return null;
	}
	
	public void assignUser(Ticket ticket, User user) {
	 
	}
	
	public void recordFirstResponse(Ticket ticket) {
		ticket.recordFirstResponse();
		ticket.setStatus(TicketStatus.IN_PROGRSS);
		this.update(ticket);
	}
	
	public void assignTechnician(Ticket ticket, String technicianID) {
		ticket.setTechnician(technicianID);
		this.update(ticket);
	}
	
}

