 package ui;

import model.*;
import service.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class CashierDashboard extends JFrame {

    private final Cashier cashier;
    private final BookService bookService;
    private final CategoryService categoryService;

    // Layout
    private CardLayout cardLayout;
    private JPanel mainContent;

    // Dashboard labels
    private JLabel lblTotalBooks;
    private JLabel lblLowStock;

    // View Books
    private DefaultTableModel viewModel;
    private JTable viewTable;

    // Search
    private DefaultTableModel searchModel;
    private JTable searchTable;

    // Search filters (advanced)
    private JTextField tfKeyword;     // general keyword (id/title/author/category)
    private JTextField tfTitle;
    private JTextField tfAuthor;
    private JTextField tfMinPrice;
    private JTextField tfMaxPrice;
    private JTextField tfMinStock;
    private JTextField tfMaxStock;

    private JComboBox<String> categoryFilter;
    private JComboBox<String> statusFilter; // All / IN STOCK / OUT OF STOCK
    private JComboBox<String> sortBy;

    // Selected book (for popup)
    private Book selectedBook;

    // Theme
    private final Color SIDEBAR_BG = new Color(16, 22, 35);
    private final Color SIDEBAR_CARD = new Color(22, 30, 48);
    private final Color SIDEBAR_HOVER = new Color(28, 38, 60);

    private final Color MAIN_BG = new Color(245, 246, 248);
    private final Color CARD_BG = Color.WHITE;

    private final Color TEXT = new Color(25, 25, 25);
    private final Color MUTED = new Color(90, 90, 90);

    private final Color PRIMARY = new Color(22, 118, 242);
    private final Color DANGER  = new Color(220, 38, 38);

    // Top-right logout
    private JButton topLogoutBtn;

    // Sidebar collapse
    private boolean sidebarCollapsed = false;
    private JPanel sidebar;
    private JPanel sidebarMenu;
    private JButton btnToggle;

    // Sidebar buttons (active state)
    private SideNavButton navDashboard;
    private SideNavButton navView;
    private SideNavButton navSearch;

    public CashierDashboard(Cashier cashier) {
        this.cashier = cashier;
        this.bookService = new BookService();
        this.categoryService = new CategoryService();

        applyLookAndFeel();
        buildUI();
        loadAll();
        setVisible(true);
    }

    private void applyLookAndFeel() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        UIManager.put("Button.background", null);
        UIManager.put("Button.foreground", null);
        UIManager.put("Button.font", null);

        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.foreground", new Color(35, 35, 35));
        UIManager.put("ComboBox.background", Color.WHITE);
        UIManager.put("ComboBox.foreground", new Color(35, 35, 35));
    }

    // ========================= UI =========================
    private void buildUI() {
        setTitle("Cashier Dashboard - City Bookshop");
        setSize(1150, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(new BorderLayout());

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(MAIN_BG);
        setContentPane(root);

        // ========================= SIDEBAR =========================
        sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(SIDEBAR_BG);
        sidebar.setPreferredSize(new Dimension(260, 720));
        sidebar.setBorder(new EmptyBorder(16, 12, 16, 12));

        JPanel sidebarTop = new JPanel(new BorderLayout());
        sidebarTop.setOpaque(false);

        JPanel brandRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brandRow.setOpaque(false);

        JLabel logo = new JLabel("CB");
        logo.setOpaque(true);
        logo.setBackground(PRIMARY);
        logo.setForeground(Color.WHITE);
        logo.setHorizontalAlignment(SwingConstants.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        logo.setPreferredSize(new Dimension(34, 34));

        JPanel brandText = new JPanel();
        brandText.setOpaque(false);
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));

        JLabel brand = new JLabel("City Bookshop");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel role = new JLabel("Cashier Panel");
        role.setForeground(new Color(170, 185, 210));
        role.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        brandText.add(brand);
        brandText.add(Box.createRigidArea(new Dimension(0, 2)));
        brandText.add(role);

        brandRow.add(logo);
        brandRow.add(brandText);

        btnToggle = new JButton("⟨⟨");
        btnToggle.setUI(new BasicButtonUI());
        btnToggle.setFocusPainted(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setContentAreaFilled(false);
        btnToggle.setForeground(new Color(210, 220, 240));
        btnToggle.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnToggle.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnToggle.setToolTipText("Collapse sidebar");
        btnToggle.addActionListener(e -> toggleSidebar());

        sidebarTop.add(brandRow, BorderLayout.WEST);
        sidebarTop.add(btnToggle, BorderLayout.EAST);
        sidebar.add(sidebarTop, BorderLayout.NORTH);

        sidebarMenu = new JPanel();
        sidebarMenu.setOpaque(false);
        sidebarMenu.setLayout(new BoxLayout(sidebarMenu, BoxLayout.Y_AXIS));
        sidebarMenu.setBorder(new EmptyBorder(14, 0, 0, 0));

        navDashboard = new SideNavButton("Dashboard", "🏠");
        navView      = new SideNavButton("View Books", "📚");
        navSearch    = new SideNavButton("Search Books", "🔎");

        sidebarMenu.add(navDashboard);
        sidebarMenu.add(Box.createRigidArea(new Dimension(0, 6)));
        sidebarMenu.add(navView);
        sidebarMenu.add(Box.createRigidArea(new Dimension(0, 6)));
        sidebarMenu.add(navSearch);

        JPanel sidebarCenterWrap = new JPanel(new BorderLayout());
        sidebarCenterWrap.setOpaque(false);
        sidebarCenterWrap.add(sidebarMenu, BorderLayout.NORTH);
        sidebar.add(sidebarCenterWrap, BorderLayout.CENTER);

        // Bottom account card (NO logout)
        JPanel accountCard = new JPanel();
        accountCard.setBackground(SIDEBAR_CARD);
        accountCard.setBorder(new EmptyBorder(10, 12, 10, 12));
        accountCard.setLayout(new BoxLayout(accountCard, BoxLayout.Y_AXIS));

        JLabel accTitle = new JLabel("ACCOUNT");
        accTitle.setForeground(new Color(140, 155, 185));
        accTitle.setFont(new Font("Segoe UI", Font.BOLD, 11));

        JLabel userLine = new JLabel("Logged in: " + safeName());
        userLine.setForeground(new Color(220, 230, 245));
        userLine.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userLine.setBorder(new EmptyBorder(8, 0, 0, 0));

        accountCard.add(accTitle);
        accountCard.add(userLine);
        sidebar.add(accountCard, BorderLayout.SOUTH);

        // ========================= RIGHT MAIN =========================
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(MAIN_BG);
        right.setBorder(new EmptyBorder(16, 18, 18, 18));

        JPanel topbarRow = new JPanel(new BorderLayout());
        topbarRow.setOpaque(false);
        topbarRow.setBorder(new EmptyBorder(0, 0, 12, 0));

        JPanel topbarText = new JPanel();
        topbarText.setOpaque(false);
        topbarText.setLayout(new BoxLayout(topbarText, BoxLayout.Y_AXIS));

        JLabel h1 = new JLabel("Welcome Back!");
        h1.setFont(new Font("Segoe UI", Font.BOLD, 28));
        h1.setForeground(TEXT);

        JLabel h2 = new JLabel("Cashier • View & Search Inventory");
        h2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        h2.setForeground(MUTED);

        topbarText.add(h1);
        topbarText.add(Box.createRigidArea(new Dimension(0, 4)));
        topbarText.add(h2);

        topLogoutBtn = new JButton("Logout");
        topLogoutBtn.setUI(new BasicButtonUI());
        topLogoutBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        topLogoutBtn.setFocusPainted(false);
        topLogoutBtn.setBackground(DANGER);
        topLogoutBtn.setForeground(Color.WHITE);
        topLogoutBtn.setBorder(new EmptyBorder(10, 16, 10, 16));
        topLogoutBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        topLogoutBtn.setPreferredSize(new Dimension(110, 40));
        topLogoutBtn.addActionListener(e -> logout());

        JPanel logoutWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        logoutWrap.setOpaque(false);
        logoutWrap.add(topLogoutBtn);

        topbarRow.add(topbarText, BorderLayout.WEST);
        topbarRow.add(logoutWrap, BorderLayout.EAST);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setOpaque(false);

        mainContent.add(dashboardPanel(), "dashboard");
        mainContent.add(viewBooksPanel(), "view");
        mainContent.add(searchBooksPanel(), "search");

        right.add(topbarRow, BorderLayout.NORTH);
        right.add(mainContent, BorderLayout.CENTER);

        root.add(sidebar, BorderLayout.WEST);
        root.add(right, BorderLayout.CENTER);

        // Navigation actions
        navDashboard.onClick(() -> { setActive(navDashboard); refreshDashboardCounts(); show("dashboard"); });
        navView.onClick(() -> { setActive(navView); refreshViewBooks(); show("view"); });
        navSearch.onClick(() -> { setActive(navSearch); loadCategoryFilter(); refreshSearch(); show("search"); });

        setActive(navDashboard);
        show("dashboard");
    }

    private void show(String name) { cardLayout.show(mainContent, name); }

    private void setActive(SideNavButton btn) {
        navDashboard.setActive(false);
        navView.setActive(false);
        navSearch.setActive(false);
        btn.setActive(true);
    }

    private void toggleSidebar() {
        sidebarCollapsed = !sidebarCollapsed;

        sidebar.setPreferredSize(new Dimension(sidebarCollapsed ? 78 : 260, 720));
        btnToggle.setText(sidebarCollapsed ? "⟩⟩" : "⟨⟨");
        btnToggle.setToolTipText(sidebarCollapsed ? "Expand sidebar" : "Collapse sidebar");

        navDashboard.setCollapsed(sidebarCollapsed);
        navView.setCollapsed(sidebarCollapsed);
        navSearch.setCollapsed(sidebarCollapsed);

        revalidate();
        repaint();
    }

    private String safeName() {
        try {
            String u = cashier.getUsername();
            return (u == null || u.trim().isEmpty()) ? "Cashier" : u;
        } catch (Exception e) {
            return "Cashier";
        }
    }

    // ========================= DASHBOARD =========================
    private JPanel dashboardPanel() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setForeground(TEXT);
        card.add(title, BorderLayout.NORTH);

        JPanel stats = new JPanel(new GridLayout(1, 2, 24, 0));
        stats.setOpaque(false);
        stats.setBorder(new EmptyBorder(14, 0, 14, 0));

        stats.add(statBox("Total Books", lblTotalBooks = bigNumber("0")));
        stats.add(statBox("Low Stock (≤3)", lblLowStock = bigNumber("0")));

        card.add(stats, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        actions.setOpaque(false);
        actions.setBorder(new EmptyBorder(10, 0, 0, 0));

        JButton a1 = primaryBtn("View Books");
        JButton a2 = primaryBtn("Search Books");
        JButton a3 = ghostBtn("Refresh");

        a1.addActionListener(e -> { refreshViewBooks(); setActive(navView); show("view"); });
        a2.addActionListener(e -> { loadCategoryFilter(); refreshSearch(); setActive(navSearch); show("search"); });
        a3.addActionListener(e -> refreshDashboardCounts());

        actions.add(a1);
        actions.add(a2);
        actions.add(a3);

        card.add(actions, BorderLayout.SOUTH);

        wrap.add(card, BorderLayout.NORTH);
        return wrap;
    }

    private JLabel bigNumber(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 34));
        l.setForeground(TEXT);
        return l;
    }

    private JPanel statBox(String label, JLabel num) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        JLabel l = new JLabel(label);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        l.setForeground(MUTED);

        p.add(l);
        p.add(Box.createRigidArea(new Dimension(0, 8)));
        p.add(num);
        return p;
    }

    // ========================= VIEW BOOKS =========================
    private JPanel viewBooksPanel() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("View Books");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(0, 4, 10, 0));

        viewModel = new DefaultTableModel(
                new Object[]{"ID","Name","Category","Price","Qty","Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        viewTable = new JTable(viewModel);
        styleTable(viewTable);
        viewTable.getColumnModel().getColumn(5).setCellRenderer(statusRenderer());
        viewTable.setDefaultRenderer(Object.class, new LowStockCellRenderer());

        JScrollPane sp = new JScrollPane(viewTable);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createLineBorder(new Color(230,230,230)));

        JButton refreshBtn = primaryBtn("Refresh");
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        bottom.setOpaque(false);
        bottom.setBorder(new EmptyBorder(10, 0, 0, 0));
        bottom.add(refreshBtn);
        refreshBtn.addActionListener(e -> refreshViewBooks());

        // double click -> popup details
        viewTable.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    updateSelectedBookFromViewRow();
                    showDetailsPopup(selectedBook);
                }
            }
        });

        card.add(heading, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);

        wrap.add(card, BorderLayout.CENTER);
        SwingUtilities.invokeLater(this::refreshViewBooks);
        return wrap;
    }

    private void updateSelectedBookFromViewRow() {
        int row = (viewTable == null) ? -1 : viewTable.getSelectedRow();
        if (row == -1) return;
        String id = String.valueOf(viewModel.getValueAt(row, 0));
        selectedBook = findBookByIdLocal(id);
    }

    private void refreshViewBooks() {
        if (viewModel == null) return;
        viewModel.setRowCount(0);

        List<Book> all = bookService.getAllBooks();
        for (Book b : all) {
            String status = b.isInStock() ? "IN STOCK" : "OUT OF STOCK";
            viewModel.addRow(new Object[]{
                    b.getBookId(),
                    b.getTitle(),
                    b.getCategory(),
                    String.format("$%.2f", b.getPrice()),
                    b.getStockQuantity(),
                    status
            });
        }
    }

    // ========================= SEARCH (ADVANCED) =========================
    private JPanel searchBooksPanel() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Search Books (Advanced)");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(0, 4, 12, 0));

        // ---- Filters panel (2 rows) ----
        JPanel filters = new JPanel(new GridBagLayout());
        filters.setOpaque(false);
        filters.setBorder(new EmptyBorder(0, 4, 10, 4));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.anchor = GridBagConstraints.WEST;

        // Row 1: Keyword, Category, Status, Sort
        gc.gridy = 0;

        JLabel kwLbl = label("Keyword:");
        gc.gridx = 0; gc.weightx = 0;
        filters.add(kwLbl, gc);

        tfKeyword = field(220);
        tfKeyword.setToolTipText("Search in ID / Title / Author / Category / Price");
        gc.gridx = 1; gc.weightx = 1;
        filters.add(tfKeyword, gc);

        JLabel catLbl = label("Category:");
        gc.gridx = 2; gc.weightx = 0;
        filters.add(catLbl, gc);

        categoryFilter = new JComboBox<>();
        premiumCombo(categoryFilter);
        categoryFilter.setPreferredSize(new Dimension(190, 40));
        gc.gridx = 3; gc.weightx = 0;
        filters.add(categoryFilter, gc);

        JLabel stLbl = label("Status:");
        gc.gridx = 4; gc.weightx = 0;
        filters.add(stLbl, gc);

        statusFilter = new JComboBox<>(new String[]{"All", "IN STOCK", "OUT OF STOCK"});
        premiumCombo(statusFilter);
        statusFilter.setPreferredSize(new Dimension(140, 40));
        gc.gridx = 5; gc.weightx = 0;
        filters.add(statusFilter, gc);

        JLabel sortLbl = label("Sort:");
        gc.gridx = 6; gc.weightx = 0;
        filters.add(sortLbl, gc);

        sortBy = new JComboBox<>(new String[]{
                "Default",
                "Price: Low → High",
                "Price: High → Low",
                "Stock: Low → High",
                "Stock: High → Low",
                "Title: A → Z",
                "Title: Z → A"
        });
        premiumCombo(sortBy);
        sortBy.setPreferredSize(new Dimension(170, 40));
        gc.gridx = 7; gc.weightx = 0;
        filters.add(sortBy, gc);

        // Row 2: Title, Author, Min/Max Price, Min/Max Stock + Buttons
        gc.gridy = 1;

        JLabel tLbl = label("Title:");
        gc.gridx = 0; gc.weightx = 0;
        filters.add(tLbl, gc);

        tfTitle = field(180);
        tfTitle.setToolTipText("Filter by title contains...");
        gc.gridx = 1; gc.weightx = 1;
        filters.add(tfTitle, gc);

        JLabel aLbl = label("Author:");
        gc.gridx = 2; gc.weightx = 0;
        filters.add(aLbl, gc);

        tfAuthor = field(160);
        tfAuthor.setToolTipText("Filter by author contains...");
        gc.gridx = 3; gc.weightx = 1;
        filters.add(tfAuthor, gc);

        JLabel pLbl = label("Price:");
        gc.gridx = 4; gc.weightx = 0;
        filters.add(pLbl, gc);

        JPanel priceBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        priceBox.setOpaque(false);
        tfMinPrice = smallField("Min", 70);
        tfMaxPrice = smallField("Max", 70);
        priceBox.add(tfMinPrice);
        priceBox.add(tfMaxPrice);
        gc.gridx = 5; gc.weightx = 0;
        filters.add(priceBox, gc);

        JLabel qLbl = label("Stock:");
        gc.gridx = 6; gc.weightx = 0;
        filters.add(qLbl, gc);

        JPanel stockBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        stockBox.setOpaque(false);
        tfMinStock = smallField("Min", 70);
        tfMaxStock = smallField("Max", 70);
        stockBox.add(tfMinStock);
        stockBox.add(tfMaxStock);
        gc.gridx = 7; gc.weightx = 0;
        filters.add(stockBox, gc);

        // Buttons row (right aligned under filters)
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setOpaque(false);
        btnRow.setBorder(new EmptyBorder(0, 4, 8, 4));

        JButton clear = ghostBtn("Clear Filters");
        JButton showAll = ghostBtn("Show All");
        JButton openDetails = primaryBtn("Open Details");

        btnRow.add(clear);
        btnRow.add(showAll);
        btnRow.add(openDetails);

        // ---- Table ----
        searchModel = new DefaultTableModel(
                new Object[]{"ID","Title","Author","Category","Price","Stock","Status"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        searchTable = new JTable(searchModel);
        styleTable(searchTable);
        searchTable.getColumnModel().getColumn(6).setCellRenderer(statusRenderer());
        searchTable.setDefaultRenderer(Object.class, new LowStockCellRenderer());

        JScrollPane sp = new JScrollPane(searchTable);
        sp.getViewport().setBackground(Color.WHITE);
        sp.setBorder(BorderFactory.createLineBorder(new Color(230,230,230)));

        // ---- Events: live refresh on any filter change ----
        DocumentListener live = new DocumentListener() {
            private void u() { refreshSearch(); }
            @Override public void insertUpdate(DocumentEvent e) { u(); }
            @Override public void removeUpdate(DocumentEvent e) { u(); }
            @Override public void changedUpdate(DocumentEvent e) { u(); }
        };

        tfKeyword.getDocument().addDocumentListener(live);
        tfTitle.getDocument().addDocumentListener(live);
        tfAuthor.getDocument().addDocumentListener(live);
        tfMinPrice.getDocument().addDocumentListener(live);
        tfMaxPrice.getDocument().addDocumentListener(live);
        tfMinStock.getDocument().addDocumentListener(live);
        tfMaxStock.getDocument().addDocumentListener(live);

        categoryFilter.addActionListener(e -> refreshSearch());
        statusFilter.addActionListener(e -> refreshSearch());
        sortBy.addActionListener(e -> refreshSearch());

        clear.addActionListener(e -> {
            tfKeyword.setText("");
            tfTitle.setText("");
            tfAuthor.setText("");
            tfMinPrice.setText("");
            tfMaxPrice.setText("");
            tfMinStock.setText("");
            tfMaxStock.setText("");
            if (statusFilter != null) statusFilter.setSelectedIndex(0);
            if (sortBy != null) sortBy.setSelectedIndex(0);
            if (categoryFilter != null && categoryFilter.getItemCount() > 0) categoryFilter.setSelectedIndex(0);
            refreshSearch();
        });

        showAll.addActionListener(e -> {
            // Keep controls same style, but reset and show all
            clear.doClick();
        });

        searchTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) updateSelectedBookFromSearchRow();
        });

        // double click -> popup
        searchTable.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    updateSelectedBookFromSearchRow();
                    showDetailsPopup(selectedBook);
                }
            }
        });

        openDetails.addActionListener(e -> {
            updateSelectedBookFromSearchRow();
            showDetailsPopup(selectedBook);
        });

        JPanel body = new JPanel(new BorderLayout());
        body.setOpaque(false);
        body.add(filters, BorderLayout.NORTH);
        body.add(btnRow, BorderLayout.CENTER); // small button row under filters
        body.add(sp, BorderLayout.SOUTH);

        // Make table take remaining space
        JPanel centerWrap = new JPanel(new BorderLayout());
        centerWrap.setOpaque(false);
        centerWrap.add(filters, BorderLayout.NORTH);
        centerWrap.add(btnRow, BorderLayout.CENTER);
        centerWrap.add(sp, BorderLayout.SOUTH);

        // Better: use BorderLayout with table center
        JPanel allWrap = new JPanel(new BorderLayout());
        allWrap.setOpaque(false);
        allWrap.add(filters, BorderLayout.NORTH);
        allWrap.add(btnRow, BorderLayout.CENTER);
        allWrap.add(sp, BorderLayout.SOUTH);

        // Actually: put buttons inside NORTH with filters, and table in CENTER
        JPanel northWrap = new JPanel(new BorderLayout());
        northWrap.setOpaque(false);
        northWrap.add(filters, BorderLayout.CENTER);
        northWrap.add(btnRow, BorderLayout.SOUTH);

        card.add(heading, BorderLayout.NORTH);
        card.add(northWrap, BorderLayout.CENTER);
        card.add(sp, BorderLayout.SOUTH);

        // Fix layout: card CENTER should contain table too
        JPanel content = new JPanel(new BorderLayout(0, 10));
        content.setOpaque(false);
        content.add(northWrap, BorderLayout.NORTH);
        content.add(sp, BorderLayout.CENTER);

        card.removeAll();
        card.add(heading, BorderLayout.NORTH);
        card.add(content, BorderLayout.CENTER);

        wrap.add(card, BorderLayout.CENTER);

        SwingUtilities.invokeLater(() -> {
            loadCategoryFilter();
            refreshSearch();
        });

        return wrap;
    }

    private JLabel label(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(TEXT);
        return l;
    }

    private JTextField field(int width) {
        JTextField f = new JTextField();
        f.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        f.setPreferredSize(new Dimension(width, 40));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,210)),
                new EmptyBorder(9, 10, 9, 10)
        ));
        f.setBackground(Color.WHITE);
        f.setForeground(new Color(35, 35, 35));
        f.setCaretColor(new Color(35, 35, 35));
        return f;
    }

    private JTextField smallField(String placeholder, int width) {
        JTextField f = new JTextField();
        f.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        f.setPreferredSize(new Dimension(width, 38));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,210)),
                new EmptyBorder(8, 10, 8, 10)
        ));
        f.setBackground(Color.WHITE);
        f.setForeground(new Color(35, 35, 35));
        f.setCaretColor(new Color(35, 35, 35));
        f.setToolTipText(placeholder);
        return f;
    }

    private void updateSelectedBookFromSearchRow() {
        int row = (searchTable == null) ? -1 : searchTable.getSelectedRow();
        if (row == -1) {
            selectedBook = null;
            return;
        }
        String id = String.valueOf(searchModel.getValueAt(row, 0));
        selectedBook = findBookByIdLocal(id);
    }

    private void loadCategoryFilter() {
        if (categoryFilter == null) return;

        try {
            String selected = (categoryFilter.getSelectedItem() == null) ? "All Categories"
                    : String.valueOf(categoryFilter.getSelectedItem());

            categoryFilter.removeAllItems();
            categoryFilter.addItem("All Categories");

            for (Category c : categoryService.getAllCategories()) {
                String name = (c.getCategoryName() == null) ? "" : c.getCategoryName().trim();
                if (!name.isEmpty()) categoryFilter.addItem(name);
            }

            categoryFilter.setSelectedItem(selected);
            if (categoryFilter.getSelectedIndex() == -1) categoryFilter.setSelectedIndex(0);

        } catch (Exception ex) {
            categoryFilter.removeAllItems();
            categoryFilter.addItem("All Categories");
        }
    }

    private void refreshSearch() {
        if (searchModel == null) return;
        searchModel.setRowCount(0);

        String keyword = safeLower(tfKeyword == null ? "" : tfKeyword.getText());
        String titleK  = safeLower(tfTitle == null ? "" : tfTitle.getText());
        String authorK = safeLower(tfAuthor == null ? "" : tfAuthor.getText());

        String selectedCat = (categoryFilter == null || categoryFilter.getSelectedItem() == null)
                ? "All Categories"
                : String.valueOf(categoryFilter.getSelectedItem());

        String st = (statusFilter == null || statusFilter.getSelectedItem() == null)
                ? "All"
                : String.valueOf(statusFilter.getSelectedItem());

        double minP = parseDoubleOr(tfMinPrice, Double.NEGATIVE_INFINITY);
        double maxP = parseDoubleOr(tfMaxPrice, Double.POSITIVE_INFINITY);
        int minS = parseIntOr(tfMinStock, Integer.MIN_VALUE);
        int maxS = parseIntOr(tfMaxStock, Integer.MAX_VALUE);

        List<Book> all = bookService.getAllBooks();

        // We will collect matching rows first (for sorting)
        java.util.ArrayList<Book> matches = new java.util.ArrayList<>();

        for (Book b : all) {
            String id = safeLower(b.getBookId());
            String t  = safeLower(b.getTitle());
            String a  = safeLower(b.getAuthor());
            String c  = safeLower(String.valueOf(b.getCategory()));
            String p  = safeLower(String.valueOf(b.getPrice()));

            boolean matchKeyword = keyword.isEmpty()
                    || id.contains(keyword)
                    || t.contains(keyword)
                    || a.contains(keyword)
                    || c.contains(keyword)
                    || p.contains(keyword);

            boolean matchTitle = titleK.isEmpty() || t.contains(titleK);
            boolean matchAuthor = authorK.isEmpty() || a.contains(authorK);

            boolean matchCat = "All Categories".equalsIgnoreCase(selectedCat)
                    || String.valueOf(b.getCategory()).equalsIgnoreCase(selectedCat);

            boolean matchStatus = "All".equalsIgnoreCase(st)
                    || ("IN STOCK".equalsIgnoreCase(st) && b.isInStock())
                    || ("OUT OF STOCK".equalsIgnoreCase(st) && !b.isInStock());

            boolean matchPrice = b.getPrice() >= minP && b.getPrice() <= maxP;
            boolean matchStock = b.getStockQuantity() >= minS && b.getStockQuantity() <= maxS;

            if (matchKeyword && matchTitle && matchAuthor && matchCat && matchStatus && matchPrice && matchStock) {
                matches.add(b);
            }
        }

        // Sorting
        String sort = (sortBy == null || sortBy.getSelectedItem() == null) ? "Default" : String.valueOf(sortBy.getSelectedItem());
        matches.sort((b1, b2) -> {
            switch (sort) {
                case "Price: Low → High":
                    return Double.compare(b1.getPrice(), b2.getPrice());
                case "Price: High → Low":
                    return Double.compare(b2.getPrice(), b1.getPrice());
                case "Stock: Low → High":
                    return Integer.compare(b1.getStockQuantity(), b2.getStockQuantity());
                case "Stock: High → Low":
                    return Integer.compare(b2.getStockQuantity(), b1.getStockQuantity());
                case "Title: A → Z":
                    return safeLower(b1.getTitle()).compareTo(safeLower(b2.getTitle()));
                case "Title: Z → A":
                    return safeLower(b2.getTitle()).compareTo(safeLower(b1.getTitle()));
                default:
                    return 0;
            }
        });

        // Fill table
        for (Book b : matches) {
            String status = b.isInStock() ? "IN STOCK" : "OUT OF STOCK";
            searchModel.addRow(new Object[]{
                    b.getBookId(),
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    String.format("$%.2f", b.getPrice()),
                    b.getStockQuantity(),
                    status
            });
        }
    }

    private String safeLower(String s) { return (s == null) ? "" : s.trim().toLowerCase(); }

    private double parseDoubleOr(JTextField tf, double fallback) {
        if (tf == null) return fallback;
        String s = tf.getText() == null ? "" : tf.getText().trim();
        if (s.isEmpty()) return fallback;
        try { return Double.parseDouble(s); }
        catch (Exception ignored) { return fallback; }
    }

    private int parseIntOr(JTextField tf, int fallback) {
        if (tf == null) return fallback;
        String s = tf.getText() == null ? "" : tf.getText().trim();
        if (s.isEmpty()) return fallback;
        try { return Integer.parseInt(s); }
        catch (Exception ignored) { return fallback; }
    }

    private Book findBookByIdLocal(String id) {
        if (id == null) return null;
        for (Book b : bookService.getAllBooks()) {
            if (b.getBookId() != null && b.getBookId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    // ========================= POPUP DETAILS =========================
    private void showDetailsPopup(Book b) {
        if (b == null) {
            JOptionPane.showMessageDialog(this,
                    "Please select a book first.\n\nTip: Table row select pannitu 'Open Details' click pannunga.",
                    "No Book Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        JDialog d = new JDialog(this, "Book Details", true);
        d.setSize(520, 420);
        d.setResizable(false);
        d.setLocationRelativeTo(this);
        d.setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(PRIMARY);
        top.setBorder(new EmptyBorder(14, 16, 14, 16));

        JLabel title = new JLabel("📘  " + safeStr(b.getTitle()));
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JLabel sub = new JLabel("ID: " + safeStr(b.getBookId()) + "   •   Category: " + safeStr(b.getCategory()));
        sub.setForeground(new Color(230, 240, 255));
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JPanel tWrap = new JPanel();
        tWrap.setOpaque(false);
        tWrap.setLayout(new BoxLayout(tWrap, BoxLayout.Y_AXIS));
        tWrap.add(title);
        tWrap.add(Box.createRigidArea(new Dimension(0, 4)));
        tWrap.add(sub);

        top.add(tWrap, BorderLayout.WEST);

        JPanel body = new JPanel();
        body.setBackground(Color.WHITE);
        body.setBorder(new EmptyBorder(16, 16, 16, 16));
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));

        body.add(infoRow("Author", safeStr(b.getAuthor())));
        body.add(infoRow("Price", String.format("$%.2f", b.getPrice())));
        body.add(infoRow("Stock", String.valueOf(b.getStockQuantity())));

        String status = b.isInStock() ? "IN STOCK" : "OUT OF STOCK";
        JLabel badge = new JLabel(status, SwingConstants.CENTER);
        badge.setOpaque(true);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 12));
        badge.setBorder(new EmptyBorder(8, 12, 8, 12));
        badge.setAlignmentX(Component.LEFT_ALIGNMENT);

        if (b.isInStock()) {
            badge.setBackground(new Color(220, 245, 220));
            badge.setForeground(new Color(20, 120, 20));
        } else {
            badge.setBackground(new Color(255, 220, 220));
            badge.setForeground(new Color(160, 20, 20));
        }

        body.add(Box.createRigidArea(new Dimension(0, 10)));
        body.add(new JLabel("Status"));
        body.add(Box.createRigidArea(new Dimension(0, 6)));
        body.add(badge);

        if (b.getStockQuantity() == 0 || b.getStockQuantity() <= 3) {
            JLabel warn = new JLabel(b.getStockQuantity() == 0
                    ? "⚠️ Stock empty. Refill needed!"
                    : "⚠️ Low stock. (≤ 3)");
            warn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            warn.setForeground(new Color(160, 90, 0));
            warn.setBorder(new EmptyBorder(10, 0, 0, 0));
            warn.setAlignmentX(Component.LEFT_ALIGNMENT);
            body.add(warn);
        }

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottom.setBackground(Color.WHITE);

        JButton close = ghostBtn("Close");
        close.addActionListener(e -> d.dispose());

        bottom.add(close);

        d.add(top, BorderLayout.NORTH);
        d.add(body, BorderLayout.CENTER);
        d.add(bottom, BorderLayout.SOUTH);
        d.setVisible(true);
    }

    private JPanel infoRow(String k, String v) {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setBorder(new EmptyBorder(6, 0, 6, 0));
        JLabel left = new JLabel(k);
        left.setFont(new Font("Segoe UI", Font.BOLD, 12));
        left.setForeground(new Color(55, 55, 55));
        JLabel right = new JLabel(v);
        right.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        right.setForeground(new Color(55, 55, 55));
        row.add(left, BorderLayout.WEST);
        row.add(right, BorderLayout.EAST);
        return row;
    }

    private String safeStr(Object o) {
        return (o == null) ? "-" : String.valueOf(o);
    }

    // ========================= LOAD / COUNTS =========================
    private void loadAll() { refreshDashboardCounts(); }

    private void refreshDashboardCounts() {
        int totalBooks = bookService.getAllBooks().size();
        int lowStock = 0;

        for (Book b : bookService.getAllBooks()) {
            if (b.getStockQuantity() <= 3) lowStock++;
        }

        if (lblTotalBooks != null) lblTotalBooks.setText(String.valueOf(totalBooks));
        if (lblLowStock != null) lblLowStock.setText(String.valueOf(lowStock));
    }

    // ========================= TABLE RENDERERS =========================
    private DefaultTableCellRenderer statusRenderer() {
        return new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                          boolean hasFocus, int row, int column) {
                JLabel c = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                c.setHorizontalAlignment(SwingConstants.CENTER);
                c.setFont(new Font("Segoe UI", Font.BOLD, 12));
                c.setOpaque(true);

                String s = String.valueOf(value).toUpperCase();

                if (isSelected) {
                    c.setBackground(table.getSelectionBackground());
                    c.setForeground(table.getSelectionForeground());
                    return c;
                }

                if (s.contains("OUT")) {
                    c.setBackground(new Color(255, 220, 220));
                    c.setForeground(new Color(160, 20, 20));
                } else {
                    c.setBackground(new Color(220, 245, 220));
                    c.setForeground(new Color(20, 120, 20));
                }
                return c;
            }
        };
    }

    private class LowStockCellRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                      boolean isSelected, boolean hasFocus,
                                                      int row, int column) {
            JLabel c = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            int stock = 0;
            // Works for both view table and search table (Stock column index 5)
            try { stock = Integer.parseInt(String.valueOf(table.getValueAt(row, 5))); }
            catch (Exception ignored) {}

            if (isSelected) {
                c.setBackground(table.getSelectionBackground());
                c.setForeground(table.getSelectionForeground());
                return c;
            }

            c.setBackground(Color.WHITE);
            c.setForeground(new Color(45, 45, 45));

            if (stock == 0) c.setBackground(new Color(255, 242, 242));
            else if (stock <= 3) c.setBackground(new Color(255, 250, 235));

            return c;
        }
    }

    private void styleTable(JTable t) {
        t.setRowHeight(28);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JTableHeader header = t.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 36));
        header.setReorderingAllowed(false);

        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus,
                                                           int row, int column) {
                JLabel lbl = new JLabel(value == null ? "" : String.valueOf(value));
                lbl.setOpaque(true);
                lbl.setBackground(PRIMARY);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createLineBorder(PRIMARY.darker()));
                return lbl;
            }
        });

        t.setGridColor(new Color(225, 225, 225));
        t.setSelectionBackground(new Color(220, 235, 255));
        t.setSelectionForeground(TEXT);

        t.setBackground(Color.WHITE);
        t.setForeground(TEXT);
        t.setFillsViewportHeight(true);
        t.setOpaque(true);
    }

    // ========================= UI HELPERS =========================
    private void premiumCombo(JComboBox<String> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setForeground(new Color(35, 35, 35));
        combo.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210), 1));
    }

    private JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(CARD_BG);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                new EmptyBorder(12, 12, 12, 12)
        ));
        return p;
    }

    private JButton primaryBtn(String text) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setBorder(new EmptyBorder(10, 16, 10, 16));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton ghostBtn(String text) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(TEXT);
        b.setBorder(new EmptyBorder(10, 14, 10, 14));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginWindow();
        }
    }

    // ========================= SIDEBAR BUTTON =========================
    private class SideNavButton extends JPanel {
        private final JLabel icon;
        private final JLabel text;
        private final JPanel leftBar;
        private Runnable onClick;
        private boolean active = false;

        SideNavButton(String label, String emojiIcon) {
            setOpaque(true);
            setBackground(SIDEBAR_BG);
            setLayout(new BorderLayout());
            setBorder(new EmptyBorder(8, 10, 8, 10));
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            leftBar = new JPanel();
            leftBar.setPreferredSize(new Dimension(4, 1));
            leftBar.setBackground(SIDEBAR_BG);
            add(leftBar, BorderLayout.WEST);

            JPanel inner = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
            inner.setOpaque(false);

            icon = new JLabel(emojiIcon);
            icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
            icon.setForeground(new Color(220, 230, 245));
            icon.setPreferredSize(new Dimension(24, 24));

            text = new JLabel(label);
            text.setFont(new Font("Segoe UI", Font.BOLD, 13));
            text.setForeground(new Color(220, 230, 245));

            inner.add(icon);
            inner.add(text);

            add(inner, BorderLayout.CENTER);

            setToolTipText(label);

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) {
                    if (!active) setBackground(SIDEBAR_HOVER);
                }
                @Override public void mouseExited(MouseEvent e) {
                    if (!active) setBackground(SIDEBAR_BG);
                }
                @Override public void mouseClicked(MouseEvent e) {
                    if (onClick != null) onClick.run();
                }
            });
        }

        void onClick(Runnable r) { this.onClick = r; }

        void setActive(boolean a) {
            this.active = a;
            if (a) {
                setBackground(new Color(24, 34, 56));
                leftBar.setBackground(PRIMARY);
            } else {
                setBackground(SIDEBAR_BG);
                leftBar.setBackground(SIDEBAR_BG);
            }
            repaint();
        }

        void setCollapsed(boolean c) {
            text.setVisible(!c);
            revalidate();
            repaint();
        }
    }
}