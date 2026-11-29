package _ITTicketSystem.services;

import _ITTicketSystem.models.Note;
import _ITTicketSystem.models.Ticket;

public interface TerminalPolicy {

	void displayHelp();
	void displayFind();
	void displayMetrics();
	
	boolean isAuthorizedCommand(String command);
	boolean canViewTicket(Ticket ticket, String userID);
	boolean canViewNote(Note note);
}
