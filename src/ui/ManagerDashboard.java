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
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

public class ManagerDashboard extends JFrame {

    private final Manager manager;
    private final BookService bookService;
    private final CategoryService categoryService;
    private final UserService userService;

    // Layout
    private CardLayout cardLayout;
    private JPanel mainContent;

    // Dashboard summary labels
    private JLabel lblTotalBooks;
    private JLabel lblTotalCategories;
    private JLabel lblLowStock;

    // Manage books table
    private DefaultTableModel manageModel;
    private JTable manageTable;

    // Search books (UPGRADED FILTERS)
    private DefaultTableModel searchModel;
    private JTable searchTable;

    private JTextField searchField;                 // keyword
    private JComboBox<String> searchFieldCombo;     // All/ID/Title/Author/Category
    private JComboBox<String> searchCategoryCombo;  // Category filter
    private JTextField minPriceField;               // price range
    private JTextField maxPriceField;
    private JComboBox<String> statusCombo;          // All / IN STOCK / OUT OF STOCK

    // Categories
    private DefaultListModel<String> categoryListModel;
    private JList<String> categoryList;
    private DefaultTableModel categoryBooksModel;
    private JTable categoryBooksTable;

    // Users
    private DefaultTableModel userTableModel;
    private JTable userTable;

    // Theme
    private final Color SIDEBAR_BG = new Color(16, 22, 35);
    private final Color SIDEBAR_CARD = new Color(22, 30, 48);
    private final Color SIDEBAR_HOVER = new Color(28, 38, 60);

    private final Color MAIN_BG = new Color(245, 246, 248);
    private final Color CARD_BG = Color.WHITE;
    private final Color TEXT = new Color(25, 25, 25);
    private final Color MUTED = new Color(90, 90, 90);

    private final Color PRIMARY = new Color(22, 118, 242);
    private final Color SUCCESS = new Color(34, 139, 34);
    private final Color DANGER  = new Color(220, 38, 38);

    // Sidebar collapse
    private boolean sidebarCollapsed = false;
    private JPanel sidebar;
    private JButton btnToggle;

    // Sidebar nav buttons
    private SideNavButton navDashboard;
    private SideNavButton navManage;
    private SideNavButton navAdd;
    private SideNavButton navSearch;
    private SideNavButton navCategories;
    private SideNavButton navUsers;

    public ManagerDashboard(Manager manager) {
        this.manager = manager;
        this.bookService = new BookService();
        this.categoryService = new CategoryService();
        this.userService = new UserService();

        applyLookAndFeel();
        buildUI();
        loadAll();
        setVisible(true);
    }

