package mediashelf;

/**
 * Something that can be saved as one line of text.
 *
 * @author Aero Larson
 * @version Week 4
 */
public interface Recordable {

    /** Goes between fields in a saved line. */
    String SEPARATOR = "|";

    /**
     * Turns this into one line of text.
     *
     * @return this object as one line for the save file
     */
    String toRecord();
}
