package universityTicketeer.services;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import universityTicketeer.models.Ticket;
import universityTicketeer.models.TicketBuilder;
import universityTicketeer.models.TicketCategory;
import universityTicketeer.models.TicketStatus;
import universityTicketeer.repository.TicketRepository;

/**
 * Service responsible for managing IT support tickets.
 * 
 * Coordinates ticket creation, retrieval, persistence, updates,
 * technician assignment, and first-response tracking.
 */
public class TicketService {

    // Instance attributes

    private final TicketRepository repository;
    private int nextId = 1;

    // Constructor

    /**
     * Constructs a TicketService using the specified ticket repository.
     *
     * @param repository the repository used to persist and retrieve tickets
     */
    public TicketService(TicketRepository repository) {
        this.repository = repository;
        int ticketId = repository.getNextTicketId();

        if (ticketId != 0) {
            this.nextId = ticketId;
        }
    }

    // Create operations

    /**
     * Creates a new ticket using the supplied information.
     *
     * @param title       the ticket title
     * @param description the ticket description
     * @param category    the category of the ticket
     * @param userID      the ID of the user submitting the ticket
     * @return the newly created ticket
     */
    public Ticket issueTicket(String title, String description, TicketCategory category, String userID) {
        Ticket ticket = new TicketBuilder()
                .ticketID(String.valueOf(nextId))
                .title(title)
                .description(description)
                .category(category)
                .status(TicketStatus.NEW)
                .submissionDate(LocalDateTime.now(ZoneId.systemDefault()))
                .userID(userID)
                .build();

        nextId++;
        return ticket;
    }

    // Read operations

    /**
     * Retrieves all tickets from the repository.
     *
     * @return a list containing all tickets
     */
    public List<Ticket> findAllTickets() {
        return repository.findAllTickets();
    }

    /**
     * Retrieves a ticket using its unique ID.
     *
     * @param ticketId the ID of the ticket to retrieve
     * @return an Optional containing the ticket if found, otherwise empty
     */
    public Optional<Ticket> findTicketById(String ticketId) {
        return repository.findTicketById(ticketId);
    }

    /**
     * Retrieves all tickets submitted by a specific user.
     *
     * @param userId the ID of the user whose tickets are being retrieved
     * @return an Optional containing the user's tickets
     */
    public Optional<List<Ticket>> findTicketsByUserId(String userId) {
        return repository.findAllByUserId(userId);
    }


    // Update operations

    /**
     * Saves a new ticket to the repository.
     *
     * @param ticket the ticket to save
     */
    public void save(Ticket ticket) {
        repository.save(ticket);
    }

    /**
     * Updates an existing ticket in the repository.
     *
     * @param ticket the ticket containing the updated information
     */
    public void update(Ticket ticket) {
        repository.findTicketAndUpdate(ticket);
    }

    /**
     * Records the first response to a ticket and changes its status
     * to IN_PROGRESS.
     *
     * @param ticket the ticket receiving its first response
     */
    public void recordFirstResponse(Ticket ticket) {
        ticket.recordFirstResponse();
        ticket.setStatus(TicketStatus.IN_PROGRESS);
        this.update(ticket);
    }

    /**
     * Assigns a technician to a ticket and persists the change.
     *
     * @param ticket       the ticket being assigned
     * @param technicianID the ID of the technician being assigned
     */
    public void assignTechnician(Ticket ticket, String technicianID) {
        ticket.setTechnician(technicianID);
        this.update(ticket);
    }

    // Delete operations

    /**
     * Deletes a ticket using its unique ID.
     *
     * @param ticketId the ID of the ticket to delete
     * @return the deleted ticket
     */
    public Ticket delete(String ticketId) {
        return null;
    }

}