import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import javax.swing.event.*;
import java.awt.*;
import java.util.List;

/**
 * SearchPanel.java — Light Theme
 */
public class SearchPanel extends JPanel {

    private Library library;
    private JTextField searchField;
    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel resultLabel;

    private static final String[] COLUMNS = {"Book ID","Title","Author","Category","Status"};

    public SearchPanel(Library library) {
        this.library = library;
        setOpaque(false);
        setLayout(new BorderLayout(0, AppTheme.PAD));
        setBorder(new EmptyBorder(AppTheme.PAD, AppTheme.PAD, AppTheme.PAD, AppTheme.PAD));
        add(buildTop(),   BorderLayout.NORTH);
        add(buildTable(), BorderLayout.CENTER);
        add(buildStatus(),BorderLayout.SOUTH);
        performSearch("");
    }

    private JPanel buildTop() {
        JPanel outer = new JPanel(new BorderLayout(0, 10));
        outer.setOpaque(false);

        JLabel title = UIComponents.createSectionLabel("Search Books");
        JLabel sub = new JLabel("Search by title or author — results update as you type.");
        sub.setFont(AppTheme.FONT_BODY);
        sub.setForeground(AppTheme.TEXT_SECONDARY);
        sub.setBorder(new EmptyBorder(0,0,10,0));

        JPanel header = new JPanel(new BorderLayout(0, 2));
        header.setOpaque(false);
        header.add(title, BorderLayout.NORTH);
        header.add(sub,   BorderLayout.CENTER);

        // Search box with icon look
        JPanel searchCard = UIComponents.createCard();
        searchCard.setLayout(new BorderLayout(10, 0));

        JLabel icon = new JLabel("🔍");
        icon.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        icon.setBorder(new EmptyBorder(0, 0, 0, 4));

        searchField = UIComponents.createTextField("Search by title or author...");
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        searchField.setBorder(new EmptyBorder(4, 0, 4, 0));
        searchField.setBackground(Color.WHITE);

        JButton clearBtn = UIComponents.createDangerButton("X");
        clearBtn.setBorder(new EmptyBorder(6, 12, 6, 12));
        clearBtn.addActionListener(e -> { searchField.setText(""); searchField.requestFocus(); });

        searchCard.add(icon,       BorderLayout.WEST);
        searchCard.add(searchField,BorderLayout.CENTER);
        searchCard.add(clearBtn,   BorderLayout.EAST);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { performSearch(searchField.getText().trim()); }
            public void removeUpdate(DocumentEvent e)  { performSearch(searchField.getText().trim()); }
            public void changedUpdate(DocumentEvent e) { performSearch(searchField.getText().trim()); }
        });

        outer.add(header,     BorderLayout.NORTH);
        outer.add(searchCard, BorderLayout.CENTER);
        return outer;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        UIComponents.styleTable(table);
        table.getColumnModel().getColumn(0).setPreferredWidth(80);
        table.getColumnModel().getColumn(1).setPreferredWidth(230);
        table.getColumnModel().getColumn(2).setPreferredWidth(160);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);
        table.getColumnModel().getColumn(4).setPreferredWidth(100);
        return UIComponents.createScrollPane(table);
    }

    private JPanel buildStatus() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        p.setOpaque(false);
        resultLabel = new JLabel();
        resultLabel.setFont(AppTheme.FONT_SMALL);
        resultLabel.setForeground(AppTheme.TEXT_MUTED);
        p.add(resultLabel);
        return p;
    }

    private void performSearch(String query) {
        tableModel.setRowCount(0);
        List<Book> results = query.isEmpty() ? library.getAllBooks() : library.search(query);
        for (Book b : results) {
            tableModel.addRow(new Object[]{
                b.getBookId(), b.getTitle(), b.getAuthor(),
                b.getCategory(), b.isAvailable() ? "Available" : "Borrowed"
            });
        }
        resultLabel.setText(query.isEmpty()
            ? "Showing all " + results.size() + " books"
            : results.size() + " result(s) for \"" + query + "\"");
    }

    public void refresh() { performSearch(searchField.getText().trim()); }
}
