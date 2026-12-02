package universityTicketeer.services;

import java.util.List;
import java.util.Optional;

import universityTicketeer.models.Employee;
import universityTicketeer.models.Student;
import universityTicketeer.models.Technician;
import universityTicketeer.models.User;
import universityTicketeer.repository.UserRepository;

/**
 * Provides user creation and retrieval operations for the IT ticketing system.
 * <p>
 * Responsible for creating user accounts, generating unique user identifiers,
 * and delegating user persistence and retrieval operations to the
 * {@link UserRepository}.
 * </p>
 */
public class UserCreationService {

    /** Repository used to persist and retrieve user accounts. */
    private UserRepository repository;

    /** The next available user identifier. */
    private long nextId = 300000000;

    /**
     * Constructs a UserCreationService using the specified user repository.
     * <p>
     * Initializes the user ID sequence using the repository's next available
     * identifier when existing user records are present.
     * </p>
     *
     * @param repository the repository used for user persistence
     */
    public UserCreationService(UserRepository repository) {

        this.repository = repository;

        long repositoryId = repository.getNextUserId();

        if (repositoryId != 0) {
            nextId = repositoryId;
        }

    }

    /**
     * Creates a new student account.
     *
     * @param fn the student's first name
     * @param ln the student's last name
     * @return a newly created Student object
     */
    public User createStudent(String fn, String ln) {

        User newStudent = new Student(generateUserId(), fn, ln);

        return newStudent;

    }

    /**
     * Creates a new employee account with the specified organizational position.
     *
     * @param fn       the employee's first name
     * @param ln       the employee's last name
     * @param position the employee's position within the organization
     * @return a newly created Employee object
     */
    public User createEmployee(String fn, String ln, String position) {

        User newEmployee = new Employee(generateUserId(), fn, ln, position);

        return newEmployee;

    }

    /**
     * Creates a new technician account.
     * <p>
     * Assigns the default organizational position of {@code Technician}.
     * </p>
     *
     * @param fn the technician's first name
     * @param ln the technician's last name
     * @return a newly created Technician object
     */
    public User createTechnician(String fn, String ln) {

        User newTechnician = new Technician(generateUserId(), fn, ln, "Technician");

        return newTechnician;

    }

    /**
     * Saves a user account to the repository.
     *
     * @param user the user account to persist
     */
    public void save(User user) {

        repository.save(user);

    }

    /**
     * Retrieves all user accounts stored in the repository.
     *
     * @return a list containing all stored users
     */
    public List<User> findAllUsers() {

        return repository.findAllUsers();

    }

    /**
     * Searches for a user account using its unique identifier.
     *
     * @param ticketId the unique identifier of the user
     * @return an Optional containing the matching user, or an empty Optional
     *         if no matching user exists
     */
    public Optional<User> findUserById(String ticketId) {

        return repository.findUserById(ticketId);

    }

    /**
     * Generates the next user identifier and increments the ID sequence.
     *
     * @return the generated user identifier as a String
     */
    private String generateUserId() {

        return String.valueOf(nextId++);

    }

}