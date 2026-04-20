import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

/**
 * UIComponents.java — Colorful light theme, no emojis
 */
public class UIComponents {

    public static JButton createButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text) {
            boolean hovered = false;
            { addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){hovered=true; repaint();}
                public void mouseExited (MouseEvent e){hovered=false;repaint();}
            });}
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hovered ? bg.darker() : bg);
                g2.fillRoundRect(0,0,getWidth(),getHeight(),8,8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(AppTheme.FONT_BOLD);
        btn.setForeground(fg);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9,20,9,20));
        return btn;
    }

    public static JButton createAccentButton(String text) {
        JButton btn = new JButton(text) {
            boolean hovered = false;
            { addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){hovered=true; repaint();}
                public void mouseExited (MouseEvent e){hovered=false;repaint();}
            });}
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2=(Graphics2D)g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0,0,
                    hovered ? new Color(118,120,255) : AppTheme.ACCENT,
                    getWidth(),0, AppTheme.ACCENT_PURPLE);
                g2.setPaint(gp);
                g2.fillRoundRect(0,0,getWidth(),getHeight(),8,8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(AppTheme.FONT_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9,20,9,20));
        return btn;
    }

    public static JButton createDangerButton(String text) { return createButton(text, AppTheme.ACCENT_RED,   Color.WHITE); }
    public static JButton createSuccessButton(String text){ return createButton(text, AppTheme.ACCENT_GREEN, Color.WHITE); }
    public static JButton createAmberButton(String text)  { return createButton(text, AppTheme.ACCENT_ORANGE,Color.WHITE); }

    public static JButton createGhostButton(String text) {
        JButton btn = new JButton(text) {
            boolean hov=false;
            {addMouseListener(new MouseAdapter(){
                public void mouseEntered(MouseEvent e){hov=true; repaint();}
                public void mouseExited (MouseEvent e){hov=false;repaint();}
            });}
            @Override protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
                if(hov){g2.setColor(new Color(99,102,241,12));g2.fillRoundRect(0,0,getWidth(),getHeight(),8,8);}
                g2.setColor(AppTheme.BORDER);
                g2.drawRoundRect(0,0,getWidth()-1,getHeight()-1,8,8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(AppTheme.FONT_BOLD);
        btn.setForeground(AppTheme.ACCENT);
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8,18,8,18));
        return btn;
    }

    public static JTextField createTextField(String placeholder) {
        JTextField tf = new JTextField();
        tf.setFont(AppTheme.FONT_BODY);
        tf.setForeground(AppTheme.TEXT_PRIMARY);
        tf.setBackground(AppTheme.INPUT_BG);
        tf.setCaretColor(AppTheme.ACCENT);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(AppTheme.BORDER,1,true),
            new EmptyBorder(8,12,8,12)));
        tf.addFocusListener(new FocusAdapter(){
            public void focusGained(FocusEvent e){
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(AppTheme.ACCENT,2,true),
                    new EmptyBorder(7,11,7,11)));
            }
            public void focusLost(FocusEvent e){
                tf.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(AppTheme.BORDER,1,true),
                    new EmptyBorder(8,12,8,12)));
            }
        });
        return tf;
    }

    public static JTextArea createTextArea(int rows, int cols) {
        JTextArea ta = new JTextArea(rows,cols);
        ta.setFont(AppTheme.FONT_BODY);
        ta.setForeground(AppTheme.TEXT_PRIMARY);
        ta.setBackground(AppTheme.INPUT_BG);
        ta.setCaretColor(AppTheme.ACCENT);
        ta.setLineWrap(true);
        ta.setWrapStyleWord(true);
        ta.setBorder(new EmptyBorder(8,12,8,12));
        return ta;
    }

    public static JComboBox<String> createComboBox(String[] items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setFont(AppTheme.FONT_BODY);
        cb.setForeground(AppTheme.TEXT_PRIMARY);
        cb.setBackground(Color.WHITE);
        cb.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER,1));
        cb.setRenderer(new DefaultListCellRenderer(){
            @Override public Component getListCellRendererComponent(JList<?> list,Object val,int idx,boolean sel,boolean focus){
                super.getListCellRendererComponent(list,val,idx,sel,focus);
                setBackground(sel ? new Color(238,240,255) : Color.WHITE);
                setForeground(sel ? AppTheme.ACCENT : AppTheme.TEXT_PRIMARY);
                setBorder(new EmptyBorder(6,12,6,12));
                return this;
            }
        });
        return cb;
    }

    public static JPanel createCard() {
        JPanel card = new JPanel(){
            @Override protected void paintComponent(Graphics g){
                Graphics2D g2=(Graphics2D)g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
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
        card.setBorder(new EmptyBorder(AppTheme.PAD,AppTheme.PAD,AppTheme.PAD,AppTheme.PAD));
        return card;
    }

    public static JLabel createSectionLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(AppTheme.FONT_TITLE);
        lbl.setForeground(AppTheme.TEXT_PRIMARY);
        lbl.setBorder(new EmptyBorder(0,0,4,0));
        return lbl;
    }

    public static void styleTable(JTable table) {
        table.setFont(AppTheme.FONT_BODY);
        table.setForeground(AppTheme.TEXT_PRIMARY);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(AppTheme.TABLE_SELECT);
        table.setSelectionForeground(AppTheme.TABLE_SELECT_FG);
        table.setRowHeight(38);
        table.setShowGrid(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(new Color(240,242,248));
        table.setIntercellSpacing(new Dimension(0,0));
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setForeground(Color.WHITE);
        header.setBackground(AppTheme.TABLE_HEADER);
        header.setPreferredSize(new Dimension(0,44));
        header.setBorder(BorderFactory.createEmptyBorder());

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){
            @Override public Component getTableCellRendererComponent(
                    JTable tbl,Object val,boolean sel,boolean focus,int row,int col){
                super.getTableCellRendererComponent(tbl,val,sel,focus,row,col);
                if(sel){ setBackground(AppTheme.TABLE_SELECT); setForeground(AppTheme.TABLE_SELECT_FG); }
                else   { setBackground(row%2==0?Color.WHITE:AppTheme.TABLE_ROW_EVEN); setForeground(AppTheme.TEXT_PRIMARY); }
                setBorder(new EmptyBorder(0,14,0,14));
                setFont(AppTheme.FONT_BODY);
                if(val!=null&&val.toString().equals("Available")){ setForeground(AppTheme.ACCENT_GREEN); setFont(AppTheme.FONT_BOLD); }
                else if(val!=null&&val.toString().equals("Borrowed")){ setForeground(AppTheme.ACCENT_RED); setFont(AppTheme.FONT_BOLD); }
                return this;
            }
        });
    }

    public static JScrollPane createScrollPane(Component view) {
        JScrollPane sp = new JScrollPane(view);
        sp.setBorder(BorderFactory.createLineBorder(AppTheme.BORDER,1));
        sp.getViewport().setBackground(Color.WHITE);
        return sp;
    }

    public static JPanel formRow(String label, JComponent field) {
        JPanel row = new JPanel(new BorderLayout(12,0));
        row.setOpaque(false);
        JLabel lbl = new JLabel(label);
        lbl.setFont(AppTheme.FONT_BOLD);
        lbl.setForeground(AppTheme.TEXT_SECONDARY);
        lbl.setPreferredSize(new Dimension(120,36));
        row.add(lbl,   BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        return row;
    }

    public static JSeparator createDivider(){
        JSeparator s=new JSeparator();
        s.setForeground(AppTheme.BORDER);
        return s;
    }

    private UIComponents(){}
}
