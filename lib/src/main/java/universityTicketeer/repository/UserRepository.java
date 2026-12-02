package universityTicketeer.repository;

import java.util.List;
import java.util.Optional;

import universityTicketeer.models.User;

/**
 * Defines the persistence operations for managing user accounts.
 * <p>
 * Provides an abstraction for retrieving, saving, and deleting users.
 * Implementations may use different storage mechanisms, such as MongoDB
 * or in-memory collections.
 * </p>
 */
public interface UserRepository {

    /**
     * Retrieves all users stored in the repository.
     *
     * @return a list containing all stored users
     */
    List<User> findAllUsers();

    /**
     * Searches for a user using their unique identifier.
     *
     * @param id the unique identifier of the user
     * @return an Optional containing the matching user, or empty if not found
     */
    Optional<User> findUserById(String id);

    /**
     * Saves a user account to the repository.
     * <p>
     * If a user with the same identifier already exists, the implementation
     * determines whether the existing record is replaced or an error occurs.
     * </p>
     *
     * @param user the user account to persist
     */
    void save(User user);

    /**
     * Deletes a user account using its unique identifier.
     *
     * @param id the unique identifier of the user to delete
     */
    void deleteById(String id);

    /**
     * Determines the next available user identifier.
     *
     * @return the next available user ID
     */
    long getNextUserId();

}