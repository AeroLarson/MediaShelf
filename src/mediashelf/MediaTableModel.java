package mediashelf;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

/**
 * Tells the JTable what to show in each row and column.
 * MediaTableModel is-an AbstractTableModel.
 *
 * @author Aero Larson
 * @version Week 5
 */
public class MediaTableModel extends AbstractTableModel {

    /** Eclipse wants this for Serializable classes. */
    private static final long serialVersionUID = 1L;

    /** Column headers. */
    private static final String[] COLUMN_NAMES = {
        "Type", "Title", "Year", "Creator", "Details", "Rating", "Status"
    };

    /** The items showing right now. Has-many MediaItems. */
    private ArrayList<MediaItem> rows;

    /**
     * Starts with no rows.
     */
    public MediaTableModel() {
        rows = new ArrayList<MediaItem>();
    }

    /**
     * Changes what the table shows.
     *
     * @param items the items to show
     */
    public void setRows(List<MediaItem> items) {
        rows = new ArrayList<MediaItem>(items);
        fireTableDataChanged();
    }

    /**
     * Gets the item in a row, for removing it later.
     *
     * @param row the row number
     * @return the item in that row
     */
    public MediaItem getItemAt(int row) {
        return rows.get(row);
    }

    /**
     * Gets how many rows there are.
     *
     * @return number of rows
     */
    @Override
    public int getRowCount() {
        return rows.size();
    }

    /**
     * Gets how many columns there are.
     *
     * @return number of columns
     */
    @Override
    public int getColumnCount() {
        return COLUMN_NAMES.length;
    }

    /**
     * Gets a column header.
     *
     * @param col the column number
     * @return the header text
     */
    @Override
    public String getColumnName(int col) {
        return COLUMN_NAMES[col];
    }

    /**
     * Gets what goes in one cell.
     *
     * @param row the row number
     * @param col the column number
     * @return the value for that cell
     */
    @Override
    public Object getValueAt(int row, int col) {
        MediaItem item = rows.get(row);
        switch (col) {
            case 0:
                return item.getType();
            case 1:
                return item.getTitle();
            case 2:
                return item.getYear();
            case 3:
                return item.getCreator();
            case 4:
                return item.getSummary();
            case 5:
                return stars(item.getRating());
            default:
                return item.getStatus();
        }
    }

    /**
     * Turns a rating into stars, like 4 filled and 1 empty for a 4.
     *
     * @param rating 1 to 5
     * @return the stars as text
     */
    private static String stars(int rating) {
        String result = "";
        for (int i = 1; i <= MediaItem.MAX_RATING; i++) {
            // filled star or empty star
            if (i <= rating) {
                result += "\u2605";
            } else {
                result += "\u2606";
            }
        }
        return result;
    }
}
