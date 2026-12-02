package mediashelf;

/**
 * How far along I am with an item.
 *
 * @author Aero Larson
 * @version Week 4
 */
public enum Status {
    /** Haven't started it yet. */
    PLANNED("Planned"),
    /** Started but not done. */
    IN_PROGRESS("In progress"),
    /** Done with it. */
    FINISHED("Finished");

    private final String displayName;

    /**
     * @param displayName name shown to the user
     */
    Status(String displayName) {
        this.displayName = displayName;
    }

    /**
     * @return the name shown to the user
     */
    @Override
    public String toString() {
        return displayName;
    }
}
