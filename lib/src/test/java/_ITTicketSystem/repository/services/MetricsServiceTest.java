
package _ITTicketSystem.repository.services;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import universityTicketeer.models.Ticket;
import universityTicketeer.models.TicketBuilder;
import universityTicketeer.models.TicketCategory;
import universityTicketeer.models.TicketStatus;
import universityTicketeer.services.MetricsService;

class MetricsServiceTest {

    private MetricsService metricsService;

    private Ticket firstTicket;
    private Ticket secondTicket;

    @BeforeEach
    void setUp() {

        metricsService = new MetricsService();

        LocalDateTime submission = LocalDateTime.of(2026, 1, 1, 9, 0);

        firstTicket = new TicketBuilder()
                .ticketID("1")
                .title("First Ticket")
                .description("First description")
                .category(TicketCategory.SOFTWARE)
                .submissionDate(submission)
                .firstResponseDate(submission.plusHours(1))
                .closeDate(submission.plusHours(4))
                .status(TicketStatus.CLOSED)
                .userID("100")
                .build();

        secondTicket = new TicketBuilder()
                .ticketID("2")
                .title("Second Ticket")
                .description("Second description")
                .category(TicketCategory.HARDWARE)
                .submissionDate(submission)
                .firstResponseDate(submission.plusHours(3))
                .closeDate(submission.plusHours(8))
                .status(TicketStatus.CLOSED)
                .userID("200")
                .build();
    }

    @Test
    void calculateAverageFirstResponseTimeShouldReturnCorrectAverage() {

        List<Ticket> tickets = List.of(firstTicket, secondTicket);

        Duration result =
                metricsService.calculateAverageFirstResponseTime(tickets);

        assertEquals(Duration.ofHours(2), result);
    }

    @Test
    void calculateAverageResolutionTimeShouldReturnCorrectAverage() {

        List<Ticket> tickets = List.of(firstTicket, secondTicket);

        Duration result =
                metricsService.calculateAverageResolutionTime(tickets);

        assertEquals(Duration.ofHours(6), result);
    }

    @Test
    void calculateAverageFirstResponseTimeShouldIgnoreTicketsWithoutResponse() {

        Ticket unansweredTicket = new TicketBuilder()
                .ticketID("3")
                .title("Unanswered Ticket")
                .description("No response yet.")
                .category(TicketCategory.NETWORK)
                .submissionDate(LocalDateTime.of(2026, 1, 1, 9, 0))
                .status(TicketStatus.NEW)
                .userID("300")
                .build();

        List<Ticket> tickets = List.of(firstTicket, unansweredTicket);

        Duration result =
                metricsService.calculateAverageFirstResponseTime(tickets);

        assertEquals(Duration.ofHours(1), result);
    }

    @Test
    void calculateAverageResolutionTimeShouldIgnoreUnclosedTickets() {

        Ticket openTicket = new TicketBuilder()
                .ticketID("3")
                .title("Open Ticket")
                .description("Not resolved.")
                .category(TicketCategory.NETWORK)
                .submissionDate(LocalDateTime.of(2026, 1, 1, 9, 0))
                .status(TicketStatus.NEW)
                .userID("300")
                .build();

        List<Ticket> tickets = List.of(firstTicket, openTicket);

        Duration result =
                metricsService.calculateAverageResolutionTime(tickets);

        assertEquals(Duration.ofHours(4), result);
    }

    @Test
    void calculateAverageFirstResponseTimeShouldReturnNullWhenNoTicketsHaveResponses() {

        Ticket unansweredTicket = new TicketBuilder()
                .ticketID("3")
                .title("Unanswered Ticket")
                .description("No response yet.")
                .category(TicketCategory.SOFTWARE)
                .submissionDate(LocalDateTime.now())
                .status(TicketStatus.NEW)
                .userID("300")
                .build();

        Duration result =
                metricsService.calculateAverageFirstResponseTime(
                        List.of(unansweredTicket)
                );

        assertNull(result);
    }

    @Test
    void getClosedTicketCountShouldReturnCorrectCount() {

        Ticket openTicket = new TicketBuilder()
                .ticketID("3")
                .title("Open Ticket")
                .description("Not resolved.")
                .category(TicketCategory.NETWORK)
                .submissionDate(LocalDateTime.now())
                .status(TicketStatus.NEW)
                .userID("300")
                .build();

        int result = metricsService.getClosedTicketCount(
                List.of(firstTicket, secondTicket, openTicket)
        );

        assertEquals(2, result);
    }

    @Test
    void getNewTicketCountShouldReturnCorrectCount() {

        Ticket newTicket = new TicketBuilder()
                .ticketID("3")
                .title("New Ticket")
                .description("Awaiting response.")
                .category(TicketCategory.NETWORK)
                .submissionDate(LocalDateTime.now())
                .status(TicketStatus.NEW)
                .userID("300")
                .build();

        int result = metricsService.getNewTicketCount(
                List.of(firstTicket, secondTicket, newTicket)
        );

        assertEquals(1, result);
    }
}
