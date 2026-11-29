package _ITTicketSystem.services;

import _ITTicketSystem.models.Note;
import _ITTicketSystem.models.Ticket;

public class TechnicianTerminalPolicy implements TerminalPolicy {
	
	private static final String[] technicianCommands = {"create-account","submit-ticket","find","metrics","help","exit","ticket","all-tickets", 
			"all-user","add-note", "close-ticket", "combined", "individual","all"};

	@Override
	public void displayHelp() {
		System.out.println("+----------------------------- Available Commands ------------------------------+");
		System.out.println("  create-account - Register a new user.");
		System.out.println("  submit-ticket  - Submit a new ticket.");
		System.out.println("  close-ticket   - Close a ticket by ID.");
		System.out.println("  find           - Find a ticket or user.");
		System.out.println("  metrics        - look at metric data.");
		System.out.println("  help           - Show available commands.");
		System.out.println("  exit           - Exit application.");
		System.out.println("+-------------------------------------------------------------------------------+");
	}
	
	@Override
	public void displayFind() {
		System.out.println("+---------------------------- Search Options -----------------------------------+");
		System.out.println("  ticket        - Find a ticket (by ID).");
		System.out.println("  all-tickets   - Lists all tickets sorted by ticket id.");
		System.out.println("  all-users     - Lists all users sorted by last name");
		System.out.println("  exit          - Leave current menu");
		System.out.println("+-------------------------------------------------------------------------------+");
	}
	
	@Override
	public void displayMetrics() {
		System.out.println("+---------------------------- Mertic Options -----------------------------------+");
		System.out.println("  combined      - List the combined metrics for all the tickets.");
		System.out.println("  individual    - Get individual metrics on a specific by ID.");
		System.out.println("+-------------------------------------------------------------------------------+");
	}
	

	@Override
	public boolean isAuthorizedCommand(String command) {
		for(int i=0; i < technicianCommands.length; i++) {
			if(command.equalsIgnoreCase(technicianCommands[i])) {
				return true;
			}
		}
		return false;
	}
	
	public boolean canViewTicket(Ticket ticket, String userID) {
		return true;
	}
	
	public boolean canViewNote(Note note) {
		return true;
	}
	
}
