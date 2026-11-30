package _ITTicketSystem.services;

import _ITTicketSystem.models.Note;
import _ITTicketSystem.models.NoteVisibility;
import _ITTicketSystem.models.Ticket;

/**
 * Defines the terminal access policy for regular users, including students
 * and employees.
 * <p>
 * Restricts regular users to standard ticket submission, note management,
 * and ticket retrieval operations. Also determines whether users are
 * permitted to view specific tickets and notes.
 * </p>
 */
public class UserTerminalPolicy implements TerminalPolicy {

    /** Commands authorized for regular users. */
    private static final String[] regularCommands = {
        "submit-ticket", "add-note", "find", "help", "exit",
        "ticket", "all-tickets"
    };

    /**
     * Displays the commands available to regular users.
     */
    @Override
    public void displayHelp() {

        System.out.println("+----------------------------- Available Commands ------------------------------+");
        System.out.println("  submit-ticket  - Submit a new ticket.");
        System.out.println("  add-note       - add a new note to a ticket.");
        System.out.println("  find           - Find tickets.");
        System.out.println("  help           - Show available commands.");
        System.out.println("  exit           - Exit application.");
        System.out.println("+-------------------------------------------------------------------------------+");

    }

    /**
     * Displays the available ticket search options for regular users.
     */
    @Override
    public void displayFind() {

        System.out.println("+---------------------------- Search Options -----------------------------------+");
        System.out.println("ticket        - find a ticket (by ID).");
        System.out.println("all-tickets   - lists all tickets sorted by ticket id.");
        System.out.println("exit          - leave current menu");
        System.out.println("+-------------------------------------------------------------------------------+");

    }

    /**
     * Displays the metrics availability message for regular users.
     * <p>
     * Metrics are currently restricted to technician users.
     * </p>
     */
    @Override
    public void displayMetrics() {

        System.out.println("User facing metrics are not available yet.");

    }

    /**
     * Determines whether a command is authorized for regular users.
     * <p>
     * Command comparisons are case-insensitive.
     * </p>
     *
     * @param command the terminal command being evaluated
     * @return {@code true} if the command is authorized; {@code false} otherwise
     */
    @Override
    public boolean isAuthorizedCommand(String command) {

        for (int i = 0; i < regularCommands.length; i++) {

            if (command.equalsIgnoreCase(regularCommands[i])) {
                return true;
            }

        }

        return false;

    }

    /**
     * Determines whether a regular user can view a specific note.
     * <p>
     * Regular users are permitted to view external notes but cannot view
     * internal technician notes.
     * </p>
     *
     * @param note the note being evaluated
     * @return {@code true} if the note has EXTERNAL visibility;
     *         {@code false} otherwise
     */
    @Override
    public boolean canViewNote(Note note) {

    	return (note.getNoteVisiblity() == NoteVisibility.EXTERNAL);
 
    }

    /**
     * Determines whether a regular user can view a specific ticket.
     * <p>
     * Regular users can only view tickets associated with their own user ID.
     * </p>
     *
     * @param ticket the ticket being evaluated
     * @param userID the identifier of the user requesting access
     * @return {@code true} if the ticket belongs to the requesting user;
     *         {@code false} otherwise
     */
    @Override
    public boolean canViewTicket(Ticket ticket, String userID) {
        return (ticket.getUserID().equals(userID));
    }

}