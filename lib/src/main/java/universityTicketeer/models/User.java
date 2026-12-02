package universityTicketeer.models;

/**
 * Represents a user within the university IT ticketing system.
 * <p>
 * Stores the user's unique identifier and personal name information.
 * Serves as the base class for specialized user types, such as
 * {@link Student}, {@link Employee}, and {@link Technician}.
 * </p>
 */
public class User {

    /** The user's unique identifier. */
    private final String userID;

    /** The user's first name. */
    private String firstName;

    /** The user's last name. */
    private String lastName;

    /**
     * Constructs a User with the specified identifier and name.
     *
     * @param userID    the user's unique identifier
     * @param firstName the user's first name
     * @param lastName  the user's last name
     */
    public User(String userID, String firstName, String lastName) {

        this.userID = userID;
        this.firstName = firstName;
        this.lastName = lastName;

    }

    /**
     * Retrieves the user's unique identifier.
     *
     * @return the user's ID
     */
    public String getUserId() {

        return this.userID;

    }

    /**
     * Updates the user's first name.
     *
     * @param newFirstName the new first name
     */
    public void setFirstName(String newFirstName) {

        this.firstName = newFirstName;

    }

    /**
     * Retrieves the user's first name.
     *
     * @return the user's first name
     */
    public String getFirstName() {

        return this.firstName;

    }

    /**
     * Updates the user's last name.
     *
     * @param newLastName the new last name
     */
    public void setLastName(String newLastName) {

        this.lastName = newLastName;

    }

    /**
     * Retrieves the user's last name.
     *
     * @return the user's last name
     */
    public String getLastName() {

        return this.lastName;

    }

    /**
     * Returns a string representation of the user, including their
     * unique identifier and name.
     *
     * @return a formatted string containing the user's information
     */
    @Override
    public String toString() {

        return "User{id=" + userID + ", firstName='" + firstName + "', lastName='" + lastName + "}";

    }

}