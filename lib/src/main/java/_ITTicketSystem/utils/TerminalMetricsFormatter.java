package _ITTicketSystem.utils;

import java.time.Duration;

public class TerminalMetricsFormatter {
	

	public String format(String ticketId, Duration firstResponseTime, Duration resolutionTime) {
	    StringBuilder output = new StringBuilder();

	    output.append("+-------------------------------------------------------------------------------+\n");
	    output.append(String.format("|%42s%-37s|%n", "TICKET #" + ticketId + " METRICS", ""));
	    output.append("+-------------------------------------------------------------------------------+\n");
	    output.append(String.format("| %-38s %18s |%n","First Response Time:", formatDuration(firstResponseTime)));
	    output.append(String.format("| %-37s %18s |%n","Resolution Time:", formatDuration(resolutionTime)));
	    output.append("+-------------------------------------------------------------------------------+\n");
	    return output.toString();

		
	}

	public String format( int totalTickets,int closedTickets,int inProgressTickets,int overdueTickets,int newTickets,Duration avgFirstResponseTime,Duration avgResolutionTime) {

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
		    output.append(String.format("| %-38s %18s |%n","Average First Response:",formatDuration(avgFirstResponseTime)));
		    output.append(String.format("| %-38s %18s |%n","Average Resolution:",formatDuration(avgResolutionTime)));
		    output.append("+-------------------------------------------------------------------------------+\n");

		    return output.toString();
	}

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
