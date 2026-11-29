
package _ITTicketSystem.repository;

// -----------------------------------------------------------------------------
// Java imports
// -----------------------------------------------------------------------------

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

// -----------------------------------------------------------------------------
// MongoDB imports
// -----------------------------------------------------------------------------

import org.bson.Document;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;

import static com.mongodb.client.model.Filters.eq;

// -----------------------------------------------------------------------------
// Application imports
// -----------------------------------------------------------------------------

import _ITTicketSystem.models.Note;
import _ITTicketSystem.models.NoteVisibility;
import _ITTicketSystem.models.Ticket;
import _ITTicketSystem.models.TicketBuilder;
import _ITTicketSystem.models.TicketCategory;
import _ITTicketSystem.models.TicketStatus;
import _ITTicketSystem.models.User;

/**
 * MongoDB implementation of the {@link TicketRepository} interface.
 *
 * <p>
 * This repository handles the persistence and retrieval of ticket data
 * using a MongoDB collection. It provides operations for creating,
 * retrieving, updating, and deleting tickets, as well as managing
 * ticket notes and generating ticket identifiers.
 * </p>
 *
 * <p>
 * MongoDB-specific operations are encapsulated within this class,
 * keeping database implementation details separate from the
 * application's business logic.
 * </p>
 *
 * @author Robert Wright
 * @version 1.0
 * @since 26-10-12
 */
public class MongoTicketRepository implements TicketRepository {

    // -------------------------------------------------------------------------
    // Instance attributes
    // -------------------------------------------------------------------------

    /** MongoDB collection containing ticket documents. */
    private final MongoCollection<Document> collection;

    /** Repository responsible for retrieving user information. */
    private final UserRepository userRepository;

    /** Stores the next available ticket identifier. */
    private int nextId;


    // -------------------------------------------------------------------------
    // Constructor
    // -------------------------------------------------------------------------

    /**
     * Constructs a MongoTicketRepository using the specified database
     * and user repository.
     *
     * <p>
     * Initializes the tickets collection and creates a unique ascending
     * index on the ticket identifier field.
     * </p>
     *
     * @param database MongoDB database containing the ticket collection
     * @param userRepository repository used to retrieve associated users
     */
    public MongoTicketRepository(
            MongoDatabase database,
            UserRepository userRepository) {

        this.collection = database.getCollection("tickets");

        this.collection.createIndex(
                Indexes.ascending("ticketId"),
                new IndexOptions().unique(true));

        this.userRepository = userRepository;
    }


    // -------------------------------------------------------------------------
    // Create operations
    // -------------------------------------------------------------------------

    /**
     * Saves a new ticket to the MongoDB collection.
     *
     * <p>
     * Creates a MongoDB document containing the ticket's identifying
     * information, description, category, submission date, status,
     * and submitting user.
     * </p>
     *
     * @param ticket ticket to be persisted
     */
    @Override
    public void save(Ticket ticket) {

        Document newTicket = new Document();

        newTicket.append("ticketId", ticket.getTicketID())
                .append("title", ticket.getTitle())
                .append("description", ticket.getDescription())
                .append("ticketCategory", ticket.getCategory())
                .append("submissionDate", ticket.getSubmissionDate())
                .append("firstResponseDate", ticket.getFirstResponseDate())
                .append("closeDate", null)
                .append("status", ticket.getStatus())
                .append("technician", ticket.getTechnicianID())
                .append("userId", ticket.getUserID());

        collection.insertOne(newTicket);
    }


    // -------------------------------------------------------------------------
    // Read operations
    // -------------------------------------------------------------------------

    /**
     * Retrieves all tickets stored in the MongoDB collection.
     *
     * <p>
     * Each MongoDB document is converted into a Ticket object using
     * the TicketBuilder.
     * </p>
     *
     * @return list containing all retrieved tickets
     */
    @Override
    public List<Ticket> findAllTickets() {

        List<Ticket> tickets = new ArrayList<>();

        for (Document document : collection.find()) {

            Ticket ticket = new TicketBuilder()
                    .ticketID(document.getString("ticketId"))
                    .title(document.getString("title"))
                    .description(document.getString("description"))
                    .category(TicketCategory.valueOf(document.getString("ticketCategory")))
                    .submissionDate(convertToLocalDateTime(document.getDate("submissionDate")))
                    .firstResponseDate(convertToLocalDateTime(document.getDate("firstResponseDate")))
                    .closeDate(convertToLocalDateTime(document.getDate("closeDate")))
                    .status(TicketStatus.valueOf(document.getString("status")))
                    .technician(document.getString("technician"))
                    .userID(document.getString("userId"))
                    .notes(convertToNotes(document))
                    .build();
            tickets.add(ticket);
        }

        return tickets;
    }

