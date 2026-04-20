import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

/**
 * ViewBooksPanel.java — Light Theme
 */
public class ViewBooksPanel extends JPanel {

    private Library library;
    private Runnable onDataChange;

    private DefaultTableModel tableModel;
    private JTable table;
    private JComboBox<String> categoryFilter;
    private JLabel countLabel;

    private static final String[] COLUMNS = {"Book ID","Title","Author","Category","Status"};
    private static final String[] CATEGORIES = {
        "All","Fiction","Non-Fiction","Academic","Technology",
        "Science","History","Self-Help","Biography","Other"
    };

    public ViewBooksPanel(Library library, Runnable onDataChange) {
        this.library      = library;
        this.onDataChange = onDataChange;
        setOpaque(false);
        setLayout(new BorderLayout(0, AppTheme.PAD));
        setBorder(new EmptyBorder(AppTheme.PAD, AppTheme.PAD, AppTheme.PAD, AppTheme.PAD));

        add(buildTopBar(),   BorderLayout.NORTH);
        add(buildTable(),    BorderLayout.CENTER);
        add(buildBottomBar(),BorderLayout.SOUTH);
        loadBooks("All");
    }

    private JPanel buildTopBar() {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setOpaque(false);

        JPanel left = new JPanel(new BorderLayout(0, 2));
        left.setOpaque(false);
        left.add(UIComponents.createSectionLabel("All Books"), BorderLayout.NORTH);
        countLabel = new JLabel();
        countLabel.setFont(AppTheme.FONT_SMALL);
        countLabel.setForeground(AppTheme.TEXT_MUTED);
        left.add(countLabel, BorderLayout.CENTER);
        panel.add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        right.setOpaque(false);
        JLabel lbl = new JLabel("Category:");
        lbl.setFont(AppTheme.FONT_BOLD);
        lbl.setForeground(AppTheme.TEXT_SECONDARY);
        categoryFilter = UIComponents.createComboBox(CATEGORIES);
        categoryFilter.setPreferredSize(new Dimension(160, 34));
        categoryFilter.addActionListener(e -> loadBooks((String) categoryFilter.getSelectedItem()));
        right.add(lbl);
        right.add(categoryFilter);
        panel.add(right, BorderLayout.EAST);
        return panel;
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

    private JPanel buildBottomBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panel.setOpaque(false);
        JButton borrowBtn = UIComponents.createAccentButton("Borrow Book");
        JButton detailBtn = UIComponents.createGhostButton("View Details");
        borrowBtn.addActionListener(e -> openBorrowDialog());
        detailBtn.addActionListener(e -> showDetail());
        panel.add(borrowBtn);
        panel.add(detailBtn);
        return panel;
    }

    public void refresh() {
        String cat = (String) categoryFilter.getSelectedItem();
        loadBooks(cat == null ? "All" : cat);
    }

    private void loadBooks(String category) {
        tableModel.setRowCount(0);
        List<Book> books = library.filterByCategory(category);
        for (Book b : books) {
            tableModel.addRow(new Object[]{
                b.getBookId(), b.getTitle(), b.getAuthor(),
                b.getCategory(), b.isAvailable() ? "Available" : "Borrowed"
            });
        }
        countLabel.setText(books.size() + " book(s) shown");
    }

    private void openBorrowDialog() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a book first.", "No Selection", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String bookId = (String) tableModel.getValueAt(row, 0);
        String status = (String) tableModel.getValueAt(row, 4);
        String title  = (String) tableModel.getValueAt(row, 1);

        if (status.equals("Borrowed")) {
            JOptionPane.showMessageDialog(this, "\"" + title + "\" is already borrowed.", "Unavailable", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JPanel dlg = new JPanel(new GridLayout(3, 2, 10, 12));
        dlg.setBackground(Color.WHITE);
        dlg.setBorder(new EmptyBorder(14, 14, 14, 14));

        JLabel bookLbl = styled("Book:"); JLabel bookVal = new JLabel(title); bookVal.setFont(AppTheme.FONT_BOLD); bookVal.setForeground(AppTheme.ACCENT);
        JLabel nameLbl = styled("Your Name:"); JTextField nameField = UIComponents.createTextField("Enter your name");
        JLabel daysLbl = styled("Borrow Days:"); JSpinner spinner = new JSpinner(new SpinnerNumberModel(7,1,60,1)); spinner.setFont(AppTheme.FONT_BODY);

        dlg.add(bookLbl); dlg.add(bookVal);
        dlg.add(nameLbl); dlg.add(nameField);
        dlg.add(daysLbl); dlg.add(spinner);

        int res = JOptionPane.showConfirmDialog(this, dlg, "Borrow Book",
            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res == JOptionPane.OK_OPTION) {
            String name = nameField.getText().trim();
            if (name.isEmpty()) { JOptionPane.showMessageDialog(this,"Please enter your name.","Required",JOptionPane.WARNING_MESSAGE); return; }
            int days = (int) spinner.getValue();
            if (library.borrowBook(bookId, name, days)) {
                JOptionPane.showMessageDialog(this,
                    "\"" + title + "\" borrowed for " + days + " days.\nReturn by: " + library.findById(bookId).getReturnDate(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                refresh();
                if (onDataChange != null) onDataChange.run();
            }
        }
    }

    private void showDetail() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        Book book = library.findById((String) tableModel.getValueAt(row, 0));
        if (book == null) return;
        String msg = String.format(
            "<html><body style='font-family:Segoe UI;font-size:12pt;width:320px'>" +
            "<b style='font-size:14pt'>%s</b><br><br>" +
            "<b>Author:</b> %s<br><b>Category:</b> %s<br>" +
            "<b>Status:</b> %s<br><br><b>Description:</b><br>%s</body></html>",
            book.getTitle(), book.getAuthor(), book.getCategory(),
            book.isAvailable() ? "✅ Available" : "🔴 Borrowed by " + book.getBorrowerName(),
            book.getDescription().isEmpty() ? "—" : book.getDescription()
        );
        JOptionPane.showMessageDialog(this, msg, "Book Details", JOptionPane.INFORMATION_MESSAGE);
    }

    private JLabel styled(String text) {
        JLabel l = new JLabel(text);
        l.setFont(AppTheme.FONT_BOLD);
        l.setForeground(AppTheme.TEXT_SECONDARY);
        return l;
    }
}
