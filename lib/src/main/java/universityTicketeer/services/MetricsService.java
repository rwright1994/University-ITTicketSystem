package universityTicketeer.services;

import java.time.Duration;
import java.time.ZoneId;
import java.util.List;

import universityTicketeer.models.Ticket;
import universityTicketeer.models.TicketStatus;

/**
 * Provides ticket-related metrics and statistical calculations.
 * <p>
 * Responsible for calculating average response and resolution times,
 * as well as retrieving ticket counts based on their current status.
 * </p>
 */
public class MetricsService {

    /**
     * Calculates the average time taken to provide an initial response
     * to a collection of tickets.
     * <p>
     * Tickets without a recorded first response are excluded from the
     * calculation.
     * </p>
     *
     * @param tickets the list of tickets to evaluate
     * @return the average first response duration, or {@code null} if
     *         no tickets have received an initial response
     */
    public Duration calculateAverageFirstResponseTime(List<Ticket> tickets) {

        Duration total = Duration.ZERO;
        int count = 0;
        


        for (Ticket ticket : tickets) {
            System.out.println("Submission: " + ticket.getSubmissionDate());
            System.out.println("First Response: " + ticket.getFirstResponseDate());
            System.out.println("Close Date: " + ticket.getCloseDate());

            System.out.println("System Zone: " + ZoneId.systemDefault());
            Duration responseTime = ticket.getFirstResponseTime();

            if (responseTime != null) {
                total = total.plus(responseTime);
                count++;
            }

        }

        return count == 0 ? null : total.dividedBy(count);

    }

    /**
     * Calculates the average time taken to resolve a collection of tickets.
     * <p>
     * Tickets without a recorded resolution time are excluded from the
     * calculation.
     * </p>
     *
     * @param tickets the list of tickets to evaluate
     * @return the average resolution duration, or {@code null} if
     *         no tickets have been resolved
     */
    public Duration calculateAverageResolutionTime(List<Ticket> tickets) {

        Duration total = Duration.ZERO;
        int count = 0;

        for (Ticket ticket : tickets) {

            Duration resolutionTime = ticket.getResolutionTime();

            if (resolutionTime != null) {
                total = total.plus(resolutionTime);
                count++;
            }

        }

        return count == 0 ? null : total.dividedBy(count);

    }

    /**
     * Counts the number of tickets with a CLOSED status.
     *
     * @param tickets the list of tickets to evaluate
     * @return the number of closed tickets
     */
    public int getClosedTicketCount(List<Ticket> tickets) {

        int count = 0;

        for (Ticket ticket : tickets) {

            if (ticket.getStatus() == TicketStatus.CLOSED) {
                count++;
            }

        }

        return count;

    }

    /**
     * Counts the number of tickets currently in progress.
     *
     * @param tickets the list of tickets to evaluate
     * @return the number of tickets with an IN_PROGRSS status
     */
    public int getInProgressTicketCount(List<Ticket> tickets) {

        int count = 0;

        for (Ticket ticket : tickets) {

            if (ticket.getStatus() == TicketStatus.IN_PROGRESS) {
                count++;
            }

        }

        return count;

    }

    /**
     * Counts the number of tickets with an OVERDUE status.
     *
     * @param tickets the list of tickets to evaluate
     * @return the number of overdue tickets
     */
    public int getOverdueTicketCount(List<Ticket> tickets) {

        int count = 0;

        for (Ticket ticket : tickets) {

            if (ticket.getStatus() == TicketStatus.OVERDUE) {
                count++;
            }

        }

        return count;

    }

    /**
     * Counts the number of tickets with a NEW status.
     *
     * @param tickets the list of tickets to evaluate
     * @return the number of new tickets
     */
    public int getNewTicketCount(List<Ticket> tickets) {

        int count = 0;

        for (Ticket ticket : tickets) {

            if (ticket.getStatus() == TicketStatus.NEW) {
                count++;
            }

        }

        return count;

    }

}