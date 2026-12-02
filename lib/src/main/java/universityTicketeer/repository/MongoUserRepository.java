package universityTicketeer.repository;

import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.mongodb.client.model.Sorts;

import universityTicketeer.models.Employee;
import universityTicketeer.models.Student;
import universityTicketeer.models.Technician;
import universityTicketeer.models.User;

import static com.mongodb.client.model.Filters.eq;

/**
 * MongoDB implementation of the {@link UserRepository} interface.
 * <p>
 * Provides persistence operations for users in the university IT ticketing
 * system. Supports retrieving, saving, and deleting users while preserving
 * their specific user types, such as {@link Student}, {@link Employee},
 * and {@link Technician}.
 * </p>
 */
public class MongoUserRepository implements UserRepository {

    /** MongoDB collection used to store user documents. */
    private MongoCollection<Document> collection;

    /** Stores the next available user identifier. */
    private long nextId;

    /**
     * Constructs a MongoUserRepository using the specified MongoDB database.
     * <p>
     * Retrieves the {@code users} collection and creates a unique ascending
     * index on the {@code userId} field to prevent duplicate user identifiers.
     * </p>
     *
     * @param database the MongoDB database containing the users collection
     */
    public MongoUserRepository(MongoDatabase database) {

        this.collection = database.getCollection("users");

        this.collection.createIndex(
            Indexes.ascending("userId"), new IndexOptions().unique(true)
        );

    }

    /**
     * Retrieves all users stored in the MongoDB collection.
     *
     * @return a list containing all users
     */
    @Override
    public List<User> findAllUsers() {

        List<User> users = new ArrayList<>();

        for (Document document : collection.find()) {

            User user = new User(
                document.getString("userId"),
                document.getString("firstName"),
                document.getString("lastName")
            );

            users.add(user);

        }

        return users;

    }

    /**
     * Searches for a user using their unique identifier.
     * <p>
     * Reconstructs the appropriate user subtype based on the stored
     * {@code userType} field.
     * </p>
     *
     * @param id the unique identifier of the user
     * @return an Optional containing the matching user, or an empty Optional
     *         if no user exists with the specified identifier
     * @throws IllegalArgumentException if the stored user type is unknown
     */
    @Override
    public Optional<User> findUserById(String id) {

        Document found = collection.find(eq("userId", id)).first();

        if (found == null) {
            return Optional.empty();
        }

        User user = switch (found.getString("userType")) {

            case "STUDENT" -> new Student(
                found.getString("userId"),
                found.getString("firstName"),
                found.getString("lastName")
            );

            case "EMPLOYEE" -> new Employee(
                found.getString("userId"),
                found.getString("firstName"),
                found.getString("lastName"),
                found.getString("position")
            );

            case "TECHNICIAN" -> new Technician(
                found.getString("userId"),
                found.getString("firstName"),
                found.getString("lastName"),
                found.getString("position")
            );

            default -> throw new IllegalArgumentException("Unknown user type");

        };

        return Optional.of(user);

    }

    /**
     * Saves a user to the MongoDB collection.
     * <p>
     * Determines the user's subtype and stores the corresponding
     * {@code userType} value alongside their identifying information.
     * </p>
     *
     * @param user the user to persist
     */
    @Override
    public void save(User user) {

        Document newUser = new Document()
            .append("userId", user.getUserId())
            .append("firstName", user.getFirstName())
            .append("lastName", user.getLastName());

        if (user instanceof Technician) {
            newUser.append("userType", "TECHNICIAN");
        }
        else if (user instanceof Employee) {
            newUser.append("userType", "EMPLOYEE");
        }
        else if (user instanceof Student) {
            newUser.append("userType", "STUDENT");
        }

        collection.insertOne(newUser);

    }

    /**
     * Deletes a user from the MongoDB collection using their unique identifier.
     *
     * @param id the unique identifier of the user to delete
     */
    @Override
    public void deleteById(String id) {

        collection.deleteOne(eq("userId", id));

    }

    /**
     * Determines the next available user identifier.
     * <p>
     * Retrieves the user with the highest identifier and increments its
     * numeric value. Returns {@code 0} when the collection is empty.
     * </p>
     *
     * @return the next available user identifier
     */
    @Override
    public long getNextUserId() {

        Document lastUser = collection.find()
            .sort(Sorts.descending("userId"))
            .first();

        if (lastUser == null) {
            nextId = 0;
        }
        else {
            nextId = Long.parseLong(lastUser.getString("userId")) + 1;
        }

        return nextId;

    }

}