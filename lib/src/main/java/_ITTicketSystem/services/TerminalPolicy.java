package _ITTicketSystem.services;

import _ITTicketSystem.models.Note;
import _ITTicketSystem.models.Ticket;

/**
 * Defines the terminal access policies for different user roles.
 * <p>
 * Establishes the operations required to display role-specific help menus,
 * authorize terminal commands, and determine access to tickets and notes.
 * Implementations provide the appropriate permissions and menu options
 * for each user type.
 * </p>
 */
public interface TerminalPolicy {

    /**
     * Displays the commands available to the current user role.
     */
    void displayHelp();

    /**
     * Displays the available ticket and user search options.
     */
    void displayFind();

    /**
     * Displays the metrics options available to the current user role.
     */
    void displayMetrics();

    /**
     * Determines whether a command is authorized for the current user role.
     *
     * @param command the terminal command being evaluated
     * @return {@code true} if the command is authorized; {@code false} otherwise
     */
    boolean isAuthorizedCommand(String command);

    /**
     * Determines whether the current user is permitted to view a ticket.
     *
     * @param ticket the ticket being evaluated
     * @param userID the identifier of the user requesting access
     * @return {@code true} if the user can view the ticket; {@code false} otherwise
     */
    boolean canViewTicket(Ticket ticket, String userID);

    /**
     * Determines whether the current user is permitted to view a note.
     *
     * @param note the note being evaluated
     * @return {@code true} if the user can view the note; {@code false} otherwise
     */
    boolean canViewNote(Note note);

}