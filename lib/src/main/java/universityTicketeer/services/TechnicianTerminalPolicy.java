package universityTicketeer.services;

import universityTicketeer.models.Ticket;

/**
 * Defines the terminal access policy for technician users.
 * <p>
 * Provides technicians with access to ticket management commands,
 * administrative functions, metrics, and user-related operations.
 * Also determines whether technicians are authorized to view tickets
 * and notes.
 * </p>
 */
public class TechnicianTerminalPolicy implements TerminalPolicy {

    /** Commands authorized for technician users. */
    private static final String[] technicianCommands = {
        "create-account", "submit-ticket", "find", "metrics", "help",
        "exit", "ticket", "all-tickets", "all-user", "add-note",
        "close-ticket", "combined", "individual", "all"
    };

    /**
     * Displays the commands available to technician users.
     * <p>
     * Includes account creation, ticket submission, ticket management,
     * searching, metrics, and application navigation commands.
     * </p>
     */
    @Override
    public void displayHelp() {

        System.out.println("+----------------------------- Available Commands ------------------------------+");
        System.out.println("  create-account - Register a new user.");
        System.out.println("  submit-ticket  - Submit a new ticket.");
        System.out.println("  close-ticket   - Close a ticket by ID.");
        System.out.println("  add-note       - add a note to a ticket by its ID.");
        System.out.println("  find           - Find a ticket or user.");
        System.out.println("  metrics        - look at metric data.");
        System.out.println("  help           - Show available commands.");
        System.out.println("  exit           - Exit application.");
        System.out.println("+-------------------------------------------------------------------------------+");

    }

    /**
     * Displays the available search options for technician users.
     * <p>
     * Allows technicians to search for individual tickets, retrieve all
     * tickets, or view all registered users.
     * </p>
     */
    @Override
    public void displayFind() {

        System.out.println("+---------------------------- Search Options -----------------------------------+");
        System.out.println("  ticket        - Find a ticket (by ID).");
        System.out.println("  all-tickets   - Lists all tickets sorted by ticket id.");
        System.out.println("  all-users     - Lists all users sorted by last name");
        System.out.println("  exit          - Leave current menu");
        System.out.println("+-------------------------------------------------------------------------------+");

    }

    /**
     * Displays the available ticket metrics options for technician users.
     * <p>
     * Provides access to combined metrics across all tickets and
     * individual metrics for a specific ticket.
     * </p>
     */
    @Override
    public void displayMetrics() {

        System.out.println("+---------------------------- Mertic Options -----------------------------------+");
        System.out.println("  combined      - List the combined metrics for all the tickets.");
        System.out.println("  individual    - Get individual metrics on a specific by ID.");
        System.out.println("+-------------------------------------------------------------------------------+");

    }

    /**
     * Determines whether a command is authorized for technician users.
     * <p>
     * Command comparisons are case-insensitive.
     * </p>
     *
     * @param command the command to validate
     * @return {@code true} if the command is authorized; {@code false} otherwise
     */
    @Override
    public boolean isAuthorizedCommand(String command) {

        for (int i = 0; i < technicianCommands.length; i++) {

            if (command.equalsIgnoreCase(technicianCommands[i])) {
                return true;
            }

        }

        return false;

    }

    /**
     * Determines whether a technician can view a specified ticket.
     *
     * @param ticket the ticket being evaluated
     * @param userID the identifier of the user requesting access
     * @return {@code true}, since technicians can view all tickets
     */
    public boolean canViewTicket(Ticket ticket, String userID) {

        return true;

    }

    /**
     * Determines whether a technician can view a specified note.
     *
     * @return {@code true}, since technicians can view all notes
     */
    public boolean canViewInternalNote() {
        return true;

    }

}