package pl.edu.pwr.student.dmarchut.jp.gui;

public enum ThemeColor {
    BG_WINDOW("#0f172a"),
    BG_SURFACE("#1e293b"),
    BG_TERMINAL("#0b1120"),
    BORDER_DEFAULT("#334155"),
    TEXT_PRIMARY("#e2e8f0"),
    TEXT_MUTED("#94a3b8"),
    ACCENT_PRIMARY("#38bdf8"),
    ACCENT_FOCUS("#38bdf822"),

    BTN_START("#166534", "#f0fdf4", "#22c55e"),
    BTN_STOP("#991b1b", "#fef2f2", "#ef4444"),

    BELT_EMPTY("#0f172a", "#475569", "#334155"),
    BELT_DISH("#172554", "#93c5fd", "#3b82f6"),

    CUSTOMER_EMPTY("#1e293b", "#64748b", "#334155"),
    CUSTOMER_WAITING("#422006", "#fde047", "#ca8a04"),
    CUSTOMER_EATING("#052e16", "#86efac", "#16a34a"),

    CHEF_IDLE("#2e1065", "#d8b4fe", "#9333ea"),
    CHEF_PREPARING("#451508", "#fdba74", "#ea580c"),
    CHEF_WAITING("#450a0a", "#fca5a5", "#dc2626");

    private final String bg;
    private final String fg;
    private final String border;

    ThemeColor(String hex) {
        this(hex, hex, hex);
    }

    ThemeColor(String bg, String fg, String border) {
        this.bg = bg;
        this.fg = fg;
        this.border = border;
    }

    public String hex() { return bg; }
    public String bg() { return bg; }
    public String fg() { return fg; }
    public String border() { return border; }
}
