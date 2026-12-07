
package universityTicketeer.views;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;

import universityTicketeer.models.Employee;
import universityTicketeer.models.Note;
import universityTicketeer.models.NoteVisibility;
import universityTicketeer.models.Student;
import universityTicketeer.models.Technician;
import universityTicketeer.models.Ticket;
import universityTicketeer.models.TicketCategory;
import universityTicketeer.models.User;
import universityTicketeer.services.MetricsService;
import universityTicketeer.services.TechnicianTerminalPolicy;
import universityTicketeer.services.TerminalPolicy;
import universityTicketeer.services.TicketNoteService;
import universityTicketeer.services.TicketService;
import universityTicketeer.services.UserCreationService;
import universityTicketeer.services.UserTerminalPolicy;
import universityTicketeer.utils.TerminalFormatter;
import universityTicketeer.utils.TerminalMetricsFormatter;
import universityTicketeer.utils.TerminalNoteFormatter;
import universityTicketeer.utils.TerminalTicketFormatter;
import universityTicketeer.utils.TerminalUserFormatter;

/**
 * Controls the command-line interface for the University Ticketeer system.
 *
 * Coordinates user input, command execution, service operations, and
 * terminal output. Delegates business operations to the appropriate
 * services and uses terminal policies to control user permissions.
 */
public class TerminalView {

    // Constants

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_WHITE = "\u001B[37m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";

    // Instance attributes

    private boolean running;
    private final Scanner scanner;

    private final TicketService ticketService;
    private final MetricsService metricsService;
    private final UserCreationService userCreationService;
    private final TicketNoteService ticketNoteService;

    private TerminalPolicy terminalPolicy;

    private TerminalFormatter<Ticket> ticketFormatter;
    private TerminalFormatter<User> userFormatter;
    private TerminalFormatter<Note> noteFormatter;
    private TerminalMetricsFormatter metricsFormatter;

    private final Map<String, Runnable> commands;
    private User currUser;


    // Constructor

    /**
     * Constructs the terminal view with the required services.
     *
     * Initializes the available commands and sets the application
     * running state to true.
     *
     * @param ticketService       service responsible for ticket operations
     * @param metricsService      service responsible for ticket metrics
     * @param ticketNoteService   service responsible for ticket notes
     * @param userCreationService service responsible for user operations
     */
    public TerminalView(Scanner scanner,
            TicketService ticketService,
            MetricsService metricsService,
            TicketNoteService ticketNoteService,
            UserCreationService userCreationService) {
    	this.scanner = scanner;
        this.ticketService = ticketService;
        this.metricsService = metricsService;
        this.ticketNoteService = ticketNoteService;
        this.userCreationService = userCreationService;

        this.commands = Map.of(
                "help", this::showHelp,
                "create-account", this::handleCreateUser,
                "close-ticket", this::handleCloseTicket,
                "submit-ticket", this::handleSubmitTicket,
                "add-note", this::handleAddNote,
                "metrics", this::handleMetrics,
                "find", this::handleFind,
                "exit", this::exit
        );

        running = true;
    }


    // Application display methods

    /**
     * Displays the application's title and logo in the terminal.
     */
    public void showTitle() {
        setTextColor(ANSI_GREEN);
        System.out.println("""
                ╔════════════════════════════════════════════════════════════════════════╗
                ║                                                                        ║
                ║  ██╗   ██╗████████╗██╗ ██████╗██╗  ██╗███████╗███████╗███████╗██████╗  ║
                ║  ██║   ██║╚══██╔══╝██║██╔════╝██║ ██╔╝██╔════╝██╔════╝██╔════╝██╔══██╗ ║
                ║  ██║   ██║   ██║   ██║██║     █████╔╝ █████╗  █████╗  █████╗  ██████╔╝ ║
                ║  ██║   ██║   ██║   ██║██║     ██╔═██╗ ██╔══╝  ██╔══╝  ██╔══╝  ██╔══██╗ ║
                ║  ╚██████╔╝   ██║   ██║╚██████╗██║  ██╗███████╗███████╗███████╗██║  ██║ ║
                ║   ╚═════╝    ╚═╝   ╚═╝ ╚═════╝╚═╝  ╚═╝╚══════╝╚══════╝╚══════╝╚═╝  ╚═╝ ║
                ║                                                                        ║
                ║                          U T I C K E T E E R                           ║
                ║                                                                        ║
                ║                      CAMPUS IT SERVICE MANAGEMENT                      ║
                ║                                                                        ║
                ╚════════════════════════════════════════════════════════════════════════╝
                """);
        resetTextColor();
    }

