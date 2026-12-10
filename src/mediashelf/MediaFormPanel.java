package mediashelf;

import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * The form on the right side for typing in a new item.
 * MediaFormPanel is-a JPanel.
 *
 * @author Aero Larson
 * @version Week 5
 */
public class MediaFormPanel extends JPanel {

    /** Eclipse wants this for Serializable classes. */
    private static final long serialVersionUID = 1L;

    /** Book, movie, or game. */
    private final JComboBox<MediaType> typeBox;

    /** Title box. */
    private final JTextField titleField;

    /** Year box. */
    private final JTextField yearField;

    /** Author, director, or platform box. */
    private final JTextField creatorField;

    /** Pages, minutes, or hours box. */
    private final JTextField extraField;

    /** Label that says Author, Director, or Platform. */
    private final JLabel creatorLabel;

    /** Label that says Pages, Minutes, or Hours played. */
    private final JLabel extraLabel;

    /** 1 to 5. */
    private final JComboBox<Integer> ratingBox;

    /** Planned, in progress, or finished. */
    private final JComboBox<Status> statusBox;

    /**
     * Makes the form. One label and one box per row.
     */
    public MediaFormPanel() {
        super(new GridLayout(0, 2, 5, 5));

        typeBox = new JComboBox<MediaType>(MediaType.values());
        titleField = new JTextField(12);
        yearField = new JTextField(12);
        creatorField = new JTextField(12);
        extraField = new JTextField(12);

        // starts on Book. next week a listener on typeBox changes these
        creatorLabel = new JLabel(MediaType.BOOK.getCreatorLabel() + ":");
        extraLabel = new JLabel(MediaType.BOOK.getExtraLabel() + ":");

        ratingBox = new JComboBox<Integer>();
        for (int rating = MediaItem.MIN_RATING; rating <= MediaItem.MAX_RATING; rating++) {
            ratingBox.addItem(rating);
        }
        statusBox = new JComboBox<Status>(Status.values());

        add(new JLabel("Type:"));
        add(typeBox);
        add(new JLabel("Title:"));
        add(titleField);
        add(new JLabel("Year:"));
        add(yearField);
        add(creatorLabel);
        add(creatorField);
        add(extraLabel);
        add(extraField);
        add(new JLabel("Rating:"));
        add(ratingBox);
        add(new JLabel("Status:"));
        add(statusBox);
    }

    /**
     * Empties the form so it's ready for the next item.
     */
    public void clear() {
        typeBox.setSelectedIndex(0);
        titleField.setText("");
        yearField.setText("");
        creatorField.setText("");
        extraField.setText("");
        ratingBox.setSelectedIndex(0);
        statusBox.setSelectedIndex(0);
    }
}
