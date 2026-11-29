package _ITTicketSystem.services;

import _ITTicketSystem.models.Note;
import _ITTicketSystem.models.NoteVisibility;
import _ITTicketSystem.models.Ticket;

public class UserTerminalPolicy implements TerminalPolicy {

	private static final String[] regularCommands = {"submit-ticket","add-note","find","help","exit", "ticket", "all-tickets"};
	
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
	
	@Override
	public void displayFind() {				
		System.out.println("+---------------------------- Search Options -----------------------------------+");
		System.out.println("ticket        - find a ticket (by ID).");
		System.out.println("all-tickets   - lists all tickets sorted by ticket id.");
		System.out.println("exit          - leave current menu");
		System.out.println("+-------------------------------------------------------------------------------+");
	}
	
	@Override
	public void displayMetrics() {
		System.out.println("User facing metrics are not available yet.");
	}
	
	
	@Override
	public boolean isAuthorizedCommand(String command) {
		for(int i=0; i < regularCommands.length; i++) {
			if(command.equalsIgnoreCase(regularCommands[i])) {
				return true;
			}
		}
		return false;
	}
	
	@Override
	public boolean canViewNote(Note note) {
		if(note.getNoteVisiblity() == NoteVisibility.EXTERNAL) return true;
		return false;
	}
	
	@Override
	public boolean canViewTicket(Ticket ticket, String userID) {
		if(ticket.getUserID() == userID) return true;
		return false;
	}
	

}
