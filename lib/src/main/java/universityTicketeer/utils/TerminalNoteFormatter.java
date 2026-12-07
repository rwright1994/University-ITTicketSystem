package universityTicketeer.utils;

import java.time.format.DateTimeFormatter;
import java.util.List;

import universityTicketeer.models.Note;
import universityTicketeer.models.NoteVisibility;
import universityTicketeer.services.TerminalPolicy;

/**
 * Formats ticket notes for display in the terminal.
 * <p>
 * Implements {@link TerminalFormatter} to provide formatted output for
 * individual notes and collections of notes. Uses {@link TerminalPolicy}
 * to determine which notes the current user is authorized to view.
 * </p>
 */
public class TerminalNoteFormatter implements TerminalFormatter<Note> {

    /** Terminal access policy used to determine note visibility. */
    private final TerminalPolicy tp;

    /**
     * Constructs a TerminalNoteFormatter using the specified terminal policy.
     *
     * @param tp the terminal policy used to evaluate note visibility
     */
    public TerminalNoteFormatter(TerminalPolicy tp) {

        this.tp = tp;

    }

    /**
     * Formats an individual note for terminal display.
     *
     * @param note the note to format
     * @return a formatted string representation of the note
     */
    @Override
    public String format(Note note) {
        return null;
    }

    /**
     * Formats a collection of notes for terminal display.
     * <p>
     * Only notes permitted by the current terminal policy are included.
     * Displays the author, posting date, and content of each visible note.
     * Note content is wrapped to fit the terminal output width.
     * </p>
     *
     * @param notes the list of notes to format
     * @return a formatted string containing the visible notes, or a message
     *         indicating that no notes are available
     */
    @Override
    public String format(List<Note> notes) {

        if (notes == null || notes.isEmpty()) {
            return "No new notes have been added to the ticket yet.";
        }

        StringBuilder output = new StringBuilder();

        output.append("+-------------------------------------------------------------------------------+\n");
        output.append("                       TICKET NOTES\n");
        output.append("+-------------------------------------------------------------------------------+\n");

        for (Note note : notes) { 
        	if( (note.getNoteVisiblity() == NoteVisibility.EXTERNAL) || (note.getNoteVisiblity() == NoteVisibility.INTERNAL && tp.canViewInternalNote())) {
                output.append("+-------------------------------------------------------------------------------+\n");
                output.append(String.format("| Posted By:  %s%n",note.getUserId() == null ? "Unknown" : note.getUserId()));
                output.append(String.format("| Date:       %s%n",note.getPostedDate().format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"))));

                String content = note.getContent();
                int contentWidth = 64;
                for (int i = 0; i < content.length(); i += contentWidth) {

                    int end = Math.min(i + contentWidth, content.length());

                    output.append(i == 0 ? "| Content:    " : "|             ");
                    output.append(content, i, end).append("\n");
                }
                output.append("+-------------------------------------------------------------------------------+\n");
        	}	
        }
        return output.toString();
    }
}