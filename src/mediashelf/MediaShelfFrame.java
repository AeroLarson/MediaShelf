package mediashelf;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * The main window.
 * MediaShelfFrame is-a JFrame. It has-a Library, LibraryStats,
 * LibraryFileManager, MediaTableModel, MediaFormPanel, and StatsPanel.
 *
 * @author Aero Larson
 * @version Week 5
 */
public class MediaShelfFrame extends JFrame {

    /** Eclipse wants this for Serializable classes. */
    private static final long serialVersionUID = 1L;

    /** Loaded when the window opens, for now. */
    private static final String SAMPLE_FILE = "data/sample-shelf.txt";

    /** All the items. */
    private Library library;

    /** Rating counts for the grid. */
    private final LibraryStats stats;

    /** Saves and loads files. */
    private final LibraryFileManager fileManager;

    /** What the table shows. */
    private final MediaTableModel tableModel;

    /** The add form on the right. */
    private final MediaFormPanel formPanel;

    /** The ratings grid on the bottom. */
    private final StatsPanel statsPanel;

    /** The table in the middle. */
    private final JTable table;

    /** Search box in the toolbar. */
    private JTextField searchField;

    /**
     * Builds the window and loads the sample data.
     */
    public MediaShelfFrame() {
        super("Media Shelf");

        library = new Library();
        stats = new LibraryStats();
        fileManager = new LibraryFileManager();
        tableModel = new MediaTableModel();
        formPanel = new MediaFormPanel();
        statsPanel = new StatsPanel();

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);

        // toolbar on top, table in the middle, form on the right, stats on the bottom
        setLayout(new BorderLayout(5, 5));
        add(buildToolbar(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildFormSide(), BorderLayout.EAST);
        add(statsPanel, BorderLayout.SOUTH);

        loadSampleData();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 560);
        setLocationRelativeTo(null);
    }

    /**
     * Makes the row of buttons across the top.
     *
     * @return the toolbar panel
     */
    private JPanel buildToolbar() {
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchField = new JTextField(15);

        // TODO week 6: listeners for all of these
        toolbar.add(new JLabel("Search:"));
        toolbar.add(searchField);
        toolbar.add(new JButton("Search"));
        toolbar.add(new JButton("Show All"));
        toolbar.add(new JLabel("    Sort by:"));
        toolbar.add(new JButton("Title"));
        toolbar.add(new JButton("Rating"));
        toolbar.add(new JLabel("    "));
        toolbar.add(new JButton("Save..."));
        toolbar.add(new JButton("Load..."));
        return toolbar;
    }

    /**
     * Makes the right side: the form with the Add and Remove buttons under it.
     *
     * @return the panel for the right side
     */
    private JPanel buildFormSide() {
        JPanel side = new JPanel(new BorderLayout());
        side.setBorder(BorderFactory.createTitledBorder("Add an Item"));
        // NORTH so the form doesn't stretch to the whole height
        side.add(formPanel, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        // TODO week 6: listeners
        buttons.add(new JButton("Add Item"));
        buttons.add(new JButton("Remove Selected"));
        side.add(buttons, BorderLayout.CENTER);
        return side;
    }

    /**
     * Loads the sample file so there's something to look at.
     */
    private void loadSampleData() {
        try {
            library = fileManager.load(new File(SAMPLE_FILE));
        } catch (IOException | InvalidMediaException e) {
            // just start empty
            showError("Couldn't load sample data", e.getMessage());
        }
        refreshView();
    }

    /**
     * Updates the table and the ratings grid from the library.
     */
    private void refreshView() {
        tableModel.setRows(library.getItems());
        stats.compute(library);
        statsPanel.refresh(stats);
    }

    /**
     * Shows an error dialog.
     *
     * @param title   dialog title
     * @param message what went wrong
     */
    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }
}
