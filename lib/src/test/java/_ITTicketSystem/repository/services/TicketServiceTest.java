
package _ITTicketSystem.repository.services;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import universityTicketeer.models.Ticket;
import universityTicketeer.models.TicketCategory;
import universityTicketeer.models.TicketStatus;
import universityTicketeer.repository.InMemoryTicketRepository;
import universityTicketeer.services.TicketService;

class TicketServiceTest {

    private TicketService ticketService;
    private InMemoryTicketRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTicketRepository();
        ticketService = new TicketService(repository);
    }

    @Test
    void issueTicketShouldCreateTicket() {

        Ticket ticket = ticketService.issueTicket(
                "Computer Issue",
                "Computer will not start.",
                TicketCategory.HARDWARE,
                "100"
        );

        assertNotNull(ticket);
        assertEquals("1", ticket.getTicketID());
        assertEquals("100", ticket.getUserID());
        assertEquals(TicketStatus.NEW, ticket.getStatus());
        assertEquals(TicketCategory.HARDWARE, ticket.getCategory());
    }

    @Test
    void issueTicketShouldGenerateSequentialIds() {

        Ticket first = ticketService.issueTicket(
                "Issue One", "Description One",
                TicketCategory.SOFTWARE, "100"
        );

        Ticket second = ticketService.issueTicket(
                "Issue Two", "Description Two",
                TicketCategory.NETWORK, "100"
        );

        assertEquals("1", first.getTicketID());
        assertEquals("2", second.getTicketID());
    }

    @Test
    void saveShouldPersistTicket() {

        Ticket ticket = ticketService.issueTicket(
                "Computer Issue",
                "Computer will not start.",
                TicketCategory.HARDWARE,
                "100"
        );

        ticketService.save(ticket);

        assertTrue(ticketService.findTicketById("1").isPresent());
    }

    @Test
    void findTicketByIdShouldReturnSavedTicket() {

        Ticket ticket = ticketService.issueTicket(
                "Computer Issue",
                "Computer will not start.",
                TicketCategory.HARDWARE,
                "100"
        );

        ticketService.save(ticket);

        Optional<Ticket> result = ticketService.findTicketById("1");

        assertTrue(result.isPresent());
        assertEquals(ticket.getTitle(), result.get().getTitle());
    }

    @Test
    void findTicketsByUserIdShouldReturnUsersTickets() {

        Ticket first = ticketService.issueTicket(
                "Issue One", "Description One",
                TicketCategory.SOFTWARE, "100"
        );

        Ticket second = ticketService.issueTicket(
                "Issue Two", "Description Two",
                TicketCategory.HARDWARE, "200"
        );

        ticketService.save(first);
        ticketService.save(second);

        List<Ticket> results = ticketService.findTicketsByUserId("100")
                .orElseThrow();

        assertEquals(1, results.size());
        assertEquals("100", results.get(0).getUserID());
    }

    @Test
    void updateShouldPersistTicketChanges() {

        Ticket ticket = ticketService.issueTicket(
                "Computer Issue",
                "Computer will not start.",
                TicketCategory.HARDWARE,
                "100"
        );

        ticketService.save(ticket);

        ticket.setTitle("Updated Computer Issue");
        ticketService.update(ticket);

        Ticket result = ticketService.findTicketById("1").orElseThrow();

        assertEquals("Updated Computer Issue", result.getTitle());
    }

    @Test
    void findAllTicketsShouldReturnSavedTickets() {

        Ticket first = ticketService.issueTicket(
                "Issue One", "Description One",
                TicketCategory.SOFTWARE, "100"
        );

        Ticket second = ticketService.issueTicket(
                "Issue Two", "Description Two",
                TicketCategory.NETWORK, "200"
        );

        ticketService.save(first);
        ticketService.save(second);

        assertEquals(2, ticketService.findAllTickets().size());
    }
}
