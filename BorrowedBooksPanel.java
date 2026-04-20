import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

/**
 * BorrowedBooksPanel.java — Light Theme
 */
public class BorrowedBooksPanel extends JPanel {

    private Library library;
    private Runnable onDataChange;
    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel summaryLabel;

    private static final String[] COLUMNS =
        {"Book ID","Title","Borrower","Borrow Date","Return Date","Days Left","Fine (₹)"};

    public BorrowedBooksPanel(Library library, Runnable onDataChange) {
        this.library      = library;
        this.onDataChange = onDataChange;
        setOpaque(false);
        setLayout(new BorderLayout(0, AppTheme.PAD));
        setBorder(new EmptyBorder(AppTheme.PAD, AppTheme.PAD, AppTheme.PAD, AppTheme.PAD));
        add(buildHeader(),    BorderLayout.NORTH);
        add(buildTable(),     BorderLayout.CENTER);
        add(buildBottomBar(), BorderLayout.SOUTH);
        loadData();
    }

    private JPanel buildHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(false);
        JLabel title = UIComponents.createSectionLabel("Borrowed Books");
        JLabel sub = new JLabel("Track who has borrowed books and manage returns. Fine: ₹5/day overdue.");
        sub.setFont(AppTheme.FONT_BODY);
        sub.setForeground(AppTheme.TEXT_SECONDARY);
        sub.setBorder(new EmptyBorder(0,0,10,0));
        JPanel left = new JPanel(new BorderLayout(0,2)); left.setOpaque(false);
        left.add(title, BorderLayout.NORTH);
        left.add(sub,   BorderLayout.CENTER);
        p.add(left, BorderLayout.WEST);
        summaryLabel = new JLabel();
        summaryLabel.setFont(AppTheme.FONT_SMALL);
        summaryLabel.setForeground(AppTheme.TEXT_MUTED);
        p.add(summaryLabel, BorderLayout.EAST);
        return p;
    }

    private JScrollPane buildTable() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        UIComponents.styleTable(table);

        // Days Left column — colour-coded
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable tbl, Object val, boolean sel, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(tbl, val, sel, focus, row, col);
                setBackground(sel ? AppTheme.TABLE_SELECT
                    : (row % 2 == 0 ? Color.WHITE : AppTheme.TABLE_ROW_EVEN));
                if (val != null) {
                    try {
                        long d = Long.parseLong(val.toString());
                        if      (d < 0)  { setForeground(AppTheme.ACCENT_RED);    setFont(AppTheme.FONT_BOLD); setText("Overdue " + Math.abs(d) + "d"); }
                        else if (d <= 3) { setForeground(AppTheme.ACCENT_ORANGE); setFont(AppTheme.FONT_BOLD); setText(d + " days"); }
                        else             { setForeground(AppTheme.ACCENT_GREEN);  setFont(AppTheme.FONT_BODY); setText(d + " days"); }
                    } catch (NumberFormatException ex) { setForeground(AppTheme.TEXT_PRIMARY); }
                }
                if (sel) { setForeground(AppTheme.TABLE_SELECT_FG); }
                setBorder(new EmptyBorder(0,14,0,14));
                return this;
            }
        });

        // Fine column — red if > 0
        table.getColumnModel().getColumn(6).setCellRenderer(new DefaultTableCellRenderer() {
            @Override public Component getTableCellRendererComponent(
                    JTable tbl, Object val, boolean sel, boolean focus, int row, int col) {
                super.getTableCellRendererComponent(tbl, val, sel, focus, row, col);
                setBackground(sel ? AppTheme.TABLE_SELECT
                    : (row % 2 == 0 ? Color.WHITE : AppTheme.TABLE_ROW_EVEN));
                if (val != null && !val.toString().equals("0")) {
                    setForeground(AppTheme.ACCENT_RED);
                    setFont(AppTheme.FONT_BOLD);
                    setText("₹" + val);
                } else {
                    setForeground(AppTheme.ACCENT_GREEN);
                    setFont(AppTheme.FONT_BODY);
                    setText("No fine");
                }
                if (sel) setForeground(AppTheme.TABLE_SELECT_FG);
                setBorder(new EmptyBorder(0,14,0,14));
                return this;
            }
        });

        table.getColumnModel().getColumn(0).setPreferredWidth(70);
        table.getColumnModel().getColumn(1).setPreferredWidth(200);
        table.getColumnModel().getColumn(2).setPreferredWidth(130);
        table.getColumnModel().getColumn(3).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setPreferredWidth(110);
        table.getColumnModel().getColumn(5).setPreferredWidth(100);
        table.getColumnModel().getColumn(6).setPreferredWidth(90);

        return UIComponents.createScrollPane(table);
    }

    private JPanel buildBottomBar() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        p.setOpaque(false);
        JButton returnBtn  = UIComponents.createSuccessButton("Return Selected Book");
        JButton refreshBtn = UIComponents.createGhostButton("Refresh");
        returnBtn.addActionListener(e -> returnBook());
        refreshBtn.addActionListener(e -> loadData());
        p.add(returnBtn);
        p.add(refreshBtn);
        return p;
    }

    public void refresh() { loadData(); }

    private void loadData() {
        tableModel.setRowCount(0);
        List<Book> borrowed = library.getBorrowedBooks();
        for (Book b : borrowed) {
            tableModel.addRow(new Object[]{
                b.getBookId(), b.getTitle(), b.getBorrowerName(),
                b.getBorrowDate(), b.getReturnDate(),
                b.getRemainingDays(),
                b.calculateFine() > 0 ? String.format("%.0f", b.calculateFine()) : "0"
            });
        }
        summaryLabel.setText(borrowed.size() + " book(s) borrowed");
    }

    private void returnBook() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this,"Select a book to return.","No Selection",JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        String bookId = (String) tableModel.getValueAt(row, 0);
        String title  = (String) tableModel.getValueAt(row, 1);

        int confirm = JOptionPane.showConfirmDialog(this,
            "Return \"" + title + "\"?", "Confirm Return", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            double fine = library.returnBook(bookId);
            String msg = fine > 0
                ? "Book returned.\nOverdue fine: ₹" + String.format("%.0f", fine) + "\n   (₹5 per day overdue)"
                : "Book returned successfully!\n   No fine — returned on time.";
            JOptionPane.showMessageDialog(this, msg, "Book Returned", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            if (onDataChange != null) onDataChange.run();
        }
    }
}