    /**
     * Displays the application's welcome message.
     */
    public void showWelcomeMessage() {

        System.out.println("Welcome to the University Ticketeer. A fast an easy way to submit technology issues to university IT technicians!");
        setTextColor(ANSI_YELLOW);
        System.out.println("Stop by the IT Service desk if you need immediate assistance!");
        System.out.println("Type 'help' to list available commands.");
        resetTextColor();
    }

    /**
     * Displays the commands available to the currently logged-in user.
     */
    private void showHelp() {
        setTextColor(ANSI_YELLOW);
        terminalPolicy.displayHelp();
        resetTextColor();
    }


    // Authentication and account management

    /**
     * Creates and saves a new student, employee, or technician account.
     *
     * @return the newly created user, or null if account creation fails
     */
    private User handleCreateUser() {

        System.out.print("Enter first name: ");
        setTextColor(ANSI_RED);
        String fn = scanner.nextLine().trim();
        resetTextColor();

        if (fn.isEmpty()) {
            System.out.println("First name cannot be empty.");
            return null;
        }

        System.out.print("Enter last name: ");
        setTextColor(ANSI_RED);
        String ln = scanner.nextLine().trim();
        resetTextColor();

        if (ln.isEmpty()) {
            System.out.println("Last name cannot be empty.");
            return null;
        }

        System.out.print("Account type (S = Student, E = Employee, T = Technician): ");
        setTextColor(ANSI_RED);
        String accountType = scanner.nextLine().trim();
        resetTextColor();
        User newUser;

        switch (accountType.toLowerCase()) {
            case "s":
                newUser = userCreationService.createStudent(fn, ln);
                break;

            case "e":
            	System.out.print("What is their position: ");
            	setTextColor(ANSI_RED);
            	String position = scanner.nextLine();
                newUser = userCreationService.createEmployee(fn, ln,position);
                resetTextColor();
                break;

            case "t":
                newUser = userCreationService.createTechnician(fn, ln);
                break;

            default:
                System.out.println("Invalid account type. Please enter S, E, or T.");
                return null;
        }

        if (newUser == null) {
            System.out.println("Account creation failed. Please try again.");
            return null;
        }

        userCreationService.save(newUser);

        System.out.println("Account successfully created.");
        System.out.println("Your user ID is: " + newUser.getUserId());

        return newUser;
    }

    /**
     * Authenticates a user using their registered user ID.
     *
     * Determines the appropriate terminal policy based on the user's
     * role and initializes the terminal formatters.
     */
    /**
     * Authenticates an existing user or creates a new account.
     *
     * Initializes the user's terminal policy and formatters after
     * successful authentication.
     */
    public void handleLogin() {

        User foundUser = null;

        while (foundUser == null) {

            System.out.print("Are you already registered (Y/N)? ");
            setTextColor(ANSI_RED);
            String input = scanner.nextLine().trim();
            resetTextColor();

            if (input.equalsIgnoreCase("N")) {

                foundUser = handleCreateUser();

            } else if (input.equalsIgnoreCase("Y")) {

                System.out.print("Enter your ID: ");
                setTextColor(ANSI_RED);
                String loginId = scanner.nextLine().trim();
                resetTextColor();

                if (loginId.isEmpty()) {
                    System.out.println("User ID cannot be empty.");
                    continue;
                }

                Optional<User> user = userCreationService.findUserById(loginId);

                if (user.isEmpty()) {
                    System.out.println("No account was found with that ID. Please try again.");
                    continue;
                }

                foundUser = user.get();

            } else {
                System.out.println("Invalid selection. Please enter Y or N.");
            }
        }

        currUser = foundUser;

        if (currUser instanceof Technician) {
            terminalPolicy = new TechnicianTerminalPolicy();

        } else if (currUser instanceof Student || currUser instanceof Employee) {
            terminalPolicy = new UserTerminalPolicy();

        } else {
            System.out.println("Your account type is not recognized.");
            currUser = null;
            return;
        }

        ticketFormatter = new TerminalTicketFormatter(terminalPolicy);
        userFormatter = new TerminalUserFormatter();
        noteFormatter = new TerminalNoteFormatter(terminalPolicy);
        metricsFormatter = new TerminalMetricsFormatter();

        System.out.println("Welcome, " + currUser.getFirstName() + "!");
    }


    // Ticket operations

