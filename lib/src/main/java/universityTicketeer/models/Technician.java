package universityTicketeer.models;

/**
 * Represents an IT technician within the university ticketing system.
 * <p>
 * A Technician inherits the common user information from {@link User}
 * and the organizational position field from {@link Employee}.
 * Technicians are responsible for managing and resolving IT support tickets.
 * </p>
 */
public class Technician extends Employee {

    /**
     * Constructs a Technician with the specified user information and position.
     *
     * @param userID    the technician's unique user ID
     * @param firstName the technician's first name
     * @param lastName  the technician's last name
     * @param position  the technician's position within the organization
     */
    public Technician(String userID, String firstName, String lastName, String position) {

        super(userID, firstName, lastName, position);

    }

}