    // System L&F + force light inputs
    private void applyLookAndFeel() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        UIManager.put("Button.background", null);
        UIManager.put("Button.foreground", null);
        UIManager.put("Button.font", null);

        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.foreground", new Color(35, 35, 35));
        UIManager.put("PasswordField.background", Color.WHITE);
        UIManager.put("PasswordField.foreground", new Color(35, 35, 35));
        UIManager.put("ComboBox.background", Color.WHITE);
        UIManager.put("ComboBox.foreground", new Color(35, 35, 35));
    }

    // ========================= UI (Collapsible Sidebar Pattern) =========================
    private void buildUI() {
        setTitle("Manager Dashboard - City Bookshop");
        setSize(1300, 780);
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
        sidebar.setPreferredSize(new Dimension(300, 780));
        sidebar.setBorder(new EmptyBorder(18, 14, 18, 14));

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

        JLabel role = new JLabel("Manager Panel");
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

        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(new EmptyBorder(18, 0, 0, 0));

        navDashboard  = new SideNavButton("Dashboard", "🏠");
        navManage     = new SideNavButton("Manage Books", "📋");
        navAdd        = new SideNavButton("Add Book", "➕");
        navSearch     = new SideNavButton("Search Books", "🔎");
        navCategories = new SideNavButton("Categories", "🗂️");
        navUsers      = new SideNavButton("Create Account", "👤");

        menu.add(navDashboard);  menu.add(Box.createRigidArea(new Dimension(0, 8)));
        menu.add(navManage);     menu.add(Box.createRigidArea(new Dimension(0, 8)));
        menu.add(navAdd);        menu.add(Box.createRigidArea(new Dimension(0, 8)));
        menu.add(navSearch);     menu.add(Box.createRigidArea(new Dimension(0, 8)));
        menu.add(navCategories); menu.add(Box.createRigidArea(new Dimension(0, 8)));
        menu.add(navUsers);

        JPanel centerWrap = new JPanel(new BorderLayout());
        centerWrap.setOpaque(false);
        centerWrap.add(menu, BorderLayout.NORTH);
        sidebar.add(centerWrap, BorderLayout.CENTER);

        // Bottom account card
        JPanel accountCard = new JPanel();
        accountCard.setBackground(SIDEBAR_CARD);
        accountCard.setBorder(new EmptyBorder(12, 12, 12, 12));
        accountCard.setLayout(new BoxLayout(accountCard, BoxLayout.Y_AXIS));

        JLabel accTitle = new JLabel("ACCOUNT");
        accTitle.setForeground(new Color(140, 155, 185));
        accTitle.setFont(new Font("Segoe UI", Font.BOLD, 11));

        JLabel userLine = new JLabel("Logged in: " + safeName());
        userLine.setForeground(new Color(220, 230, 245));
        userLine.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        userLine.setBorder(new EmptyBorder(8, 0, 8, 0));

        JButton logoutSide = new JButton("Logout");
        logoutSide.setUI(new BasicButtonUI());
        logoutSide.setFocusPainted(false);
        logoutSide.setBackground(new Color(30, 40, 64));
        logoutSide.setForeground(Color.WHITE);
        logoutSide.setFont(new Font("Segoe UI", Font.BOLD, 12));
        logoutSide.setBorder(new EmptyBorder(10, 12, 10, 12));
        logoutSide.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutSide.addActionListener(e -> logout());

        accountCard.add(accTitle);
        accountCard.add(userLine);
        accountCard.add(logoutSide);

        sidebar.add(accountCard, BorderLayout.SOUTH);

        // ========================= RIGHT MAIN =========================
        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(MAIN_BG);
        right.setBorder(new EmptyBorder(18, 22, 22, 22));

        // TOPBAR
        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setOpaque(false);
        topbar.setBorder(new EmptyBorder(0, 0, 14, 0));

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));

        JLabel h1 = new JLabel("Welcome Back!");
        h1.setFont(new Font("Segoe UI", Font.BOLD, 28));
        h1.setForeground(TEXT);

        JLabel h2 = new JLabel("Manager • Inventory, Categories & Users");
        h2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        h2.setForeground(MUTED);

        titles.add(h1);
        titles.add(Box.createRigidArea(new Dimension(0, 4)));
        titles.add(h2);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setUI(new BasicButtonUI());
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnLogout.setFocusPainted(false);
        btnLogout.setBackground(DANGER);
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBorder(new EmptyBorder(10, 16, 10, 16));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> logout());

        JPanel logoutWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        logoutWrap.setOpaque(false);
        logoutWrap.add(btnLogout);

        topbar.add(titles, BorderLayout.WEST);
        topbar.add(logoutWrap, BorderLayout.EAST);

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setOpaque(false);

        mainContent.add(dashboardPanel(), "dashboard");
        mainContent.add(manageBooksPanel(), "manage");
        mainContent.add(addBookPanel(), "add");
        mainContent.add(searchBooksPanel(), "search");
        mainContent.add(categoriesPanel(), "categories");
        mainContent.add(createAccountPanel(), "users");

        right.add(topbar, BorderLayout.NORTH);
        right.add(mainContent, BorderLayout.CENTER);

        root.add(sidebar, BorderLayout.WEST);
        root.add(right, BorderLayout.CENTER);

        // NAV actions
        navDashboard.onClick(() -> { setActive(navDashboard); show("dashboard"); });
        navManage.onClick(() -> { refreshManageBooks(); setActive(navManage); show("manage"); });
        navAdd.onClick(() -> { setActive(navAdd); show("add"); });
        navSearch.onClick(() -> { loadSearchCategories(); refreshSearch(); setActive(navSearch); show("search"); });
        navCategories.onClick(() -> { refreshCategories(); refreshCategoryBooks(); setActive(navCategories); show("categories"); });
        navUsers.onClick(() -> { refreshUsers(); setActive(navUsers); show("users"); });

        setActive(navDashboard);
        show("dashboard");
    }

    private void show(String name) { cardLayout.show(mainContent, name); }

    private void setActive(SideNavButton btn) {
        navDashboard.setActive(false);
        navManage.setActive(false);
        navAdd.setActive(false);
        navSearch.setActive(false);
        navCategories.setActive(false);
        navUsers.setActive(false);
        btn.setActive(true);
    }

    private void toggleSidebar() {
        sidebarCollapsed = !sidebarCollapsed;

        sidebar.setPreferredSize(new Dimension(sidebarCollapsed ? 84 : 300, 780));
        btnToggle.setText(sidebarCollapsed ? "⟩⟩" : "⟨⟨");
        btnToggle.setToolTipText(sidebarCollapsed ? "Expand sidebar" : "Collapse sidebar");

        navDashboard.setCollapsed(sidebarCollapsed);
        navManage.setCollapsed(sidebarCollapsed);
        navAdd.setCollapsed(sidebarCollapsed);
        navSearch.setCollapsed(sidebarCollapsed);
        navCategories.setCollapsed(sidebarCollapsed);
        navUsers.setCollapsed(sidebarCollapsed);

        revalidate();
        repaint();
    }

    private String safeName() {
        try {
            String u = manager.getUsername();
            return (u == null || u.trim().isEmpty()) ? "Manager" : u;
        } catch (Exception e) {
            return "Manager";
        }
    }

    // ========================= DASHBOARD =========================
    private JPanel dashboardPanel() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(26, 26, 26, 26));

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(TEXT);
        card.add(title, BorderLayout.NORTH);

        JPanel stats = new JPanel(new GridLayout(1, 3, 28, 0));
        stats.setOpaque(false);
        stats.setBorder(new EmptyBorder(18, 0, 18, 0));

        stats.add(statBox("Total Books", lblTotalBooks = bigNumber("0")));
        stats.add(statBox("Categories", lblTotalCategories = bigNumber("0")));
        stats.add(statBox("Low Stock (≤3)", lblLowStock = bigNumber("0")));

        card.add(stats, BorderLayout.CENTER);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        actions.setOpaque(false);
        actions.setBorder(new EmptyBorder(12, 0, 0, 0));

        JButton a1 = primaryBtn("Manage Books");
        JButton a2 = successBtn("Add Book");
        JButton a3 = primaryBtn("Search Books");

        a1.addActionListener(e -> { refreshManageBooks(); setActive(navManage); show("manage"); });
        a2.addActionListener(e -> { setActive(navAdd); show("add"); });
        a3.addActionListener(e -> { loadSearchCategories(); refreshSearch(); setActive(navSearch); show("search"); });

        actions.add(a1); actions.add(a2); actions.add(a3);
        card.add(actions, BorderLayout.SOUTH);

        wrap.add(card, BorderLayout.NORTH);
        return wrap;
    }

    private JLabel bigNumber(String t) {
        JLabel l = new JLabel(t);
        l.setFont(new Font("Segoe UI", Font.BOLD, 38));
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

    // ========================= MANAGE BOOKS =========================
    private JPanel manageBooksPanel() {
        JPanel wrap = new JPanel(new BorderLayout(0, 12));
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Manage Books");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(0, 4, 10, 0));

        manageModel = new DefaultTableModel(
                new Object[]{"ID","Title","Author","Category","Price","Stock","Status"}, 0
        ) { @Override public boolean isCellEditable(int r, int c) { return false; } };

        manageTable = new JTable(manageModel);
        styleTable(manageTable);
        manageTable.getColumnModel().getColumn(6).setCellRenderer(statusRenderer());
        manageTable.setDefaultRenderer(Object.class, new LowStockCellRenderer());

        JScrollPane sp = new JScrollPane(manageTable);
        sp.getViewport().setBackground(Color.WHITE);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setBorder(new EmptyBorder(12, 4, 12, 4));

        JButton add = successBtn("Add");
        JButton edit = primaryBtn("Edit");
        JButton del = dangerBtn("Delete");
        JButton view = ghostBtn("View Details");
        JButton refresh = ghostBtn("Refresh");

        add.addActionListener(e -> { setActive(navAdd); show("add"); });
        edit.addActionListener(e -> showEditBookDialog());
        del.addActionListener(e -> deleteSelectedBook());
        view.addActionListener(e -> showBookDetails());
        refresh.addActionListener(e -> {
            refreshManageBooks();
            refreshDashboardCounts();
            refreshCategoryBooks();
            refreshSearch();
        });

        btnRow.add(add); btnRow.add(edit); btnRow.add(del); btnRow.add(view); btnRow.add(refresh);

        card.add(heading, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        card.add(btnRow, BorderLayout.SOUTH);

        wrap.add(card, BorderLayout.CENTER);
        return wrap;
    }

    private void refreshManageBooks() {
        if (manageModel == null) return;
        manageModel.setRowCount(0);
        for (Book b : bookService.getAllBooks()) {
            String status = b.isInStock() ? "IN STOCK" : "OUT OF STOCK";
            manageModel.addRow(new Object[]{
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

    // ========================= ADD BOOK =========================
    private JPanel addBookPanel() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(22, 22, 22, 22));

        JLabel heading = new JLabel("Add Book", SwingConstants.CENTER);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(6, 0, 16, 0));
        card.add(heading, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;

        JPanel form = new JPanel();
        form.setOpaque(false);
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setPreferredSize(new Dimension(520, 420));
        form.setMaximumSize(new Dimension(520, 420));

        JTextField titleField = premiumField();
        JTextField authorField = premiumField();

        JComboBox<String> categoryCombo = new JComboBox<>();
        premiumCombo(categoryCombo);

        JTextField priceField = premiumField();
        JTextField stockField = premiumField();

        JButton save = successBtn("Save Book");
        JButton clear = ghostBtn("Clear");

        card.addHierarchyListener(e -> {
            categoryCombo.removeAllItems();
            for (Category c : categoryService.getAllCategories()) categoryCombo.addItem(safeCategoryName(c));
        });

        form.add(premiumRow("Title", titleField));
        form.add(Box.createRigidArea(new Dimension(0, 12)));
        form.add(premiumRow("Author", authorField));
        form.add(Box.createRigidArea(new Dimension(0, 12)));
        form.add(premiumRow("Category", categoryCombo));
        form.add(Box.createRigidArea(new Dimension(0, 12)));
        form.add(premiumRow("Price", priceField));
        form.add(Box.createRigidArea(new Dimension(0, 12)));
        form.add(premiumRow("Stock", stockField));
        form.add(Box.createRigidArea(new Dimension(0, 18)));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setBorder(new EmptyBorder(0, 0, 12, 0));
        btnRow.add(save);
        btnRow.add(clear);
        form.add(btnRow);

        center.add(form, gbc);
        card.add(center, BorderLayout.CENTER);

        save.addActionListener(e -> {
            try {
                String title = titleField.getText().trim();
                String author = authorField.getText().trim();
                String category = (String) categoryCombo.getSelectedItem();
                double price = Double.parseDouble(priceField.getText().trim());
                int stock = Integer.parseInt(stockField.getText().trim());

                if (title.isEmpty() || author.isEmpty() || category == null) {
                    JOptionPane.showMessageDialog(this, "Fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String bookId = bookService.getNextBookId();
                Book newBook = new Book(bookId, title, author, category, price, stock);
                bookService.addBook(newBook, manager);

                JOptionPane.showMessageDialog(this, "Book added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                titleField.setText("");
                authorField.setText("");
                priceField.setText("");
                stockField.setText("");

                refreshManageBooks();
                refreshDashboardCounts();
                refreshCategoryBooks();
                refreshSearch();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid price or stock!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        clear.addActionListener(e -> {
            titleField.setText("");
            authorField.setText("");
            priceField.setText("");
            stockField.setText("");
        });

        wrap.add(card, BorderLayout.CENTER);
        return wrap;
    }

    // ========================= SEARCH BOOKS (UPGRADED) =========================
    private JPanel searchBooksPanel() {
        JPanel wrap = new JPanel(new BorderLayout(0, 12));
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Search Books");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(0, 4, 10, 0));

        // --------- FILTER BAR (2 ROWS) ----------
        JPanel filters = new JPanel();
        filters.setOpaque(false);
        filters.setLayout(new BoxLayout(filters, BoxLayout.Y_AXIS));
        filters.setBorder(new EmptyBorder(0, 4, 12, 4));

        // Row 1: Search field + keyword + category
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        row1.setOpaque(false);

        JLabel lblField = new JLabel("Search by:");
        lblField.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblField.setForeground(TEXT);

        searchFieldCombo = new JComboBox<>(new String[]{"All", "ID", "Title", "Author", "Category"});
        premiumCombo(searchFieldCombo);
        searchFieldCombo.setPreferredSize(new Dimension(140, 42));

        JLabel lblKey = new JLabel("Keyword:");
        lblKey.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblKey.setForeground(TEXT);

        searchField = new JTextField(18);
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        searchField.setBackground(Color.WHITE);
        searchField.setForeground(new Color(35, 35, 35));
        searchField.setCaretColor(new Color(35, 35, 35));
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,210)),
                new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel catLbl = new JLabel("Category:");
        catLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        catLbl.setForeground(TEXT);

        searchCategoryCombo = new JComboBox<>();
        premiumCombo(searchCategoryCombo);
        searchCategoryCombo.setPreferredSize(new Dimension(200, 42));

        row1.add(lblField);
        row1.add(searchFieldCombo);
        row1.add(lblKey);
        row1.add(searchField);
        row1.add(catLbl);
        row1.add(searchCategoryCombo);

        // Row 2: Price range + status + buttons
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        row2.setOpaque(false);

        JLabel p1 = new JLabel("Min Price:");
        p1.setFont(new Font("Segoe UI", Font.BOLD, 13));
        p1.setForeground(TEXT);

        minPriceField = smallField(9);

        JLabel p2 = new JLabel("Max Price:");
        p2.setFont(new Font("Segoe UI", Font.BOLD, 13));
        p2.setForeground(TEXT);

        maxPriceField = smallField(9);

        JLabel sLbl = new JLabel("Status:");
        sLbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        sLbl.setForeground(TEXT);

        statusCombo = new JComboBox<>(new String[]{"All", "IN STOCK", "OUT OF STOCK"});
        premiumCombo(statusCombo);
        statusCombo.setPreferredSize(new Dimension(160, 42));

        JButton showAll = ghostBtn("Clear Filters");
        JButton refreshBtn = ghostBtn("Refresh");

        row2.add(p1); row2.add(minPriceField);
        row2.add(p2); row2.add(maxPriceField);
        row2.add(sLbl); row2.add(statusCombo);
        row2.add(showAll);
        row2.add(refreshBtn);

        filters.add(row1);
        filters.add(row2);

        // --------- TABLE ----------
        searchModel = new DefaultTableModel(
                new Object[]{"ID","Title","Author","Category","Price","Stock","Status"}, 0
        ) { @Override public boolean isCellEditable(int r, int c) { return false; } };

        searchTable = new JTable(searchModel);
        styleTable(searchTable);
        searchTable.getColumnModel().getColumn(6).setCellRenderer(statusRenderer());
        searchTable.setDefaultRenderer(Object.class, new LowStockCellRenderer());

        JScrollPane sp = new JScrollPane(searchTable);
        sp.getViewport().setBackground(Color.WHITE);

        // LIVE FILTERING
        DocumentListener live = new DocumentListener() {
            private void update() { refreshSearch(); }
            @Override public void insertUpdate(DocumentEvent e) { update(); }
            @Override public void removeUpdate(DocumentEvent e) { update(); }
            @Override public void changedUpdate(DocumentEvent e) { update(); }
        };
        searchField.getDocument().addDocumentListener(live);
        minPriceField.getDocument().addDocumentListener(live);
        maxPriceField.getDocument().addDocumentListener(live);

        searchFieldCombo.addActionListener(e -> refreshSearch());
        searchCategoryCombo.addActionListener(e -> refreshSearch());
        statusCombo.addActionListener(e -> refreshSearch());

        showAll.addActionListener(e -> {
            searchFieldCombo.setSelectedItem("All");
            searchField.setText("");
            if (searchCategoryCombo != null) searchCategoryCombo.setSelectedItem("All");
            minPriceField.setText("");
            maxPriceField.setText("");
            statusCombo.setSelectedItem("All");
            refreshSearch();
        });

        refreshBtn.addActionListener(e -> {
            loadSearchCategories();
            refreshSearch();
        });

        card.addHierarchyListener(e -> loadSearchCategories());

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(filters, BorderLayout.NORTH);
        center.add(sp, BorderLayout.CENTER);

        card.add(heading, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);

        wrap.add(card, BorderLayout.CENTER);
        return wrap;
    }

    private JTextField smallField(int cols) {
        JTextField t = new JTextField(cols);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setBackground(Color.WHITE);
        t.setForeground(new Color(35, 35, 35));
        t.setCaretColor(new Color(35, 35, 35));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210,210,210), 1),
                new EmptyBorder(10, 10, 10, 10)
        ));
        t.setPreferredSize(new Dimension(120, 42));
        return t;
    }

    private void loadSearchCategories() {
        if (searchCategoryCombo == null) return;

        Object selected = searchCategoryCombo.getSelectedItem();
        searchCategoryCombo.removeAllItems();

        searchCategoryCombo.addItem("All");
        for (Category c : categoryService.getAllCategories()) searchCategoryCombo.addItem(safeCategoryName(c));

        if (selected != null) searchCategoryCombo.setSelectedItem(selected);
        if (searchCategoryCombo.getSelectedItem() == null) searchCategoryCombo.setSelectedItem("All");
    }

    /**
     * FILTERS:
     * - Category (dropdown)
     * - Search by (All/ID/Title/Author/Category) + keyword
     * - Price range (min/max)
     * - Status (All / IN STOCK / OUT OF STOCK)
     */
    private void refreshSearch() {
        if (searchModel == null) return;
        searchModel.setRowCount(0);

        String keyword = (searchField == null) ? "" : searchField.getText().trim().toLowerCase();
        String field = (searchFieldCombo == null || searchFieldCombo.getSelectedItem() == null)
                ? "All" : String.valueOf(searchFieldCombo.getSelectedItem());

        String selectedCat = "All";
        if (searchCategoryCombo != null && searchCategoryCombo.getSelectedItem() != null) {
            selectedCat = String.valueOf(searchCategoryCombo.getSelectedItem());
        }

        String statusSel = "All";
        if (statusCombo != null && statusCombo.getSelectedItem() != null) {
            statusSel = String.valueOf(statusCombo.getSelectedItem());
        }

        Double minP = tryParseDouble(minPriceField != null ? minPriceField.getText().trim() : "");
        Double maxP = tryParseDouble(maxPriceField != null ? maxPriceField.getText().trim() : "");

        List<Book> all = bookService.getAllBooks();
        for (Book b : all) {
            String bid = safeLower(b.getBookId());
            String ttl = safeLower(b.getTitle());
            String ath = safeLower(b.getAuthor());
            String cat = safeLower(b.getCategory());
            double price = b.getPrice();

            // Category match
            boolean catMatch = selectedCat.equalsIgnoreCase("All")
                    || (b.getCategory() != null && b.getCategory().equalsIgnoreCase(selectedCat));

            // Status match
            String status = b.isInStock() ? "IN STOCK" : "OUT OF STOCK";
            boolean statusMatch = statusSel.equalsIgnoreCase("All") || status.equalsIgnoreCase(statusSel);

            // Price match
            boolean priceMatch = true;
            if (minP != null && price < minP) priceMatch = false;
            if (maxP != null && price > maxP) priceMatch = false;

            // Keyword match by selected field
            boolean keywordMatch;
            if (keyword.isEmpty()) {
                keywordMatch = true;
            } else {
                switch (field) {
                    case "ID":
                        keywordMatch = bid.contains(keyword);
                        break;
                    case "Title":
                        keywordMatch = ttl.contains(keyword);
                        break;
                    case "Author":
                        keywordMatch = ath.contains(keyword);
                        break;
                    case "Category":
                        keywordMatch = cat.contains(keyword);
                        break;
                    default: // All
                        keywordMatch = bid.contains(keyword)
                                || ttl.contains(keyword)
                                || ath.contains(keyword)
                                || cat.contains(keyword)
                                || String.valueOf(price).toLowerCase().contains(keyword)
                                || String.valueOf(b.getStockQuantity()).toLowerCase().contains(keyword);
                        break;
                }
            }

            if (catMatch && statusMatch && priceMatch && keywordMatch) {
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
    }

    private String safeLower(String s) {
        return s == null ? "" : s.toLowerCase();
    }

    private Double tryParseDouble(String s) {
        if (s == null) return null;
        s = s.trim();
        if (s.isEmpty()) return null;
        try { return Double.parseDouble(s); }
        catch (Exception ignored) { return null; }
    }

    // ========================= CATEGORIES =========================
    private JPanel categoriesPanel() {
        JPanel wrap = new JPanel(new BorderLayout(0, 12));
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Categories");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(0, 4, 10, 0));

        categoryListModel = new DefaultListModel<>();
        categoryList = new JList<>(categoryListModel);
        categoryList.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        categoryList.setFixedCellHeight(34);
        categoryList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane listSp = new JScrollPane(categoryList);
        listSp.getViewport().setBackground(Color.WHITE);

        categoryBooksModel = new DefaultTableModel(
                new Object[]{"ID","Title","Author","Price","Stock","Status"}, 0
        ) { @Override public boolean isCellEditable(int r, int c) { return false; } };

        categoryBooksTable = new JTable(categoryBooksModel);
        styleTable(categoryBooksTable);
        categoryBooksTable.getColumnModel().getColumn(5).setCellRenderer(statusRenderer());
        categoryBooksTable.setDefaultRenderer(Object.class, new LowStockCellRendererForCategoryBooks());

        JScrollPane booksSp = new JScrollPane(categoryBooksTable);
        booksSp.getViewport().setBackground(Color.WHITE);

        JPanel rightBox = new JPanel(new BorderLayout(0, 10));
        rightBox.setOpaque(false);

        JLabel rightTitle = new JLabel("Books in Selected Category");
        rightTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
        rightTitle.setForeground(TEXT);
        rightTitle.setBorder(new EmptyBorder(2, 2, 0, 0));

        rightBox.add(rightTitle, BorderLayout.NORTH);
        rightBox.add(booksSp, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, listSp, rightBox);
        split.setDividerLocation(320);
        split.setBorder(null);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setBorder(new EmptyBorder(12, 4, 12, 4));

        JButton add = successBtn("Add");
        JButton edit = primaryBtn("Edit");
        JButton del = dangerBtn("Delete");
        JButton refresh = ghostBtn("Refresh");

        add.addActionListener(e -> { showAddCategoryDialog(); refreshCategories(); refreshDashboardCounts(); loadSearchCategories(); });
        edit.addActionListener(e -> { showEditCategoryDialog(); refreshCategories(); refreshDashboardCounts(); loadSearchCategories(); });
        del.addActionListener(e -> { deleteSelectedCategory(); refreshCategories(); refreshDashboardCounts(); loadSearchCategories(); });
        refresh.addActionListener(e -> { refreshCategories(); refreshCategoryBooks(); refreshDashboardCounts(); loadSearchCategories(); });

        btnRow.add(add); btnRow.add(edit); btnRow.add(del); btnRow.add(refresh);

        categoryList.addListSelectionListener(e -> { if (!e.getValueIsAdjusting()) refreshCategoryBooks(); });

        card.add(heading, BorderLayout.NORTH);
        card.add(split, BorderLayout.CENTER);
        card.add(btnRow, BorderLayout.SOUTH);

        wrap.add(card, BorderLayout.CENTER);
        return wrap;
    }

    private void refreshCategories() {
        if (categoryListModel == null) return;

        String prev = (categoryList != null) ? categoryList.getSelectedValue() : null;

        categoryListModel.clear();
        for (Category c : categoryService.getAllCategories()) categoryListModel.addElement(safeCategoryName(c));

        if (prev != null) categoryList.setSelectedValue(prev, true);
        else if (!categoryListModel.isEmpty()) categoryList.setSelectedIndex(0);

        refreshCategoryBooks();
    }

    private void refreshCategoryBooks() {
        if (categoryBooksModel == null) return;
        categoryBooksModel.setRowCount(0);

        String selectedCat = (categoryList != null) ? categoryList.getSelectedValue() : null;
        if (selectedCat == null || selectedCat.trim().isEmpty()) return;

        for (Book b : bookService.getAllBooks()) {
            if (b.getCategory() != null && b.getCategory().equalsIgnoreCase(selectedCat)) {
                String status = b.isInStock() ? "IN STOCK" : "OUT OF STOCK";
                categoryBooksModel.addRow(new Object[]{
                        b.getBookId(),
                        b.getTitle(),
                        b.getAuthor(),
                        String.format("$%.2f", b.getPrice()),
                        b.getStockQuantity(),
                        status
                });
            }
        }
    }

    private class LowStockCellRendererForCategoryBooks extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                      boolean isSelected, boolean hasFocus,
                                                      int row, int column) {
            JLabel c = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            int stock = 0;
            try { stock = Integer.parseInt(String.valueOf(table.getValueAt(row, 4))); }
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

    // ========================= USERS =========================
    private JPanel createAccountPanel() {
        JPanel wrap = new JPanel(new BorderLayout(0, 12));
        wrap.setOpaque(false);

        JPanel card = card();
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(18, 18, 18, 18));

        JLabel heading = new JLabel("Create Account / Users");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 18));
        heading.setForeground(TEXT);
        heading.setBorder(new EmptyBorder(0, 4, 10, 0));

        userTableModel = new DefaultTableModel(new Object[]{"User ID", "Username", "Role", "Full Name", "Email"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        userTable = new JTable(userTableModel);
        styleTable(userTable);

        JScrollPane sp = new JScrollPane(userTable);
        sp.getViewport().setBackground(Color.WHITE);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        btnRow.setOpaque(false);
        btnRow.setBorder(new EmptyBorder(12, 4, 12, 4));

        JButton add = successBtn("Add User");
        JButton edit = primaryBtn("Edit User");
        JButton del = dangerBtn("Delete User");
        JButton refresh = ghostBtn("Refresh");

        add.addActionListener(e -> { showAddUserDialog(); refreshUsers(); refreshDashboardCounts(); });
        edit.addActionListener(e -> { showEditUserDialog(); refreshUsers(); refreshDashboardCounts(); });
        del.addActionListener(e -> { deleteSelectedUser(); refreshUsers(); refreshDashboardCounts(); });
        refresh.addActionListener(e -> { refreshUsers(); refreshDashboardCounts(); });

        btnRow.add(add); btnRow.add(edit); btnRow.add(del); btnRow.add(refresh);

        card.add(heading, BorderLayout.NORTH);
        card.add(sp, BorderLayout.CENTER);
        card.add(btnRow, BorderLayout.SOUTH);

        wrap.add(card, BorderLayout.CENTER);
        return wrap;
    }

    private void refreshUsers() {
        if (userTableModel == null) return;

        userTableModel.setRowCount(0);
        for (User u : userService.getAllUsers()) {
            userTableModel.addRow(new Object[]{
                    u.getUserId(),
                    u.getUsername(),
                    u.getUserType(),
                    u.getFullName(),
                    u.getEmail()
            });
        }
    }

    // ========================= PREMIUM USER DIALOG (ULTRA) =========================
    private static class UserFormData {
        String username;
        String password;
        String fullName;
        String email;
        String role;
    }

    private UserFormData showUserFormDialog(String title, User existingOrNull) {
        final boolean isEdit = (existingOrNull != null);

        JDialog dialog = new JDialog(this, title, true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLayout(new BorderLayout());
        dialog.setResizable(false);

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(new Color(240, 243, 248));
        outer.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 228, 235)),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel h1 = new JLabel(isEdit ? "Update Account" : "Create New Account");
        h1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        h1.setForeground(new Color(20, 20, 20));

        JLabel h2 = new JLabel(isEdit
                ? "Edit details below. Leave password empty to keep the current one."
                : "Fill details to create a new manager/cashier account.");
        h2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        h2.setForeground(new Color(95, 95, 95));

        card.add(h1);
        card.add(Box.createRigidArea(new Dimension(0, 6)));
        card.add(h2);
        card.add(Box.createRigidArea(new Dimension(0, 14)));

        JTextField tfUsername = premiumFieldDialog();
        JPasswordField pfPassword = premiumPasswordFieldDialog();
        JTextField tfFullName = premiumFieldDialog();
        JTextField tfEmail = premiumFieldDialog();

        JComboBox<String> cbRole = new JComboBox<>(new String[]{"MANAGER", "CASHIER"});
        premiumCombo(cbRole);
        cbRole.setPreferredSize(new Dimension(420, 40));
        cbRole.setMaximumSize(new Dimension(420, 40));

        if (isEdit) {
            try { tfUsername.setText(existingOrNull.getUsername()); } catch (Exception ignored) {}
            try { tfFullName.setText(existingOrNull.getFullName()); } catch (Exception ignored) {}
            try { tfEmail.setText(existingOrNull.getEmail()); } catch (Exception ignored) {}
            try { cbRole.setSelectedItem(existingOrNull.getUserType()); } catch (Exception ignored) {}
        }

        card.add(dialogRow("Username", tfUsername));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow(isEdit ? "New Password (optional)" : "Password (min 6)", pfPassword));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Full Name", tfFullName));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Email", tfEmail));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Role", cbRole));
        card.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setOpaque(false);

        JButton cancel = ghostBtn("Cancel");
        JButton ok = successBtn(isEdit ? "Update" : "Create");
        cancel.setBorder(new EmptyBorder(11, 18, 11, 18));
        ok.setBorder(new EmptyBorder(11, 22, 11, 22));

        final UserFormData[] result = new UserFormData[1];

        ok.addActionListener(e -> {
            String username = tfUsername.getText().trim();
            String password = new String(pfPassword.getPassword()).trim();
            String fullName = tfFullName.getText().trim();
            String email = tfEmail.getText().trim();
            String role = String.valueOf(cbRole.getSelectedItem()).trim();

            if (username.isEmpty() || fullName.isEmpty() || email.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Username / Full Name / Email are required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!isEdit && password.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Password is required.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!password.isEmpty() && password.length() < 6) {
                JOptionPane.showMessageDialog(dialog, "Password must be at least 6 characters.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(dialog, "Please enter a valid email.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UserFormData d = new UserFormData();
            d.username = username;
            d.password = password;
            d.fullName = fullName;
            d.email = email;
            d.role = role;
            result[0] = d;

            dialog.dispose();
        });

        cancel.addActionListener(e -> {
            result[0] = null;
            dialog.dispose();
        });

        btnRow.add(cancel);
        btnRow.add(ok);
        card.add(btnRow);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        outer.add(card, gbc);

        dialog.add(outer, BorderLayout.CENTER);

        dialog.pack();
        dialog.setSize(new Dimension(520, dialog.getHeight()));
        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
        return result[0];
    }

    private void showAddUserDialog() {
        UserFormData data = showUserFormDialog("Add User", null);
        if (data == null) return;

        try {
            String username = data.username.trim();
            String password = data.password.trim();
            String fullName = data.fullName.trim();
            String email    = data.email.trim();
            String role     = data.role.trim();

            String userId = userService.getNextUserId(role);

            User newUser = role.equals("MANAGER")
                    ? new Manager(userId, username, password, fullName, email)
                    : new Cashier(userId, username, password, fullName, email);

            boolean saved = userService.addUser(newUser, manager);
            if (!saved) {
                JOptionPane.showMessageDialog(this, "Username already exists or save failed!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "User added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showEditUserDialog() {
        int row = userTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a user row first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String userId = String.valueOf(userTableModel.getValueAt(row, 0));
        User existing = userService.findUserById(userId);
        if (existing == null) {
            JOptionPane.showMessageDialog(this, "User not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        UserFormData data = showUserFormDialog("Edit User", existing);
        if (data == null) return;

        try {
            String username = data.username.trim();
            String newPassword = data.password.trim();
            String fullName = data.fullName.trim();
            String email = data.email.trim();
            String role = data.role.trim();

            String passwordToUse = newPassword.isEmpty() ? existing.getPassword() : newPassword;

            User updated = role.equals("MANAGER")
                    ? new Manager(existing.getUserId(), username, passwordToUse, fullName, email)
                    : new Cashier(existing.getUserId(), username, passwordToUse, fullName, email);

            boolean saved = userService.updateUser(updated, manager);
            if (!saved) {
                JOptionPane.showMessageDialog(this, "Update failed!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "User updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedUser() {
        int row = userTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a user row first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String userId = String.valueOf(userTableModel.getValueAt(row, 0));
        User existing = userService.findUserById(userId);
        if (existing == null) {
            JOptionPane.showMessageDialog(this, "User not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int ok = JOptionPane.showConfirmDialog(this,
                "Delete user: " + existing.getUsername() + " (" + existing.getUserId() + ")?",
                "Confirm", JOptionPane.YES_NO_OPTION);

        if (ok == JOptionPane.YES_OPTION) {
            try {
                boolean saved = userService.deleteUser(existing.getUserId(), manager);
                if (!saved) {
                    JOptionPane.showMessageDialog(this, "Delete failed!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                JOptionPane.showMessageDialog(this, "User deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // ========================= LOAD / COUNTS =========================
    private void loadAll() {
        refreshManageBooks();
        refreshCategories();
        refreshUsers();
        refreshDashboardCounts();
        loadSearchCategories();
        refreshSearch();
        refreshCategoryBooks();
    }

    private void refreshDashboardCounts() {
        int totalBooks = bookService.getAllBooks().size();
        int totalCategories = categoryService.getAllCategories().size();

        int lowStock = 0;
        for (Book b : bookService.getAllBooks()) if (b.getStockQuantity() <= 3) lowStock++;

        if (lblTotalBooks != null) lblTotalBooks.setText(String.valueOf(totalBooks));
        if (lblTotalCategories != null) lblTotalCategories.setText(String.valueOf(totalCategories));
        if (lblLowStock != null) lblLowStock.setText(String.valueOf(lowStock));
    }

    // ========================= MANAGE BOOKS ACTIONS =========================
    private Book findBookById(String id) {
        if (id == null) return null;
        for (Book b : bookService.getAllBooks()) {
            if (b.getBookId() != null && b.getBookId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    private void showBookDetails() {
        int row = manageTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a book row first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String bookId = String.valueOf(manageModel.getValueAt(row, 0));
        Book b = findBookById(bookId);
        if (b == null) {
            JOptionPane.showMessageDialog(this, "Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String msg =
                "Book ID: " + b.getBookId() + "\n" +
                        "Title: " + b.getTitle() + "\n" +
                        "Author: " + b.getAuthor() + "\n" +
                        "Category: " + b.getCategory() + "\n" +
                        "Price: " + String.format("$%.2f", b.getPrice()) + "\n" +
                        "Stock: " + b.getStockQuantity() + "\n" +
                        "Status: " + (b.isInStock() ? "IN STOCK" : "OUT OF STOCK");

        JOptionPane.showMessageDialog(this, msg, "Book Details", JOptionPane.INFORMATION_MESSAGE);
    }

    // ========================= PREMIUM EDIT BOOK DIALOG =========================
    private static class BookFormData {
        String title;
        String author;
        String category;
        String price;
        String stock;
    }

    private BookFormData showBookFormDialog(String title, Book existing) {
        JDialog dialog = new JDialog(this, title, true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setLayout(new BorderLayout());
        dialog.setResizable(false);

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(new Color(240, 243, 248));
        outer.setBorder(new EmptyBorder(18, 18, 18, 18));

        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 228, 235)),
                new EmptyBorder(18, 18, 18, 18)
        ));

        JLabel h1 = new JLabel("Edit Book Details");
        h1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        h1.setForeground(new Color(20, 20, 20));

        JLabel h2 = new JLabel("Update information and click Save.");
        h2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        h2.setForeground(new Color(95, 95, 95));

        card.add(h1);
        card.add(Box.createRigidArea(new Dimension(0, 6)));
        card.add(h2);
        card.add(Box.createRigidArea(new Dimension(0, 14)));

        JTextField tfTitle = premiumFieldDialog();
        JTextField tfAuthor = premiumFieldDialog();

        JComboBox<String> cbCategory = new JComboBox<>();
        premiumCombo(cbCategory);
        cbCategory.setPreferredSize(new Dimension(420, 40));
        cbCategory.setMaximumSize(new Dimension(420, 40));
        cbCategory.removeAllItems();
        for (Category c : categoryService.getAllCategories()) cbCategory.addItem(safeCategoryName(c));

        JTextField tfPrice = premiumFieldDialog();
        JTextField tfStock = premiumFieldDialog();

        if (existing != null) {
            try { tfTitle.setText(existing.getTitle()); } catch (Exception ignored) {}
            try { tfAuthor.setText(existing.getAuthor()); } catch (Exception ignored) {}
            try { cbCategory.setSelectedItem(existing.getCategory()); } catch (Exception ignored) {}
            try { tfPrice.setText(String.valueOf(existing.getPrice())); } catch (Exception ignored) {}
            try { tfStock.setText(String.valueOf(existing.getStockQuantity())); } catch (Exception ignored) {}
        }

        card.add(dialogRow("Title", tfTitle));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Author", tfAuthor));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Category", cbCategory));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Price", tfPrice));
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(dialogRow("Stock", tfStock));
        card.add(Box.createRigidArea(new Dimension(0, 16)));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        btnRow.setOpaque(false);

        JButton cancel = ghostBtn("Cancel");
        JButton ok = successBtn("Save");

        cancel.setBorder(new EmptyBorder(11, 18, 11, 18));
        ok.setBorder(new EmptyBorder(11, 22, 11, 22));

        final BookFormData[] result = new BookFormData[1];

        ok.addActionListener(e -> {
            String t = tfTitle.getText().trim();
            String a = tfAuthor.getText().trim();
            String cat = cbCategory.getSelectedItem() == null ? null : String.valueOf(cbCategory.getSelectedItem()).trim();
            String p = tfPrice.getText().trim();
            String s = tfStock.getText().trim();

            if (t.isEmpty() || a.isEmpty() || cat == null || cat.isEmpty() || p.isEmpty() || s.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double price = Double.parseDouble(p);
                int stock = Integer.parseInt(s);
                if (price < 0) throw new NumberFormatException("Price cannot be negative");
                if (stock < 0) throw new NumberFormatException("Stock cannot be negative");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid price or stock.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            BookFormData d = new BookFormData();
            d.title = t;
            d.author = a;
            d.category = cat;
            d.price = p;
            d.stock = s;
            result[0] = d;

            dialog.dispose();
        });

        cancel.addActionListener(e -> {
            result[0] = null;
            dialog.dispose();
        });

        btnRow.add(cancel);
        btnRow.add(ok);
        card.add(btnRow);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0;
        outer.add(card, gbc);

        dialog.add(outer, BorderLayout.CENTER);

        dialog.pack();
        dialog.setSize(new Dimension(520, dialog.getHeight()));
        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
        return result[0];
    }

    private void showEditBookDialog() {
        int row = manageTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a book row first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String bookId = String.valueOf(manageModel.getValueAt(row, 0));
        Book existing = findBookById(bookId);
        if (existing == null) {
            JOptionPane.showMessageDialog(this, "Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        BookFormData data = showBookFormDialog("Edit Book", existing);
        if (data == null) return;

        try {
            String title = data.title.trim();
            String author = data.author.trim();
            String category = data.category.trim();
            double price = Double.parseDouble(data.price.trim());
            int stock = Integer.parseInt(data.stock.trim());

            Book updated = new Book(existing.getBookId(), title, author, category, price, stock);

            boolean saved = callBookUpdate(updated);
            if (!saved) {
                JOptionPane.showMessageDialog(this, "Update failed!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(this, "Book updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            refreshManageBooks();
            refreshDashboardCounts();
            refreshCategoryBooks();
            refreshSearch();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedBook() {
        int row = manageTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Select a book row first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String bookId = String.valueOf(manageModel.getValueAt(row, 0));
        Book existing = findBookById(bookId);
        if (existing == null) {
            JOptionPane.showMessageDialog(this, "Book not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int ok = JOptionPane.showConfirmDialog(this,
                "Delete book: " + existing.getTitle() + " (" + existing.getBookId() + ")?",
                "Confirm", JOptionPane.YES_NO_OPTION);

        if (ok == JOptionPane.YES_OPTION) {
            try {
                boolean saved = callBookDelete(existing.getBookId());
                if (!saved) {
                    JOptionPane.showMessageDialog(this, "Delete failed!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                JOptionPane.showMessageDialog(this, "Book deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                refreshManageBooks();
                refreshDashboardCounts();
                refreshCategoryBooks();
                refreshSearch();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private boolean callBookUpdate(Book updated) {
        try {
            Method m = findMethod(bookService, "updateBook", Book.class, User.class);
            if (m != null) return asBool(m.invoke(bookService, updated, manager));

            m = findMethod(bookService, "updateBook", Book.class);
            if (m != null) return asBool(m.invoke(bookService, updated));

            m = findMethod(bookService, "editBook", Book.class, User.class);
            if (m != null) return asBool(m.invoke(bookService, updated, manager));

            m = findMethod(bookService, "editBook", Book.class);
            if (m != null) return asBool(m.invoke(bookService, updated));

            m = findMethod(bookService, "saveBook", Book.class, User.class);
            if (m != null) return asBool(m.invoke(bookService, updated, manager));

            m = findMethod(bookService, "saveBook", Book.class);
            if (m != null) return asBool(m.invoke(bookService, updated));

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("BookService: update/edit method not found.");
    }

    private boolean callBookDelete(String bookId) {
        try {
            Method m = findMethod(bookService, "deleteBook", String.class, User.class);
            if (m != null) return asBool(m.invoke(bookService, bookId, manager));

            m = findMethod(bookService, "deleteBook", String.class);
            if (m != null) return asBool(m.invoke(bookService, bookId));

            m = findMethod(bookService, "removeBook", String.class, User.class);
            if (m != null) return asBool(m.invoke(bookService, bookId, manager));

            m = findMethod(bookService, "removeBook", String.class);
            if (m != null) return asBool(m.invoke(bookService, bookId));

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("BookService: delete/remove method not found.");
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
        t.setRowHeight(30);
        t.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JTableHeader header = t.getTableHeader();
        header.setPreferredSize(new Dimension(header.getWidth(), 38));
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

    // ========================= PREMIUM HELPERS =========================
    private JTextField premiumField() {
        JTextField t = new JTextField();
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setPreferredSize(new Dimension(520, 42));
        t.setMaximumSize(new Dimension(520, 42));
        t.setBackground(Color.WHITE);
        t.setForeground(new Color(35, 35, 35));
        t.setCaretColor(new Color(35, 35, 35));
        t.setSelectionColor(new Color(220, 235, 255));
        t.setSelectedTextColor(new Color(10, 10, 10));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1),
                new EmptyBorder(10, 12, 10, 12)
        ));
        return t;
    }

    private JTextField premiumFieldDialog() {
        JTextField t = new JTextField();
        t.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        t.setPreferredSize(new Dimension(420, 40));
        t.setMaximumSize(new Dimension(420, 40));
        t.setBackground(Color.WHITE);
        t.setForeground(new Color(35, 35, 35));
        t.setCaretColor(new Color(35, 35, 35));
        t.setSelectionColor(new Color(220, 235, 255));
        t.setSelectedTextColor(new Color(10, 10, 10));
        t.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1),
                new EmptyBorder(9, 12, 9, 12)
        ));
        return t;
    }

    private JPasswordField premiumPasswordFieldDialog() {
        JPasswordField p = new JPasswordField();
        p.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        p.setPreferredSize(new Dimension(420, 40));
        p.setMaximumSize(new Dimension(420, 40));
        p.setBackground(Color.WHITE);
        p.setForeground(new Color(35, 35, 35));
        p.setCaretColor(new Color(35, 35, 35));
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210), 1),
                new EmptyBorder(9, 12, 9, 12)
        ));
        return p;
    }

    private void premiumCombo(JComboBox<?> combo) {
        combo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        combo.setBackground(Color.WHITE);
        combo.setForeground(new Color(35, 35, 35));
        combo.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210), 1));
    }

    private JPanel premiumRow(String labelText, JComponent field) {
        JPanel row = new JPanel();
        row.setOpaque(false);
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel l = new JLabel(labelText);
        l.setFont(new Font("Segoe UI", Font.BOLD, 13));
        l.setForeground(new Color(45, 45, 45));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        row.add(l);
        row.add(Box.createRigidArea(new Dimension(0, 6)));
        row.add(field);
        return row;
    }

    private JPanel dialogRow(String labelText, JComponent field) {
        JPanel row = new JPanel();
        row.setOpaque(false);
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel l = new JLabel(labelText);
        l.setFont(new Font("Segoe UI", Font.BOLD, 12));
        l.setForeground(new Color(55, 55, 55));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        row.add(l);
        row.add(Box.createRigidArea(new Dimension(0, 6)));
        row.add(field);
        return row;
    }

    // ========================= BASIC UI HELPERS =========================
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
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setBorder(new EmptyBorder(12, 22, 12, 22));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton successBtn(String text) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBackground(SUCCESS);
        b.setForeground(Color.WHITE);
        b.setBorder(new EmptyBorder(12, 22, 12, 22));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton dangerBtn(String text) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBackground(DANGER);
        b.setForeground(Color.WHITE);
        b.setBorder(new EmptyBorder(12, 22, 12, 22));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JButton ghostBtn(String text) {
        JButton b = new JButton(text);
        b.setUI(new BasicButtonUI());
        b.setFont(new Font("Segoe UI", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBackground(new Color(240, 240, 240));
        b.setForeground(TEXT);
        b.setBorder(new EmptyBorder(12, 18, 12, 18));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    // ========================= CATEGORY CRUD (Reflection support) =========================
    private void showAddCategoryDialog() {
        JTextField tfName = premiumField();

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(premiumRow("Category Name", tfName));

        int ok = JOptionPane.showConfirmDialog(this, panel, "Add Category",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ok == JOptionPane.OK_OPTION) {
            String name = tfName.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Category name required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Category cat = buildCategoryObjectForAdd(name);
                boolean saved = callCategoryAdd(cat, name);
                if (!saved) {
                    JOptionPane.showMessageDialog(this, "Add failed (maybe already exists)!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                JOptionPane.showMessageDialog(this, "Category added!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void showEditCategoryDialog() {
        String selected = (categoryList != null) ? categoryList.getSelectedValue() : null;
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a category first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        JTextField tfNewName = premiumField();
        tfNewName.setText(selected);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(premiumRow("New Category Name", tfNewName));

        int ok = JOptionPane.showConfirmDialog(this, panel, "Edit Category",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (ok == JOptionPane.OK_OPTION) {
            String newName = tfNewName.getText().trim();
            if (newName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Category name required!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Category existing = findCategoryByName(selected);
                boolean saved;

                if (existing == null) {
                    saved = callCategoryUpdateByName(selected, newName);
                } else {
                    Category updated = cloneCategoryWithNewName(existing, newName);
                    saved = callCategoryUpdate(updated);
                }

                if (!saved) {
                    JOptionPane.showMessageDialog(this, "Update failed!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                JOptionPane.showMessageDialog(this, "Category updated!", "Success", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteSelectedCategory() {
        String selected = (categoryList != null) ? categoryList.getSelectedValue() : null;
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a category first!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int ok = JOptionPane.showConfirmDialog(this,
                "Delete category: " + selected + " ?",
                "Confirm", JOptionPane.YES_NO_OPTION);

        if (ok == JOptionPane.YES_OPTION) {
            try {
                Category existing = findCategoryByName(selected);
                boolean saved = (existing != null)
                        ? callCategoryDelete(existing, selected)
                        : callCategoryDeleteByName(selected);

                if (!saved) {
                    JOptionPane.showMessageDialog(this, "Delete failed!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                JOptionPane.showMessageDialog(this, "Category deleted!", "Success", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, rootMsg(ex), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private String safeCategoryName(Category c) {
        try {
            String n = c.getCategoryName();
            return (n == null || n.trim().isEmpty()) ? "Unnamed" : n;
        } catch (Exception e) {
            return "Unnamed";
        }
    }

    private Category findCategoryByName(String name) {
        if (name == null) return null;
        for (Category c : categoryService.getAllCategories()) {
            if (safeCategoryName(c).equalsIgnoreCase(name)) return c;
        }
        return null;
    }

    private Category cloneCategoryWithNewName(Category existing, String newName) {
        try {
            String id = invokeStringGetter(existing, "getCategoryId");
            Category c = tryCreateCategory(id, newName);
            if (c != null) return c;
        } catch (Exception ignored) {}

        Category c2 = tryCreateCategory(null, newName);
        if (c2 != null) {
            trySetField(c2, "categoryId", invokeStringGetter(existing, "getCategoryId"));
            trySetField(c2, "categoryName", newName);
            return c2;
        }

        trySetField(existing, "categoryName", newName);
        return existing;
    }

    private Category buildCategoryObjectForAdd(String name) {
        String id = tryCallNextCategoryId();
        Category c = tryCreateCategory(id, name);
        if (c != null) return c;

        try {
            Category obj = Category.class.getConstructor().newInstance();
            if (id != null) trySetField(obj, "categoryId", id);
            trySetField(obj, "categoryName", name);
            return obj;
        } catch (Exception e) {
            Category c2 = tryCreateCategory(null, name);
            if (c2 != null) return c2;
            throw new RuntimeException("Cannot create Category object (constructor mismatch).");
        }
    }

    private String tryCallNextCategoryId() {
        try {
            Method m = categoryService.getClass().getMethod("getNextCategoryId");
            Object v = m.invoke(categoryService);
            return v == null ? null : String.valueOf(v);
        } catch (Exception ignored) {}
        return null;
    }

    private Category tryCreateCategory(String id, String name) {
        try {
            try {
                Constructor<?> ct = Category.class.getConstructor(String.class, String.class);
                return (Category) ct.newInstance(id, name);
            } catch (Exception ignored) {}

            try {
                Constructor<?> ct = Category.class.getConstructor(String.class);
                return (Category) ct.newInstance(name);
            } catch (Exception ignored) {}
        } catch (Exception ignored) {}
        return null;
    }

    private boolean callCategoryAdd(Category cat, String nameFallback) {
        try {
            Method m = findMethod(categoryService, "addCategory", Category.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, cat, manager));

            m = findMethod(categoryService, "addCategory", Category.class);
            if (m != null) return asBool(m.invoke(categoryService, cat));

            m = findMethod(categoryService, "addCategory", String.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, nameFallback, manager));

            m = findMethod(categoryService, "addCategory", String.class);
            if (m != null) return asBool(m.invoke(categoryService, nameFallback));

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("CategoryService: addCategory(...) method not found.");
    }

    private boolean callCategoryUpdate(Category updated) {
        try {
            Method m = findMethod(categoryService, "updateCategory", Category.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, updated, manager));

            m = findMethod(categoryService, "updateCategory", Category.class);
            if (m != null) return asBool(m.invoke(categoryService, updated));

            m = findMethod(categoryService, "editCategory", Category.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, updated, manager));

            m = findMethod(categoryService, "editCategory", Category.class);
            if (m != null) return asBool(m.invoke(categoryService, updated));

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("CategoryService: update/edit method not found.");
    }

    private boolean callCategoryUpdateByName(String oldName, String newName) {
        try {
            Method m = findMethod(categoryService, "updateCategory", String.class, String.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, oldName, newName, manager));

            m = findMethod(categoryService, "updateCategory", String.class, String.class);
            if (m != null) return asBool(m.invoke(categoryService, oldName, newName));

            m = findMethod(categoryService, "editCategory", String.class, String.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, oldName, newName, manager));

            m = findMethod(categoryService, "editCategory", String.class, String.class);
            if (m != null) return asBool(m.invoke(categoryService, oldName, newName));

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("CategoryService: update/edit-by-name method not found.");
    }

    private boolean callCategoryDelete(Category cat, String nameFallback) {
        try {
            Method m = findMethod(categoryService, "deleteCategory", Category.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, cat, manager));

            m = findMethod(categoryService, "deleteCategory", Category.class);
            if (m != null) return asBool(m.invoke(categoryService, cat));

            String id = invokeStringGetter(cat, "getCategoryId");

            m = findMethod(categoryService, "deleteCategory", String.class, User.class);
            if (m != null) {
                if (id != null && !id.trim().isEmpty()) return asBool(m.invoke(categoryService, id, manager));
                return asBool(m.invoke(categoryService, nameFallback, manager));
            }

            m = findMethod(categoryService, "deleteCategory", String.class);
            if (m != null) {
                if (id != null && !id.trim().isEmpty()) return asBool(m.invoke(categoryService, id));
                return asBool(m.invoke(categoryService, nameFallback));
            }

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("CategoryService: deleteCategory(...) method not found.");
    }

    private boolean callCategoryDeleteByName(String name) {
        try {
            Method m = findMethod(categoryService, "deleteCategory", String.class, User.class);
            if (m != null) return asBool(m.invoke(categoryService, name, manager));

            m = findMethod(categoryService, "deleteCategory", String.class);
            if (m != null) return asBool(m.invoke(categoryService, name));

        } catch (Exception e) {
            throw new RuntimeException(rootMsg(e));
        }
        throw new RuntimeException("CategoryService: deleteCategory(String...) not found.");
    }

    // ========================= REFLECTION + UTIL =========================
    private Method findMethod(Object target, String methodName, Class<?>... params) {
        try { return target.getClass().getMethod(methodName, params); }
        catch (Exception ignored) { return null; }
    }

    private boolean asBool(Object v) {
        if (v == null) return false;
        if (v instanceof Boolean) return (Boolean) v;
        return Boolean.parseBoolean(String.valueOf(v));
    }

    private String invokeStringGetter(Object obj, String getterName) {
        try {
            Method m = obj.getClass().getMethod(getterName);
            Object v = m.invoke(obj);
            return v == null ? null : String.valueOf(v);
        } catch (Exception ignored) { return null; }
    }

    private void trySetField(Object obj, String fieldName, Object value) {
        if (obj == null) return;
        try {
            Field f = obj.getClass().getDeclaredField(fieldName);
            f.setAccessible(true);
            f.set(obj, value);
        } catch (Exception ignored) {}
    }

    private String rootMsg(Exception ex) {
        Throwable t = ex;
        while (t.getCause() != null) t = t.getCause();
        return (t.getMessage() == null) ? ex.toString() : t.getMessage();
    }

    // ========================= LOGOUT =========================
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?",
                "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginWindow();
        }
    }

    // ========================= SIDEBAR BUTTON COMPONENT =========================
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
            setBorder(new EmptyBorder(10, 10, 10, 10));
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

        void setCollapsed(boolean collapsed) {
            text.setVisible(!collapsed);
            revalidate();
            repaint();
        }
    }
}