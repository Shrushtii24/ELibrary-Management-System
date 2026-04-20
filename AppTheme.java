import java.awt.*;

/**
 * AppTheme.java — Vibrant Colorful Theme (no emoji, uses text symbols)
 */
public class AppTheme {

    // Core Palette
    public static final Color BG_MAIN       = new Color(244, 246, 251);
    public static final Color BG_SIDEBAR    = new Color( 22,  33,  77); // deep navy sidebar
    public static final Color BG_PANEL      = new Color(255, 255, 255);
    public static final Color INPUT_BG      = new Color(248, 249, 254);

    // Accent Colors
    public static final Color ACCENT        = new Color( 99, 102, 241); // violet
    public static final Color ACCENT_HOVER  = new Color(118, 120, 255);
    public static final Color ACCENT_GREEN  = new Color( 16, 185, 129); // emerald
    public static final Color ACCENT_RED    = new Color(239,  68,  68); // red
    public static final Color ACCENT_ORANGE = new Color(245, 158,  11); // amber
    public static final Color ACCENT_TEAL   = new Color(  6, 182, 212); // cyan
    public static final Color ACCENT_PINK   = new Color(236,  72, 153); // pink
    public static final Color ACCENT_PURPLE = new Color(139,  92, 246); // purple

    // Sidebar Colors
    public static final Color SIDEBAR_TEXT     = new Color(200, 210, 240);
    public static final Color SIDEBAR_TEXT_DIM = new Color(120, 140, 185);
    public static final Color NAV_SELECTED_BG  = new Color(255, 255, 255, 22);
    public static final Color NAV_SELECTED_FG  = Color.WHITE;
    public static final Color NAV_HOVER_BG     = new Color(255, 255, 255, 14);
    public static final Color NAV_DEFAULT_FG   = new Color(160, 180, 220);

    // Text
    public static final Color TEXT_PRIMARY   = new Color( 15,  23,  42);
    public static final Color TEXT_SECONDARY = new Color( 71,  85, 105);
    public static final Color TEXT_MUTED     = new Color(148, 163, 184);

    // Borders
    public static final Color BORDER       = new Color(226, 232, 240);
    public static final Color BORDER_FOCUS = new Color( 99, 102, 241);

    // Table
    public static final Color TABLE_HEADER    = new Color( 22,  33,  77);
    public static final Color TABLE_ROW_ODD   = new Color(255, 255, 255);
    public static final Color TABLE_ROW_EVEN  = new Color(248, 250, 255);
    public static final Color TABLE_SELECT    = new Color(224, 231, 255);
    public static final Color TABLE_SELECT_FG = new Color( 55,  48, 163);

    // Fonts
    public static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD,  20);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD,  13);
    public static final Font FONT_BODY   = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BOLD   = new Font("Segoe UI", Font.BOLD,  13);

    // Layout
    public static final int SIDEBAR_W     = 215;
    public static final int CORNER_RADIUS = 12;
    public static final int PAD           = 20;

    private AppTheme() {}
}
