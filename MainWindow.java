import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * MainWindow.java — Colorful theme, no emoji, uses Unicode arrows/bullets
 */
public class MainWindow extends JFrame {

    private Library library;

    private HomePanel          homePanel;
    private AddBookPanel       addBookPanel;
    private ViewBooksPanel     viewBooksPanel;
    private SearchPanel        searchPanel;
    private BorrowedBooksPanel borrowedPanel;

    private JPanel    contentArea;
    private CardLayout cardLayout;
    private JButton[] navButtons;

    // Nav: label | accent color
    private static final String[][] NAV = {
        {"  Home",          ""},
        {"  Add Book",      ""},
        {"  View Books",    ""},
        {"  Search",        ""},
        {"  Borrowed",      ""}
    };
    private static final String[]   NAV_ICONS   = {"H","A","V","S","B"};
    private static final Color[]    NAV_COLORS  = {
        new Color( 99,102,241),  // violet
        new Color( 16,185,129),  // emerald
        new Color(  6,182,212),  // cyan
        new Color(245,158, 11),  // amber
        new Color(236, 72,153)   // pink
    };
    private static final String[] CARD_KEYS = {"HOME","ADD","VIEW","SEARCH","BORROWED"};

    public MainWindow(Library library) {
        this.library = library;
        setTitle("E-Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 730);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        setContentPane(buildRoot());
        setVisible(true);
    }

    private JPanel buildRoot() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(AppTheme.BG_MAIN);
        root.add(buildSidebar(),      BorderLayout.WEST);
        root.add(buildContentArea(),  BorderLayout.CENTER);
        return root;
    }

