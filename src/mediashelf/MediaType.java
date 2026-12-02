package mediashelf;

/**
 * The kinds of media: book, movie, or game.
 * Each type knows its form labels, so the GUI doesn't need instanceof.
 *
 * @author Aero Larson
 * @version Week 4
 */
public enum MediaType {
    /** A book. */
    BOOK("Book", "Author", "Pages"),
    /** A movie. */
    MOVIE("Movie", "Director", "Minutes"),
    /** A video game. */
    GAME("Game", "Platform", "Hours played");

    private final String displayName;
    private final String creatorLabel;
    private final String extraLabel;

    /**
     * @param displayName  name shown to the user
     * @param creatorLabel label for the creator field
     * @param extraLabel   label for the number field
     */
    MediaType(String displayName, String creatorLabel, String extraLabel) {
        this.displayName = displayName;
        this.creatorLabel = creatorLabel;
        this.extraLabel = extraLabel;
    }

    /**
     * Gets the creator label for the form.
     *
     * @return label for the creator field, like "Author"
     */
    public String getCreatorLabel() {
        return creatorLabel;
    }

    /**
     * Gets the number label for the form.
     *
     * @return label for the number field, like "Pages"
     */
    public String getExtraLabel() {
        return extraLabel;
    }

    /**
     * @return the name shown to the user
     */
    @Override
    public String toString() {
        return displayName;
    }
}
