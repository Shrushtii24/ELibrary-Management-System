import javax.swing.*;

/**
 * Main.java
 * Entry point for the E-Library Management System.
 *
 * How to compile and run:
 *   1. Make sure all .java files are in the same folder.
 *   2. Open a terminal in that folder.
 *   3. Compile:  javac *.java
 *   4. Run:      java Main
 *
 * Requirements: Java 17 or higher.
 */
public class Main {

    public static void main(String[] args) {
        // Use the system look and feel as a base, then apply our dark theme on top
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default if unavailable
        }

        // Apply global UI defaults for dark theme consistency
        UIManager.put("OptionPane.background",         AppTheme.BG_PANEL);
        UIManager.put("Panel.background",              AppTheme.BG_PANEL);
        UIManager.put("OptionPane.messageForeground",  AppTheme.TEXT_PRIMARY);
        UIManager.put("Button.background",             AppTheme.BG_PANEL);
        UIManager.put("Button.foreground",             AppTheme.TEXT_PRIMARY);
        UIManager.put("ComboBox.background",           AppTheme.INPUT_BG);
        UIManager.put("ComboBox.foreground",           AppTheme.TEXT_PRIMARY);
        UIManager.put("Spinner.background",            AppTheme.INPUT_BG);
        UIManager.put("TextField.background",          AppTheme.INPUT_BG);
        UIManager.put("TextField.foreground",          AppTheme.TEXT_PRIMARY);
        UIManager.put("TextField.caretForeground",     AppTheme.ACCENT);
        UIManager.put("TextArea.background",           AppTheme.INPUT_BG);
        UIManager.put("TextArea.foreground",           AppTheme.TEXT_PRIMARY);
        UIManager.put("ScrollPane.background",         AppTheme.BG_PANEL);
        UIManager.put("Viewport.background",          java.awt.Color.WHITE);

        // Launch on the Event Dispatch Thread (EDT) — important for Swing safety
        SwingUtilities.invokeLater(() -> {
            Library library = new Library();    // loads or creates data
            new MainWindow(library);            // shows the main window
        });
    }
}
