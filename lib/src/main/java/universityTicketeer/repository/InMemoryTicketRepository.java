
package universityTicketeer.repository;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

import universityTicketeer.models.Note;
import universityTicketeer.models.Ticket;

public class InMemoryTicketRepository implements TicketRepository {

    private final Map<String, Ticket> ticketsById = new HashMap<>();

    /**
     * Finds a ticket using its ID.
     *
     * @param id the ID of the ticket
     * @return an Optional containing the ticket, or empty if it doesn't exist
     */
    @Override
    public Optional<Ticket> findTicketById(String id) {
        return Optional.ofNullable(ticketsById.get(id));
    }

    /**
     * Finds all tickets submitted by a particular user.
     *
     * @param id the ID of the user
     * @return an Optional containing the matching tickets
     */
    @Override
    public Optional<List<Ticket>> findAllByUserId(String id) {
        List<Ticket> userTickets = new ArrayList<>();

        for (Ticket ticket : ticketsById.values()) {
            if (ticket.getUserID().equals(id)) {
                userTickets.add(ticket);
            }
        }

        return Optional.of(userTickets);
    }

    /**
     * Saves a new ticket in the repository.
     *
     * @param ticket the ticket to save
     */
    @Override
    public void save(Ticket ticket) {
        ticketsById.put(ticket.getTicketID(), ticket);
    }

    /**
     * Updates an existing ticket.
     *
     * @param ticket the ticket containing the updated information
     */
    @Override
    public void findTicketAndUpdate(Ticket ticket) {
        if (ticketsById.containsKey(ticket.getTicketID())) {
            ticketsById.put(ticket.getTicketID(), ticket);
        }
    }

    /**
     * Deletes a ticket using its ID.
     *
     * @param id the ID of the ticket to delete
     */
    @Override
    public void deleteById(String id) {
        ticketsById.remove(id);
    }

    /**
     * Retrieves all tickets in the repository.
     *
     * @return an Optional containing the list of tickets
     */
    @Override
    public List<Ticket> findAllTickets() {
        return new ArrayList<>(ticketsById.values());
    }

    /**
     * Generates the next ticket ID based on the existing ticket IDs.
     *
     * @return the next available numeric ticket ID
     */
    @Override
    public int getNextTicketId() {
        int highestId = -1;

        for (String ticketId : ticketsById.keySet()) {
            try {
                int currentId = Integer.parseInt(ticketId);

                if (currentId > highestId) {
                    highestId = currentId;
                }
            } catch (NumberFormatException e) {
                // Ignore IDs that aren't numeric.
            }
        }

        return highestId + 1;
    }

    /**
     * Adds a note to an existing ticket.
     *
     * @param ticketId the ID of the ticket
     * @param note the note to add
     */
    @Override
    public void addNote(String ticketId, Note note) {
        Ticket ticket = ticketsById.get(ticketId);

        if (ticket != null) {
            ticket.addNote(note);
        }
    }
}
