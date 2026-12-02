package universityTicketeer.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import universityTicketeer.models.User;

/**
 * In-memory implementation of the {@link UserRepository} interface.
 * <p>
 * Stores user accounts in a HashMap using their unique user IDs as keys.
 * Data is maintained in memory and is not persisted after the application
 * terminates.
 * </p>
 */
public class InMemoryUserRepository implements UserRepository {

    /** Stores users using their unique IDs as map keys. */
    private final Map<String, User> usersById = new HashMap<>();

    /**
     * Retrieves a user by their unique identifier.
     *
     * @param id the user's unique identifier
     * @return an Optional containing the user, or empty if not found
     */
    @Override
    public Optional<User> findUserById(String id) {

        return Optional.ofNullable(usersById.get(id));

    }

    /**
     * Retrieves all users stored in the repository.
     *
     * @return a list containing all stored users
     */
    @Override
    public List<User> findAllUsers() {

        return new ArrayList<>(usersById.values());

    }

    /**
     * Saves a user to the repository.
     * <p>
     * If a user with the same ID already exists, their record is replaced.
     * </p>
     *
     * @param user the user to save
     */
    @Override
    public void save(User user) {

        usersById.put(user.getUserId(), user);

    }

    /**
     * Deletes a user from the repository using their unique identifier.
     *
     * @param id the unique identifier of the user to delete
     */
    @Override
    public void deleteById(String id) {

        usersById.remove(id);

    }

    /**
     * Determines the next available user identifier.
     * <p>
     * Finds the highest numeric user ID currently stored and increments it.
     * Returns {@code 0} if the repository is empty.
     * </p>
     *
     * @return the next available numeric user identifier
     */
    @Override
    public long getNextUserId() {

        return usersById.keySet()
                .stream()
                .mapToLong(Long::parseLong)
                .max()
                .orElse(-1) + 1;

    }

}