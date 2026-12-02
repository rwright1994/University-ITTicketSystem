package universityTicketeer.utils;

import java.time.Duration;

/**
 * Formats ticket metrics for display in the terminal.
 * <p>
 * Provides formatted output for individual ticket metrics and combined
 * metrics across all tickets. Converts {@link Duration} values into
 * human-readable representations for terminal display.
 * </p>
 */
public class TerminalMetricsFormatter {

    /**
     * Formats the response and resolution metrics for an individual ticket.
     *
     * @param ticketId          the unique identifier of the ticket
     * @param firstResponseTime the time taken to provide the initial response
     * @param resolutionTime    the time taken to resolve the ticket
     * @return a formatted string containing the individual ticket metrics
     */
    public String format(String ticketId, Duration firstResponseTime, Duration resolutionTime) {

        StringBuilder output = new StringBuilder();

        output.append("+-------------------------------------------------------------------------------+\n");

        output.append(String.format("|%42s%-37s|%n", "TICKET #" + ticketId + " METRICS", ""));

        output.append("+-------------------------------------------------------------------------------+\n");

        output.append(String.format("| %-38s %18s |%n", "First Response Time:", formatDuration(firstResponseTime)));

        output.append(String.format("| %-37s %18s |%n", "Resolution Time:", formatDuration(resolutionTime)));

        output.append("+-------------------------------------------------------------------------------+\n");

        return output.toString();

    }

    /**
     * Formats combined ticket metrics for the entire ticket collection.
     * <p>
     * Includes ticket counts by status, along with average first response
     * and resolution durations.
     * </p>
     *
     * @param totalTickets          the total number of tickets
     * @param closedTickets         the number of closed tickets
     * @param inProgressTickets     the number of tickets currently in progress
     * @param overdueTickets        the number of overdue tickets
     * @param newTickets            the number of newly submitted tickets
     * @param avgFirstResponseTime  the average initial response duration
     * @param avgResolutionTime     the average ticket resolution duration
     * @return a formatted string containing the combined ticket metrics
     */
    public String format(
            int totalTickets,
            int closedTickets,
            int inProgressTickets,
            int overdueTickets,
            int newTickets,
            Duration avgFirstResponseTime,
            Duration avgResolutionTime) {

        StringBuilder output = new StringBuilder();

        output.append("+-------------------------------------------------------------------------------+\n");

        output.append("|           		             TICKET METRICS                             |\n");

        output.append("+-------------------------------------------------------------------------------+\n");

        output.append(String.format("| %-58s %18d |%n", "Total Tickets:", totalTickets));

        output.append(String.format("| %-58s %18d |%n", "New Tickets:", newTickets));

        output.append(String.format("| %-58s %18d |%n", "In Progress Tickets:", inProgressTickets));

        output.append(String.format("| %-58s %18d |%n", "Overdue Tickets:", overdueTickets));

        output.append(String.format("| %-58s %18d |%n", "Closed Tickets:", closedTickets));

        output.append("+-------------------------------------------------------------------------------+\n");

        output.append(String.format("| %-38s %18s |%n", "Average First Response:", formatDuration(avgFirstResponseTime)));

        output.append(String.format("| %-38s %18s |%n", "Average Resolution:", formatDuration(avgResolutionTime)));

        output.append("+-------------------------------------------------------------------------------+\n");

        return output.toString();

    }

    /**
     * Converts a duration into a human-readable string.
     * <p>
     * Represents the duration using days, hours, minutes, and seconds.
     * Returns {@code N/A} when no duration is available.
     * </p>
     *
     * @param duration the duration to format
     * @return a formatted duration string, or {@code N/A} if the duration is null
     */
    private String formatDuration(Duration duration) {

        if (duration == null) {
            return "N/A";
        }

        long days = duration.toDays();
        long hours = duration.toHoursPart();
        long minutes = duration.toMinutesPart();
        long seconds = duration.toSecondsPart();

        return String.format("%d days, %d hours, %d minutes, %d seconds",
                days, hours, minutes, seconds);

    }

}