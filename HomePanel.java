import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * HomePanel.java — Colorful dashboard, no emojis
 */
public class HomePanel extends JPanel {

    private Library library;

    public HomePanel(Library library) {
        this.library = library;
        setOpaque(false);
        build();
    }

    private void build() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(AppTheme.PAD, AppTheme.PAD, AppTheme.PAD, AppTheme.PAD));

        JPanel inner = new JPanel();
        inner.setOpaque(false);
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.add(buildBanner());
        inner.add(Box.createVerticalStrut(18));
        inner.add(buildStats());
        inner.add(Box.createVerticalStrut(18));
        inner.add(buildCards());

        add(inner, BorderLayout.NORTH);
    }

    private JPanel buildBanner() {
        JPanel banner = new JPanel(new BorderLayout()) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(
    0, 0,          new Color(22, 33, 77),
    getWidth(), 0, new Color(15, 20, 55)
);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                // decorative circles
                g2.setColor(new Color(255,255,255,15));
                g2.fillOval(getWidth()-150, -50, 200, 200);
                g2.setColor(new Color(255,255,255,8));
                g2.fillOval(getWidth()-80, getHeight()-60, 130, 130);
                g2.dispose();
            }
        };
        banner.setOpaque(false);
        banner.setBorder(new EmptyBorder(26, 28, 26, 28));
        banner.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Welcome to E-Library");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Manage your collection  —  add, search, borrow and return books with ease.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(255,255,255,200));

        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM d yyyy"));
        JLabel dateLbl = new JLabel("[ " + today + " ]");
        dateLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        dateLbl.setForeground(new Color(255,255,255,150));

        left.add(title);
        left.add(Box.createVerticalStrut(6));
        left.add(sub);
        left.add(Box.createVerticalStrut(8));
        left.add(dateLbl);

        banner.add(left, BorderLayout.CENTER);
        return banner;
    }

    private JPanel buildStats() {
        JPanel row = new JPanel(new GridLayout(1, 3, 16, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));

        row.add(makeStatCard("Total Books",  String.valueOf(library.getTotalBooks()),    AppTheme.ACCENT,        "BOOKS", new Color(238,240,255)));
        row.add(makeStatCard("Available",    String.valueOf(library.getAvailableCount()),AppTheme.ACCENT_GREEN,  "AVAIL", new Color(236,253,245)));
        row.add(makeStatCard("Borrowed",     String.valueOf(library.getBorrowedCount()), AppTheme.ACCENT_RED,    "BORRD", new Color(255,241,242)));
        return row;
    }

    private JPanel makeStatCard(String label, String value, Color accent, String tag, Color bgTint) {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0,0,0,8));
                g2.fillRoundRect(2,3,getWidth()-2,getHeight()-2,14,14);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0,0,getWidth()-2,getHeight()-3,14,14);
                g2.setColor(AppTheme.BORDER);
                g2.drawRoundRect(0,0,getWidth()-3,getHeight()-4,14,14);
                // Top color bar
                g2.setColor(accent);
                g2.fillRoundRect(0,0,getWidth()-2,6,3,3);
                // Tag bg
                g2.setColor(bgTint);
                g2.fillRoundRect(getWidth()-60,10,50,20,10,10);
                g2.setColor(accent);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 9));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(tag, getWidth()-60+(50-fm.stringWidth(tag))/2, 10+14);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BorderLayout(0,4));
        card.setBorder(new EmptyBorder(18, 18, 14, 18));

        JLabel lbl = new JLabel(label);
        lbl.setFont(AppTheme.FONT_SMALL);
        lbl.setForeground(AppTheme.TEXT_SECONDARY);

        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 36));
        val.setForeground(accent);

        card.add(lbl, BorderLayout.NORTH);
        card.add(val, BorderLayout.CENTER);
        return card;
    }

    private JPanel buildCards() {
        JPanel row = new JPanel(new GridLayout(1, 2, 16, 0));
        row.setOpaque(false);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 270));

        // Tips card
        JPanel tips = makeCard();
        tips.setLayout(new BorderLayout(0, 10));

        JLabel tTitle = new JLabel("Quick Guide");
        tTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        tTitle.setForeground(AppTheme.TEXT_PRIMARY);
        tTitle.setBorder(new EmptyBorder(0,0,6,0));

        String[] tipTexts = {
            "-> Go to View Books to browse all books",
            "-> Select a book and click Borrow to check it out",
            "-> Borrowed section shows days left and fine",
            "-> Search finds books by title or author instantly",
            "-> All data is saved automatically on each action"
        };
        JPanel tipList = new JPanel();
        tipList.setOpaque(false);
        tipList.setLayout(new BoxLayout(tipList, BoxLayout.Y_AXIS));
        Color[] tipColors = {AppTheme.ACCENT, AppTheme.ACCENT_GREEN, AppTheme.ACCENT_RED, AppTheme.ACCENT_ORANGE, AppTheme.ACCENT_TEAL};
        for (int i = 0; i < tipTexts.length; i++) {
            JLabel l = new JLabel(tipTexts[i]);
            l.setFont(AppTheme.FONT_BODY);
            l.setForeground(tipColors[i % tipColors.length]);
            l.setBorder(new EmptyBorder(3,0,3,0));
            tipList.add(l);
        }

        tips.add(tTitle,   BorderLayout.NORTH);
        tips.add(tipList,  BorderLayout.CENTER);

        // Categories card
        JPanel cats = makeCard();
        cats.setLayout(new BorderLayout(0, 10));

        JLabel cTitle = new JLabel("Book Categories");
        cTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cTitle.setForeground(AppTheme.TEXT_PRIMARY);
        cTitle.setBorder(new EmptyBorder(0,0,6,0));

        JPanel catGrid = new JPanel(new GridLayout(3, 3, 8, 8));
        catGrid.setOpaque(false);

        String[] catNames = {"Fiction","Non-Fiction","Academic","Technology","Science","History","Self-Help","Biography","Other"};
        Color[] catColors = {
            new Color(99,102,241), new Color(6,182,212), new Color(16,185,129),
            new Color(245,158,11), new Color(239,68,68), new Color(139,92,246),
            new Color(236,72,153), new Color(20,184,166), new Color(100,116,139)
        };
        for (int i = 0; i < catNames.length; i++) {
            Color c = catColors[i];
            JPanel badge = new JPanel() {
                @Override protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(new Color(c.getRed(),c.getGreen(),c.getBlue(),25));
                    g2.fillRoundRect(0,0,getWidth(),getHeight(),getHeight(),getHeight());
                    g2.setColor(new Color(c.getRed(),c.getGreen(),c.getBlue(),120));
                    g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,getHeight(),getHeight());
                    g2.dispose();
                    super.paintComponent(g);
                }
            };
            badge.setOpaque(false);
            badge.setLayout(new BorderLayout());
            JLabel bl = new JLabel(catNames[i], SwingConstants.CENTER);
            bl.setFont(new Font("Segoe UI", Font.BOLD, 11));
            bl.setForeground(c.darker());
            badge.add(bl);
            catGrid.add(badge);
        }

        cats.add(cTitle,   BorderLayout.NORTH);
        cats.add(catGrid,  BorderLayout.CENTER);

        row.add(tips);
        row.add(cats);
        return row;
    }

    private JPanel makeCard() {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0,0,0,8));
                g2.fillRoundRect(2,3,getWidth()-2,getHeight()-2,14,14);
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(0,0,getWidth()-2,getHeight()-3,14,14);
                g2.setColor(AppTheme.BORDER);
                g2.drawRoundRect(0,0,getWidth()-3,getHeight()-4,14,14);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setBorder(new EmptyBorder(18,18,18,18));
        return card;
    }

    public void refresh() {
        removeAll();
        build();
        revalidate();
        repaint();
    }
}
