package universityTicketeer.repository;

import java.util.List;
import java.util.Optional;

import universityTicketeer.models.Note;
import universityTicketeer.models.Ticket;

/**
 * Defines the persistence operations for managing support tickets.
 * <p>
 * Provides an abstraction for retrieving, saving, updating, and deleting
 * tickets, as well as managing ticket notes. Implementations may use
 * different storage mechanisms, such as MongoDB or in-memory collections.
 * </p>
 */
public interface TicketRepository {

    /**
     * Retrieves all tickets stored in the repository.
     *
     * @return a list containing all stored tickets
     */
    List<Ticket> findAllTickets();

    /**
     * Searches for a ticket using its unique identifier.
     *
     * @param id the unique identifier of the ticket
     * @return an Optional containing the matching ticket, or empty if not found
     */
    Optional<Ticket> findTicketById(String id);

    /**
     * Retrieves all tickets submitted by a specific user.
     *
     * @param id the unique identifier of the user
     * @return an Optional containing a list of matching tickets, or empty
     *         if no matching tickets are found
     */
    Optional<List<Ticket>> findAllByUserId(String id);

    /**
     * Updates an existing ticket in the repository.
     *
     * @param ticket the ticket containing the updated information
     */
    void findTicketAndUpdate(Ticket ticket);

    /**
     * Saves a new ticket to the repository.
     *
     * @param ticket the ticket to persist
     */
    void save(Ticket ticket);

    /**
     * Adds a note to an existing ticket.
     *
     * @param ticketId the unique identifier of the ticket
     * @param note     the note to associate with the ticket
     */
    void addNote(String ticketId, Note note);

    /**
     * Deletes a ticket from the repository using its unique identifier.
     *
     * @param id the unique identifier of the ticket to delete
     */
    void deleteById(String id);

    /**
     * Determines the next available ticket identifier.
     *
     * @return the next available ticket ID
     */
    int getNextTicketId();

}