    /**
     * Retrieves a ticket using its unique identifier.
     *
     * <p>
     * Retrieves the associated user and reconstructs any notes
     * stored within the ticket document.
     * </p>
     *
     * @param id unique identifier of the ticket
     * @return Optional containing the ticket if found,
     *         or an empty Optional if no ticket exists
     */
    @Override
    public Optional<Ticket> findTicketById(String id) {

        Document found = collection.find(eq("ticketId", id)).first();

        User user = userRepository.findUserById(found.getString("userId")).orElse(null);

        LocalDateTime submissionDate =convertToLocalDateTime(found.getDate("submissionDate"));
        LocalDateTime firstResponseDate =convertToLocalDateTime(found.getDate("firstResponseDate"));
        LocalDateTime closeDate =convertToLocalDateTime(found.getDate("closeDate"));

        Ticket ticket = new TicketBuilder()
                .ticketID(found.getString("ticketId"))
                .title(found.getString("title"))
                .description(found.getString("description"))
                .category(TicketCategory.valueOf(found.getString("ticketCategory")))
                .submissionDate(submissionDate)
                .firstResponseDate(firstResponseDate)
                .closeDate(closeDate)
                .technician(found.getString("technician"))
                .userID(found.getString("userId"))
                .status(TicketStatus.valueOf(found.getString("status")))
                .build();

        List<Document> notes = found.getList("notes", Document.class);

        if (notes != null) {
            for (Document note : notes) {

                ticket.addNote(new Note(note.getString("noteId"), note.getString("content"), user, NoteVisibility.valueOf(note.getString("visibility"))));
            }
        }
        return Optional.ofNullable(ticket);
    }

    /**
     * Retrieves all tickets submitted by a specific user.
     *
     * <p>
     * Filters the MongoDB collection using the supplied user identifier
     * and converts matching documents into Ticket objects.
     * </p>
     *
     * @param id identifier of the user whose tickets are being retrieved
     * @return Optional containing the list of matching tickets
     */
    @Override
    public Optional<List<Ticket>> findAllByUserId(String id) {

        List<Ticket> tickets = new ArrayList<>();

        for (Document document : collection.find(Filters.eq("userId", id))) {

            Ticket ticket = new TicketBuilder()
                    .ticketID(document.getString("ticketId"))
                    .title(document.getString("title"))
                    .description(document.getString("description"))
                    .category(TicketCategory.valueOf(document.getString("ticketCategory")))
                    .submissionDate(convertToLocalDateTime(document.getDate("submissionDate")))
                    .firstResponseDate(convertToLocalDateTime(document.getDate("firstResponseDate")))
                    .closeDate(convertToLocalDateTime(document.getDate("closeDate")))
                    .status(TicketStatus.valueOf(document.getString("status")))
                    .technician(document.getString("technician"))
                    .userID(document.getString("userId"))
                    .notes(convertToNotes(document))
                    .build();

            tickets.add(ticket);
        }

        return Optional.ofNullable(tickets);
    }


    // -------------------------------------------------------------------------
    // Update operations
    // -------------------------------------------------------------------------

    /**
     * Replaces an existing ticket document with updated ticket information.
     *
     * <p>
     * Matches the ticket using its unique identifier and replaces
     * the corresponding MongoDB document.
     * </p>
     *
     * @param ticket ticket containing the updated information
     */
    @Override
    public void findTicketAndUpdate(Ticket ticket) {

        Document updatedTicket = new Document()
                .append("ticketId", ticket.getTicketID())
                .append("title", ticket.getTitle())
                .append("description", ticket.getDescription())
                .append("ticketCategory", ticket.getCategory())
                .append("submissionDate", ticket.getSubmissionDate())
                .append("firstResponseDate", ticket.getFirstResponseDate())
                .append("closeDate", ticket.getCloseDate())
                .append("status", ticket.getStatus())
                .append("technician", ticket.getTechnicianID())
                .append("userId", ticket.getUserID())
                .append("notes", convertNotesToDocuments(ticket.getNotes()));
        

        collection.findOneAndReplace(
                Filters.eq("ticketId", ticket.getTicketID()),
                updatedTicket);
    }

