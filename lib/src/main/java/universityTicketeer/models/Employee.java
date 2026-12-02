package universityTicketeer.models;

/**
 * Represents an employee user within the IT ticketing system.
 * <p>
 * An employee inherits common user information from {@link User}
 * and maintains an organizational position.
 * </p>
 */
public class Employee extends User {

    /** The employee's position within the organization. */
    private final String position;
    
    /** The employee's employment status. */
    private boolean isEmployed;
    /**
     * Constructs an Employee with the specified user information and position.
     *
     * @param userID    the employee's unique user ID
     * @param firstName the employee's first name
     * @param lastName  the employee's last name
     * @param position  the employee's position within the organization
     */
    public Employee(String userID, String firstName, String lastName, String position) {

        super(userID, firstName, lastName);
        this.position = position;
        this.isEmployed = true;
    }

    /**
     * Retrieves the employee's organizational position.
     *
     * @return the employee's position
     */
    public String getPosition() {

        return position;

    }
    
    /**
     * Retrieves the employee's employment status position.
     *
     * @return the employee's employment status.
     */
    public boolean getEmploymentStatus() {

        return isEmployed;

    }
    
    /**
     * Changes the employee's employment status.
     *
     * @return nothing.
     */
    public void changeEmploymentStatus() {
    	this.isEmployed = !this.isEmployed;
    }

}