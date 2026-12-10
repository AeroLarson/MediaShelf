package mediashelf;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * The ratings grid at the bottom of the window.
 * StatsPanel is-a JPanel.
 *
 * @author Aero Larson
 * @version Week 5
 */
public class StatsPanel extends JPanel {

    /** Eclipse wants this for Serializable classes. */
    private static final long serialVersionUID = 1L;

    /** Header row plus one row per type. */
    private static final int ROWS = MediaType.values().length + 1;

    /** Type name, one column per rating, total, average. */
    private static final int COLS = MediaItem.MAX_RATING + 3;

    /** The grid of labels, laid out like the 2D array in LibraryStats. */
    private final JLabel[][] cells;

    /**
     * Makes the grid with the headers filled in and everything else blank.
     */
    public StatsPanel() {
        super(new GridLayout(ROWS, COLS));
        setBorder(BorderFactory.createTitledBorder("Ratings by Type"));

        cells = new JLabel[ROWS][COLS];
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                cells[row][col] = new JLabel("", SwingConstants.CENTER);
                cells[row][col].setOpaque(true);
                cells[row][col].setBackground(Color.WHITE);
                cells[row][col].setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
                add(cells[row][col]);
            }
        }

        // header row
        for (int rating = 1; rating <= MediaItem.MAX_RATING; rating++) {
            cells[0][rating].setText(rating + " \u2605");
        }
        cells[0][COLS - 2].setText("Total");
        cells[0][COLS - 1].setText("Average");

        // first column is the type names
        for (MediaType type : MediaType.values()) {
            cells[type.ordinal() + 1][0].setText(type.toString());
        }

        // make the headers bold
        for (int i = 0; i < COLS; i++) {
            cells[0][i].setFont(cells[0][i].getFont().deriveFont(Font.BOLD));
        }
        for (int i = 0; i < ROWS; i++) {
            cells[i][0].setFont(cells[i][0].getFont().deriveFont(Font.BOLD));
        }
    }

    /**
     * Copies the numbers from the stats into the grid.
     *
     * @param stats stats that were already computed
     */
    public void refresh(LibraryStats stats) {
        for (MediaType type : MediaType.values()) {
            // row 0 is the header
            int row = type.ordinal() + 1;
            for (int rating = 1; rating <= MediaItem.MAX_RATING; rating++) {
                cells[row][rating].setText("" + stats.getCount(type, rating));
            }
            cells[row][COLS - 2].setText("" + stats.getTotal(type));
            cells[row][COLS - 1].setText(String.format("%.1f", stats.getAverageRating(type)));
        }
    }
}