    /**
     * Adds a note to the notes array of an existing ticket document.
     *
     * <p>
     * Converts the supplied Note object into a MongoDB document
     * and appends it to the ticket's notes array.
     * </p>
     *
     * @param ticketId identifier of the ticket receiving the note
     * @param note note to be added
     */
    @Override
    public void addNote(String ticketId, Note note) {

        Document noteDocument = new Document()
                .append("noteId", note.getNoteId())
                .append("content", note.getContent())
                .append("userId", note.getUser().getUserId())
                .append("postedDate", note.getPostedDate())
                .append("visibility", note.getNoteVisiblity().toString());

        collection.updateOne(
                Filters.eq("ticketId", ticketId),
                Updates.push("notes", noteDocument));
    }

    // -------------------------------------------------------------------------
    // Delete operations
    // -------------------------------------------------------------------------
    /**
     * Deletes a ticket from the MongoDB collection using its identifier.
     *
     * @param id unique identifier of the ticket to delete
     */
    @Override
    public void deleteById(String id) {

        this.collection.deleteOne(eq("ticketId", id));
    }

    // -------------------------------------------------------------------------
    // Identifier generation
    // -------------------------------------------------------------------------
    /**
     * Determines the next available ticket identifier.
     *
     * <p>
     * Retrieves the ticket with the highest identifier and increments
     * its numeric value. If the collection is empty, the next identifier
     * is initialized to zero.
     * </p>
     *
     * @return next available ticket identifier
     */
    public int getNextTicketId() {

        Document lastTicket = collection.find().sort(Sorts.descending("ticketId")).first();

        if (lastTicket == null) {
            nextId = 0;
        } else {
            nextId = Integer.parseInt(
                    lastTicket.getString("ticketId")) + 1;
        }

        return nextId;
    }

    // -------------------------------------------------------------------------
    // Conversion utilities
    // -------------------------------------------------------------------------
    /**
     * Converts a Java Date into a LocalDateTime using the system's
     * default time zone.
     *
     * @param date Date value retrieved from MongoDB
     * @return corresponding LocalDateTime value
     */
    private LocalDateTime convertToLocalDateTime(Date date) {
        if (date == null)return null;
        LocalDateTime submission = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
        return submission;
    }
    
    
    /**
     * Converts the notes stored in a MongoDB ticket document into a list
     * of Note objects.
     *
     * Retrieves each note's associated user from the user repository and
     * reconstructs the note's visibility using its stored enum value.
     *
     * @param document the MongoDB document containing the ticket's notes
     * @return a list of reconstructed Note objects, or an empty list if
     *         the document does not contain any notes
     */
    private List<Note> convertToNotes(Document document) {
        List<Note> notes = new ArrayList<>();

        List<Document> noteDocuments =document.getList("notes", Document.class);

        if (noteDocuments == null) {
            return notes;
        }

        for (Document noteDocument : noteDocuments) {

            User user = userRepository.findUserById(noteDocument.getString("userId")).orElse(null);

            Note note = new Note(
                noteDocument.getString("noteId"),
                noteDocument.getString("content"),
                user,
                NoteVisibility.valueOf(noteDocument.getString("visibility"))
            );

            notes.add(note);
        }

        return notes;
    }

    /**
     * Converts a list of Note objects into MongoDB Documents.
     *
     * @param notes the list of notes to convert
     * @return a list of MongoDB Documents
     */
    private List<Document> convertNotesToDocuments(List<Note> notes) {

        List<Document> noteDocuments = new ArrayList<>();

        if (notes == null || notes.isEmpty()) {
            return noteDocuments;
        }

        for (Note note : notes) {

            Document noteDocument = new Document()
                .append("noteId", note.getNoteId())
                .append("content", note.getContent())
                .append("userId", note.getUser().getUserId())
                .append("postedDate", note.getPostedDate())
                .append("visibility", note.getNoteVisiblity().name());

            noteDocuments.add(noteDocument);
        }

        return noteDocuments;
    }
}
