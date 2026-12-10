package mediashelf;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Starts the program. Run this one to open the window.
 *
 * @author Aero Larson
 * @version Week 5
 */
public class MediaShelfApp {

    /**
     * Not used, this class just has main.
     */
    private MediaShelfApp() {
    }

    /**
     * Opens the main window.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        // use the normal Windows look instead of the plain Java one
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException
                | IllegalAccessException | UnsupportedLookAndFeelException e) {
            // the default look is fine too
        }

        // Swing stuff is supposed to start on the event thread
        SwingUtilities.invokeLater(() -> new MediaShelfFrame().setVisible(true));
    }
}
