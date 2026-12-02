
package _ITTicketSystem.repository.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import universityTicketeer.models.Ticket;
import universityTicketeer.models.TicketBuilder;
import universityTicketeer.models.TicketCategory;
import universityTicketeer.models.TicketStatus;
import universityTicketeer.repository.InMemoryTicketRepository;

class InMemoryTicketRepositoryTest {

    private InMemoryTicketRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTicketRepository();
    }

    private Ticket createTicket(String id, String userId) {
        return new TicketBuilder()
                .ticketID(id)
                .title("Computer Issue")
                .description("Computer will not start.")
                .category(TicketCategory.HARDWARE)
                .submissionDate(LocalDateTime.now())
                .status(TicketStatus.NEW)
                .userID(userId)
                .build();
    }

    @Test
    void saveShouldStoreTicket() {

        Ticket ticket = createTicket("1", "100");
        repository.save(ticket);

        assertTrue(repository.findTicketById("1").isPresent());
    }

    @Test
    void findTicketByIdShouldReturnCorrectTicket() {

        Ticket ticket = createTicket("1", "100");
        repository.save(ticket);

        Ticket result = repository.findTicketById("1").orElseThrow();

        assertEquals("1", result.getTicketID());
        assertEquals("100", result.getUserID());
    }

    @Test
    void findTicketByIdShouldReturnEmptyWhenTicketDoesNotExist() {

        assertTrue(repository.findTicketById("999").isEmpty());
    }

    @Test
    void findAllTicketsShouldReturnEveryTicket() {

        repository.save(createTicket("1", "100"));
        repository.save(createTicket("2", "200"));

        List<Ticket> tickets = repository.findAllTickets();

        assertEquals(2, tickets.size());
    }

    @Test
    void findAllByUserIdShouldReturnOnlyUsersTickets() {

        repository.save(createTicket("1", "100"));
        repository.save(createTicket("2", "100"));
        repository.save(createTicket("3", "200"));

        List<Ticket> tickets = repository.findAllByUserId("100")
                .orElseThrow();

        assertEquals(2, tickets.size());

        assertTrue(tickets.stream()
                .allMatch(ticket -> ticket.getUserID().equals("100")));
    }

    @Test
    void updateShouldReplaceExistingTicket() {

        repository.save(createTicket("1", "100"));

        Ticket updatedTicket = new TicketBuilder()
                .ticketID("1")
                .title("Updated Computer Issue")
                .description("Updated description.")
                .category(TicketCategory.HARDWARE)
                .submissionDate(LocalDateTime.now())
                .status(TicketStatus.NEW)
                .userID("100")
                .build();

        repository.findTicketAndUpdate(updatedTicket);

        Ticket result = repository.findTicketById("1").orElseThrow();

        assertEquals("Updated Computer Issue", result.getTitle());
    }

    @Test
    void deleteShouldRemoveTicket() {

        repository.save(createTicket("1", "100"));

        repository.deleteById("1");

        assertTrue(repository.findTicketById("1").isEmpty());
    }

    @Test
    void getNextTicketIdShouldReturnZeroForEmptyRepository() {

        assertEquals(0, repository.getNextTicketId());
    }

    @Test
    void getNextTicketIdShouldReturnNextAvailableId() {

        repository.save(createTicket("1", "100"));
        repository.save(createTicket("2", "200"));

        assertEquals(3, repository.getNextTicketId());
    }
}
