import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

/**
 * AddBookPanel.java — Light Theme
 */
public class AddBookPanel extends JPanel {

    private Library library;
    private Runnable onBookAdded;

    private JTextField idField, titleField, authorField;
    private JComboBox<String> categoryBox;
    private JTextArea descArea;
    private JLabel statusLabel;

    private static final String[] CATEGORIES = {
        "Fiction","Non-Fiction","Academic","Technology",
        "Science","History","Self-Help","Biography","Other"
    };

    public AddBookPanel(Library library, Runnable onBookAdded) {
        this.library      = library;
        this.onBookAdded  = onBookAdded;
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(AppTheme.PAD, AppTheme.PAD, AppTheme.PAD, AppTheme.PAD));
        add(buildContent(), BorderLayout.NORTH);
    }

    private JPanel buildContent() {
        JPanel outer = new JPanel(new BorderLayout(0, 16));
        outer.setOpaque(false);

        // ── Page Header ──
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = UIComponents.createSectionLabel("Add New Book");
        JLabel sub = new JLabel("Fill in the details to register a new book in the library.");
        sub.setFont(AppTheme.FONT_BODY);
        sub.setForeground(AppTheme.TEXT_SECONDARY);
        sub.setBorder(new EmptyBorder(0, 0, 14, 0));
        header.add(title, BorderLayout.NORTH);
        header.add(sub,   BorderLayout.CENTER);
        outer.add(header, BorderLayout.NORTH);

        // ── Form Card ──
        JPanel card = UIComponents.createCard();
        card.setLayout(new GridBagLayout());
        GridBagConstraints gbc = gbc();

        idField     = UIComponents.createTextField("e.g. B009");
        titleField  = UIComponents.createTextField("e.g. The Alchemist");
        authorField = UIComponents.createTextField("e.g. Paulo Coelho");
        categoryBox = UIComponents.createComboBox(CATEGORIES);
        descArea    = UIComponents.createTextArea(4, 20);

        JScrollPane descScroll = UIComponents.createScrollPane(descArea);
        descScroll.setPreferredSize(new Dimension(0, 90));

        gbc.gridy = 0; card.add(UIComponents.formRow("Book ID  *",    idField),     gbc);
        gbc.gridy = 1; card.add(UIComponents.formRow("Title  *",       titleField),  gbc);
        gbc.gridy = 2; card.add(UIComponents.formRow("Author  *",      authorField), gbc);
        gbc.gridy = 3; card.add(UIComponents.formRow("Category",       categoryBox), gbc);
        gbc.gridy = 4; card.add(UIComponents.formRow("Description",    descScroll),  gbc);

        // Buttons
        gbc.gridy = 5;
        gbc.insets = new Insets(20, 0, 4, 0);
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btnRow.setOpaque(false);

        JButton addBtn   = UIComponents.createAccentButton("  Add Book  ");
        JButton clearBtn = UIComponents.createGhostButton("Clear Form");
        addBtn.addActionListener(e -> addBook());
        clearBtn.addActionListener(e -> clearForm());
        btnRow.add(addBtn);
        btnRow.add(clearBtn);
        card.add(btnRow, gbc);

        // Status
        gbc.gridy = 6;
        gbc.insets = new Insets(4, 0, 0, 0);
        statusLabel = new JLabel(" ");
        statusLabel.setFont(AppTheme.FONT_BODY);
        card.add(statusLabel, gbc);

        outer.add(card, BorderLayout.CENTER);
        return outer;
    }

    private void addBook() {
        String id     = idField.getText().trim();
        String title  = titleField.getText().trim();
        String author = authorField.getText().trim();
        String cat    = (String) categoryBox.getSelectedItem();
        String desc   = descArea.getText().trim();

        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            setStatus("Book ID, Title and Author are required.", AppTheme.ACCENT_ORANGE);
            return;
        }
        Book book = new Book(id, title, author, cat, desc);
        if (library.addBook(book)) {
            setStatus("\"" + title + "\" added successfully!", AppTheme.ACCENT_GREEN);
            clearForm();
            if (onBookAdded != null) onBookAdded.run();
        } else {
            setStatus("Book ID \"" + id + "\" already exists.", AppTheme.ACCENT_RED);
        }
    }

    private void clearForm() {
        idField.setText(""); titleField.setText(""); authorField.setText("");
        categoryBox.setSelectedIndex(0); descArea.setText("");
        statusLabel.setText(" ");
    }

    private void setStatus(String msg, Color color) {
        statusLabel.setText(msg);
        statusLabel.setForeground(color);
    }

    private GridBagConstraints gbc() {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1.0; g.insets = new Insets(7, 0, 7, 0);
        return g;
    }
}
