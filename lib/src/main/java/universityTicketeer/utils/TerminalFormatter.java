package universityTicketeer.utils;

import java.util.List;

/**
 * Defines a generic formatting contract for displaying objects in the terminal.
 * <p>
 * Implementations provide formatting logic for individual objects and
 * collections of objects. This allows different model types to have
 * their own terminal presentation formats while sharing a common interface.
 *
 * @param <T> the type of object supported by the formatter
 */
public interface TerminalFormatter<T> {

    /**
     * Formats a single object for terminal display.
     *
     * @param obj the object to format
     * @return a formatted string representation of the object
     */
    String format(T obj);

    /**
     * Formats a list of objects for terminal display.
     *
     * @param list the list of objects to format
     * @return a formatted string representation of the list
     */
    String format(List<T> list);

}