    /**
     * Prompts the current user for ticket details and submits a new ticket.
     *
     * Uses the authenticated user's ID when creating the ticket.
     */
    private void handleSubmitTicket() {

        if (currUser == null) {
            System.out.println("You must be logged in to submit a ticket.");
            return;
        }

        System.out.println("What type of issue are you having?");
        System.out.println("0 - Software");
        System.out.println("1 - Hardware");
        System.out.println("2 - Network");
        System.out.println("3 - Personal Device");
        System.out.print("Enter option: ");
        setTextColor(ANSI_RED);
        String input = scanner.nextLine().trim();
        resetTextColor();
        TicketCategory ticketCategory;

        try {
            int selection = Integer.parseInt(input);

            switch (selection) {
                case 0:
                    ticketCategory = TicketCategory.SOFTWARE;
                    break;

                case 1:
                    ticketCategory = TicketCategory.HARDWARE;
                    break;

                case 2:
                    ticketCategory = TicketCategory.NETWORK;
                    break;

                case 3:
                    ticketCategory = TicketCategory.PERSONAL_DEVICE;
                    break;

                default:
                    System.out.println("Invalid category. Please select a number from 0 to 3.");
                    return;
            }

        } catch (NumberFormatException ex) {
            System.out.println("Invalid input. Please enter a number from 0 to 3.");
            return;
        }

        System.out.print("Enter title: ");
        setTextColor(ANSI_RED);
        String title = scanner.nextLine().trim();
        resetTextColor();

        if (title.isEmpty()) {
            System.out.println("Ticket title cannot be empty.");
            return;
        }

        System.out.println("Enter a brief description of the issue:");
        setTextColor(ANSI_RED);
        String description = scanner.nextLine().trim();
        resetTextColor();

        if (description.isEmpty()) {
            System.out.println("Ticket description cannot be empty.");
            return;
        }

        Ticket ticket = ticketService.issueTicket(
                title,
                description,
                ticketCategory,
                currUser.getUserId()
        );

        ticketService.save(ticket);

        System.out.println("Ticket successfully submitted.");
        System.out.println("Your ticket ID is: " + ticket.getTicketID());
    }

    /**
     * Displays tickets available to the current user and allows a
     * ticket to be closed.
     *
     * Retrieves the selected ticket, closes it, and persists the update.
     */
    public void handleCloseTicket() {

        setTextColor(ANSI_GREEN);
        List<Ticket> tickets = ticketService.findAllTickets();
        System.out.println(ticketFormatter.format(tickets));
        resetTextColor();

        System.out.println("What ticket would you like to close (Enter ID):");
        setTextColor(ANSI_RED);
        String id = scanner.nextLine();
        resetTextColor();
        Optional<Ticket> ticket = ticketService.findTicketById(id);
        resetTextColor();

        if (ticket.isEmpty()) {
            System.out.println("Ticket not found.");
            return;
        }

        ticket.get().closeTicket();
        ticketService.update(ticket.get());
        System.out.println("Ticket successfully closed.");
    }

    /**
     * Searches for tickets or users based on the selected search option.
     *
     * The results displayed depend on the current user's terminal policy
     * and permissions.
     */
    private void handleFind() {

        System.out.println("What are you searching for?");
        setTextColor(ANSI_YELLOW);
        terminalPolicy.displayFind();
        resetTextColor();

        System.out.print("Enter selection:");
        setTextColor(ANSI_RED);
        String selection = scanner.nextLine();
        resetTextColor();

        if (selection.equalsIgnoreCase("ticket")) {
            System.out.print("Ticket ID:");
            setTextColor(ANSI_RED);
            String ticketId = scanner.nextLine();
            resetTextColor();

            Ticket foundTicket = ticketService.findTicketById(ticketId).orElseThrow(() -> new RuntimeException("No ticket found matching the provided ID."));

            setTextColor(ANSI_GREEN);
            System.out.println(ticketFormatter.format(foundTicket));

            if (foundTicket.getNotes() != null) {
                List<Note> ticketNotes = foundTicket.getNotes();
                System.out.println(noteFormatter.format(ticketNotes));
            }
            resetTextColor();

        } else if (selection.equalsIgnoreCase("all-tickets")) {
            setTextColor(ANSI_GREEN);

            if (terminalPolicy instanceof TechnicianTerminalPolicy) {
                List<Ticket> tickets = ticketService.findAllTickets();
                System.out.println(ticketFormatter.format(tickets));
            } else {
                List<Ticket> tickets = ticketService.findTicketsByUserId(currUser.getUserId()).orElseThrow(() -> new RuntimeException("No ticket found matching the provided ID."));
                System.out.println(ticketFormatter.format(tickets));
            }
            resetTextColor();

        } else if (selection.equalsIgnoreCase("all-users") && terminalPolicy.isAuthorizedCommand(selection)) {
            setTextColor(ANSI_GREEN);
            List<User> users = userCreationService.findAllUsers();
            System.out.println(userFormatter.format(users));
            resetTextColor();

        } else {
            System.out.println("Invalid command.");
        }
    }

