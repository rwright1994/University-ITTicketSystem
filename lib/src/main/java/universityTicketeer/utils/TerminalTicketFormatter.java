package universityTicketeer.utils;

import java.time.format.DateTimeFormatter;
import java.util.List;

import universityTicketeer.models.Ticket;
import universityTicketeer.services.TerminalPolicy;

/**
 * Formats ticket information for display in the terminal.
 * <p>
 * Implements {@link TerminalFormatter} to provide formatted output for
 * individual tickets and collections of tickets. Supports ticket summaries
 * in a tabular format and detailed ticket information, including wrapped
 * descriptions.
 * </p>
 */
public class TerminalTicketFormatter implements TerminalFormatter<Ticket> {

    /**
     * The terminal policy used to determine the current user's access permissions.
     */
    public final TerminalPolicy terminalPolicy;

    /**
     * Constructs a TerminalTicketFormatter with the specified terminal policy.
     *
     * @param terminalPolicy the policy used to determine ticket access permissions
     */
    public TerminalTicketFormatter(TerminalPolicy terminalPolicy) {
        this.terminalPolicy = terminalPolicy;
    }

    /**
     * Formats a collection of tickets into a terminal table.
     * <p>
     * Displays each ticket's ID, title, submission date, and status.
     * Titles longer than 50 characters are truncated.
     * </p>
     *
     * @param tickets the list of tickets to format
     * @return a formatted table containing the ticket summaries
     */
    @Override
    public String format(List<Ticket> tickets) {

        StringBuilder output = new StringBuilder();

        String format = "| %-9s | %-50s | %-19s | %-12s |%n";

        output.append("+-----------+----------------------------------------------------+---------------------+--------------+\n");

        output.append(String.format(format,
                "Ticket ID", "Title", "Submission Date", "Status"));

        output.append("+-----------+----------------------------------------------------+---------------------+--------------+\n");

        for (Ticket ticket : tickets) {

            output.append(String.format(format,
                    ticket.getTicketID(),
                    ticket.getTitle().substring(0, Math.min(ticket.getTitle().length(), 50)),
                    ticket.getSubmissionDate().format(
                            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")
                    ),
                    ticket.getStatus()
            ));

        }

        output.append("+-----------+----------------------------------------------------+---------------------+--------------+\n");

        return output.toString();
    }

    /**
     * Formats an individual ticket with its detailed information.
     * <p>
     * Displays the ticket's identifying information, description, category,
     * status, submission and closure dates, submitting user, and assigned
     * technician. The description is wrapped to fit the terminal output.
     * </p>
     *
     * @param ticket the ticket to format
     * @return a formatted string containing the ticket details
     */
    public String format(Ticket ticket) {

        StringBuilder output = new StringBuilder();

        output.append(String.format(
                """
                +-------------------------------------------------------------------------------+
                                            TICKET DETAILS
                +-------------------------------------------------------------------------------+
                Ticket ID:       %s
                Title:           %s
                """,
                ticket.getTicketID(),
                ticket.getTitle()));

        output.append("Description:     ");

        appendWrappedDescription(output, ticket.getDescription(), 64);

        output.append(String.format(
                """
                Category:        %s
                Status:          %s
                Submitted:       %s
                Closed:          %s
                Submitted By:    %s
                Assigned To:     %s
                +-------------------------------------------------------------------------------+
                """,
                ticket.getCategory(),
                ticket.getStatus(),
                ticket.getSubmissionDate(),
                ticket.getCloseDate() == null ? "Not closed" : ticket.getCloseDate(),
                ticket.getUserID() == null ? "Unknown" : ticket.getUserID(),
                ticket.getTechnicianID() == null ? "Unassigned" : ticket.getTechnicianID()
        ));

        return output.toString();
    }

    /**
     * Appends a description to the output while wrapping it to a specified width.
     * <p>
     * Attempts to wrap lines at the last available space before the specified
     * width to avoid splitting words unnecessarily. Subsequent lines are
     * indented to align with the description content.
     * </p>
     *
     * @param output      the StringBuilder receiving the formatted description
     * @param description the description text to wrap
     * @param width       the maximum desired number of characters per line
     */
    private void appendWrappedDescription(StringBuilder output, String description, int width) {

        int start = 0;

        while (start < description.length()) {

            int end = Math.min(start + width, description.length());

            if (end < description.length()) {

                int lastSpace = description.lastIndexOf(" ", end);

                if (lastSpace > start) {
                    end = lastSpace;
                }

            }

            if (start > 0) {
                output.append("                 ");
            }

            output.append(description.substring(start, end).trim()).append("\n");

            start = end;

            while (start < description.length() && description.charAt(start) == ' ') {
                start++;
            }

        }

    }

}