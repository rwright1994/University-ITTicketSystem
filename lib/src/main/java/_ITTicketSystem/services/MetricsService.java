package _ITTicketSystem.services;

import java.time.Duration;
import java.util.List;

import _ITTicketSystem.models.Ticket;
import _ITTicketSystem.models.TicketStatus;

public class MetricsService {

	public Duration calculateAverageFirstResponseTime(List<Ticket> tickets) {
		Duration total = Duration.ZERO;
		int count = 0;
		
        for (Ticket ticket : tickets) {
            Duration responseTime = ticket.getFirstResponseTime();

            if (responseTime != null) {
                total = total.plus(responseTime);
                count++;
            }
        }

        return count == 0 ? null : total.dividedBy(count);
		
	}
	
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

	public int getClosedTicketCount(List<Ticket> tickets) {
		int count = 0;
		for(Ticket ticket: tickets) {
			if(ticket.getStatus() == TicketStatus.CLOSED) {
				count++;
			}
		}
		return count;
	}
	
	public int getInProgressTicketCount(List<Ticket> tickets) {
		int count = 0;
		for(Ticket ticket: tickets) {
			if(ticket.getStatus() == TicketStatus.IN_PROGRSS) {
				count++;
			}
		}
		return count;
	}
	
	public int getOverdueTicketCount(List<Ticket> tickets) {
		int count = 0;
		for(Ticket ticket: tickets) {
			if(ticket.getStatus() == TicketStatus.OVERDUE) {
				count++;
			}
		}
		return count;
	}
	
	public int getNewTicketCount(List<Ticket> tickets) {
		int count = 0;
		for(Ticket ticket: tickets) {
			if(ticket.getStatus() == TicketStatus.NEW) {
				count++;
			}
		}
		return count;
	}
}