    /**
     * Adds a note to an existing ticket.
     *
     * Determines note visibility based on the current user's role,
     * creates the note through TicketNoteService, and adds it to the
     * selected ticket.
     */
    public void handleAddNote() {
        NoteVisibility visibility = null;

        System.out.println("What ticket would you like to add a note to? (Enter ticket id)");
        setTextColor(ANSI_RED);
        String ticketId = scanner.nextLine();
        resetTextColor();

        if (terminalPolicy.canViewInternalNote()) {
            System.out.println("Is this note for internal use Y/N?");
            setTextColor(ANSI_RED);
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("y")) {
                visibility = NoteVisibility.INTERNAL;
            } else {
                visibility = NoteVisibility.EXTERNAL;
            }
            resetTextColor();

        } else {
            visibility = NoteVisibility.EXTERNAL;
        }

        System.out.print("Enter new details for the note:");
        setTextColor(ANSI_RED);
        String content = scanner.nextLine();
        resetTextColor();

        Ticket found = ticketService.findTicketById(ticketId).orElseThrow(() -> new RuntimeException("No ticket found matching the provided ID."));

        if (found.getTechnicianID() == null && terminalPolicy instanceof TechnicianTerminalPolicy) {
            ticketService.assignTechnician(found, currUser.getUserId());
            ticketService.recordFirstResponse(found);
        }

        int num = found.getNotes().size() + 1;
        Note note = ticketNoteService.create(Integer.toString(num), content, currUser.getUserId(), visibility);

        ticketNoteService.addNote(ticketId, note);
    }


    // Metrics operations

    /**
     * Displays ticket metrics based on the selected output type.
     *
     * Supports individual ticket metrics and combined metrics
     * calculated across all tickets.
     */
    public void handleMetrics() {
        setTextColor(ANSI_YELLOW);
        terminalPolicy.displayMetrics();
        resetTextColor();

        System.out.print("Select output type:");
        setTextColor(ANSI_RED);
        String input = scanner.nextLine();
        resetTextColor();

        if (input.equalsIgnoreCase("individual")) {
            System.out.print("Enter ticket ID:");
            setTextColor(ANSI_RED);
            String id = scanner.nextLine();
            setTextColor(ANSI_GREEN);

            Ticket ticket = ticketService.findTicketById(id).orElseThrow(() -> new RuntimeException("No ticket found matching the provided ID."));
            System.out.println(metricsFormatter.format(ticket.getTicketID(), ticket.getFirstResponseTime(), ticket.getResolutionTime()));
            resetTextColor();

        } else if (input.equalsIgnoreCase("combined")) {
            List<Ticket> tickets = ticketService.findAllTickets();

            if (tickets != null && !tickets.isEmpty()) {
                setTextColor(ANSI_GREEN);

                Duration avgResponse = metricsService.calculateAverageFirstResponseTime(tickets);
                Duration avgResolution = metricsService.calculateAverageResolutionTime(tickets);

                int closed = metricsService.getClosedTicketCount(tickets);
                int inProgress = metricsService.getInProgressTicketCount(tickets);
                int overdue = metricsService.getOverdueTicketCount(tickets);
                int newTickets = metricsService.getNewTicketCount(tickets);

                System.out.println(metricsFormatter.format(tickets.size(), closed, inProgress, overdue, newTickets, avgResponse, avgResolution));
                resetTextColor();
            }
        }
    }


    // Command handling and input

    /**
     * Reads a command from the terminal.
     *
     * @return the user's input
     */
    public String requestInput() {
        String input = scanner.nextLine();
        return input;
    }

    /**
     * Processes a command entered by the current user.
     *
     * Checks whether the command exists and whether the current user's
     * terminal policy authorizes its execution.
     *
     * @param input the command entered by the user
     */
    public void handleInput(String input) {
        Runnable command = commands.get(input.toLowerCase().trim());

        if (command == null) {
            System.out.println("Please enter a valid command.");
            return;
        }

        if (!terminalPolicy.isAuthorizedCommand(input)) {
            System.out.println("Command not authorized");
            return;
        }

        command.run();
    }


    // Application state and shutdown

    /**
     * Returns whether the application is currently running.
     *
     * @return true if the application is running; otherwise false
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * Stops the application and closes the terminal scanner.
     */
    private void exit() {
        this.running = false;
        System.out.println("Exitting the system.....");
        System.out.println("Thanks for using University Ticketeer! A fast and easy way to submit IT Support Tickets!");
        scanner.close();
    }


    // Terminal formatting utilities

    /**
     * Changes the terminal text colour using the supplied ANSI code.
     *
     * @param ansi the ANSI colour code to apply
     */
    private void setTextColor(String ansi) {
        System.out.print(ansi);
    }

    /**
     * Resets the terminal text colour to its default.
     */
    private void resetTextColor() {
        System.out.print(ANSI_RESET);
    }
}