    // ── Sidebar ───────────────────────────────────────────────
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                // Gradient background
                GradientPaint gp = new GradientPaint(
                    0, 0, new Color(22, 33, 77),
                    0, getHeight(), new Color(15, 20, 55)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
                // Decorative top circle
                g2.setColor(new Color(99, 102, 241, 40));
                g2.fillOval(-30, -30, 160, 160);
                g2.dispose();
            }
        };
        sidebar.setOpaque(false);
        sidebar.setPreferredSize(new Dimension(AppTheme.SIDEBAR_W, 0));

        // Logo
        JPanel logoPanel = new JPanel(new BorderLayout(10, 0));
        logoPanel.setOpaque(false);
        logoPanel.setBorder(new EmptyBorder(24, 18, 16, 18));

        // Icon box
        JPanel iconBox = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, AppTheme.ACCENT, getWidth(), getHeight(), AppTheme.ACCENT_PURPLE);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        iconBox.setOpaque(false);
        iconBox.setPreferredSize(new Dimension(40, 40));
        iconBox.setLayout(new BorderLayout());
        JLabel iconLbl = new JLabel("EL", SwingConstants.CENTER);
        iconLbl.setFont(new Font("Segoe UI", Font.BOLD, 14));
        iconLbl.setForeground(Color.WHITE);
        iconBox.add(iconLbl);

        JPanel textPanel = new JPanel();
        textPanel.setOpaque(false);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        JLabel appName = new JLabel("E-Library");
        appName.setFont(new Font("Segoe UI", Font.BOLD, 15));
        appName.setForeground(Color.WHITE);
        JLabel appSub = new JLabel("Management System");
        appSub.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        appSub.setForeground(AppTheme.SIDEBAR_TEXT_DIM);
        textPanel.add(appName);
        textPanel.add(appSub);

        logoPanel.add(iconBox,   BorderLayout.WEST);
        logoPanel.add(textPanel, BorderLayout.CENTER);

        // Divider
        JPanel divPanel = new JPanel(new BorderLayout());
        divPanel.setOpaque(false);
        divPanel.setBorder(new EmptyBorder(0, 14, 8, 14));
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(255, 255, 255, 30));
        divPanel.add(sep);

        JPanel topSection = new JPanel(new BorderLayout());
        topSection.setOpaque(false);
        topSection.add(logoPanel, BorderLayout.NORTH);
        topSection.add(divPanel,  BorderLayout.SOUTH);
        sidebar.add(topSection, BorderLayout.NORTH);

        // Nav label
        JLabel navLabel = new JLabel("  NAVIGATION");
        navLabel.setFont(new Font("Segoe UI", Font.BOLD, 9));
        navLabel.setForeground(AppTheme.SIDEBAR_TEXT_DIM);
        navLabel.setBorder(new EmptyBorder(6, 20, 4, 0));

        JPanel nav = new JPanel();
        nav.setOpaque(false);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.add(navLabel);
        nav.add(Box.createVerticalStrut(4));

        navButtons = new JButton[NAV.length];
        for (int i = 0; i < NAV.length; i++) {
            final int idx = i;
            navButtons[i] = makeNavBtn(NAV_ICONS[i], NAV[i][0], NAV_COLORS[i]);
            navButtons[i].addActionListener(e -> selectPanel(idx));
            nav.add(navButtons[i]);
            nav.add(Box.createVerticalStrut(3));
        }
        sidebar.add(nav, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setBorder(new EmptyBorder(10, 18, 20, 18));
        JPanel savedBadge = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        savedBadge.setOpaque(false);
        JLabel dot = new JLabel("*");
        dot.setForeground(AppTheme.ACCENT_GREEN);
        dot.setFont(new Font("Segoe UI", Font.BOLD, 16));
        JLabel savedLbl = new JLabel("Auto-saved");
        savedLbl.setFont(AppTheme.FONT_SMALL);
        savedLbl.setForeground(AppTheme.SIDEBAR_TEXT_DIM);
        savedBadge.add(dot);
        savedBadge.add(savedLbl);
        footer.add(savedBadge);
        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    private JButton makeNavBtn(String icon, String label, Color color) {
        JButton btn = new JButton() {
            boolean hovered = false;
            boolean selected = false;
            { addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
                public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
            }); }
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                selected = getClientProperty("selected") == Boolean.TRUE;
                if (selected) {
                    g2.setColor(new Color(255,255,255, 18));
                    g2.fillRoundRect(10, 3, getWidth()-20, getHeight()-6, 10, 10);
                    // Left accent pill
                    g2.setColor(color);
                    g2.fillRoundRect(0, 8, 4, getHeight()-16, 4, 4);
                } else if (hovered) {
                    g2.setColor(new Color(255,255,255, 10));
                    g2.fillRoundRect(10, 3, getWidth()-20, getHeight()-6, 10, 10);
                }
                // Icon circle
                if (selected) {
                    g2.setColor(color);
                    g2.fillRoundRect(18, (getHeight()-28)/2, 28, 28, 8, 8);
                    g2.setColor(Color.WHITE);
                } else {
                    g2.setColor(new Color(color.getRed(),color.getGreen(),color.getBlue(), 60));
                    g2.fillRoundRect(18, (getHeight()-28)/2, 28, 28, 8, 8);
                    g2.setColor(color.brighter());
                }
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(icon, 18 + (28 - fm.stringWidth(icon))/2,
                    (getHeight()-28)/2 + 28/2 + fm.getAscent()/2 - 1);
                // Label
                g2.setColor(selected ? Color.WHITE : AppTheme.NAV_DEFAULT_FG);
                g2.setFont(selected ? AppTheme.FONT_BOLD : AppTheme.FONT_BODY);
                g2.drawString(label.trim(), 54, getHeight()/2 + g2.getFontMetrics().getAscent()/2 - 1);
                g2.dispose();
            }
        };
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(AppTheme.SIDEBAR_W, 46));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        return btn;
    }

    // ── Content Area ─────────────────────────────────────────
    private JPanel buildContentArea() {
        cardLayout  = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(AppTheme.BG_MAIN);

        Runnable onChange = this::refreshAll;
        homePanel      = new HomePanel(library);
        addBookPanel   = new AddBookPanel(library, onChange);
        viewBooksPanel = new ViewBooksPanel(library, onChange);
        searchPanel    = new SearchPanel(library);
        borrowedPanel  = new BorrowedBooksPanel(library, onChange);

        contentArea.add(homePanel,      "HOME");
        contentArea.add(addBookPanel,   "ADD");
        contentArea.add(viewBooksPanel, "VIEW");
        contentArea.add(searchPanel,    "SEARCH");
        contentArea.add(borrowedPanel,  "BORROWED");

        selectPanel(0);
        return contentArea;
    }

    private void selectPanel(int idx) {
        cardLayout.show(contentArea, CARD_KEYS[idx]);
        for (int i = 0; i < navButtons.length; i++) {
            navButtons[i].putClientProperty("selected", i == idx);
            navButtons[i].repaint();
        }
        switch (idx) {
            case 0 -> homePanel.refresh();
            case 2 -> viewBooksPanel.refresh();
            case 3 -> searchPanel.refresh();
            case 4 -> borrowedPanel.refresh();
        }
    }

    private void refreshAll() {
        homePanel.refresh();
        viewBooksPanel.refresh();
        searchPanel.refresh();
        borrowedPanel.refresh();
    }
}
