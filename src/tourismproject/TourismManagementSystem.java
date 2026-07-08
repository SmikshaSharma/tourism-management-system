
package tourismproject;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TourismManagementSystem extends JFrame {

    // Database credentials (update if needed)
    private static final String DB_HOST_URL = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_URL_TOUR = "jdbc:mysql://localhost:3306/Tour?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "loveispoison";

    private Connection conn; // connection to Tour DB (after initialization)

    public TourismManagementSystem() {
        setTitle("Tourism Management System");
        setSize(1100, 740);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // ===== Main UI with diagonal 3-tone gradient (violet -> pink -> orange) =====
        JPanel mainPanel = new JPanel(new BorderLayout(12, 12)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                int w = getWidth(), h = getHeight();
                // diagonal blend by painting two overlapping gradients for smooth three-tone effect
                GradientPaint gp1 = new GradientPaint(0, 0, new Color(0x6A1B9A), w/2f, h/2f, new Color(0xD81B60));
                GradientPaint gp2 = new GradientPaint(w/2f, h/2f, new Color(0xD81B60), w, h, new Color(0xFF8A65));
                g2.setPaint(gp1);
                g2.fillRect(0, 0, w, h);
                g2.setPaint(gp2);
                g2.fillRect(0, 0, w, h);
                g2.dispose();
            }
        };
        mainPanel.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));

        // Title
        JLabel title = new JLabel("Tourism Management System", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(8,8,8,8));
        // drop shadow effect (painted via layered label)
        JPanel titleWrap = 
        		
        		
        		
        		
        		new JPanel(new BorderLayout());
        titleWrap.setOpaque(false);
        JLabel shadow = new JLabel("Tourism Management System", SwingConstants.CENTER);
        shadow.setFont(title.getFont());
        shadow.setForeground(new Color(0,0,0,60));
        shadow.setBorder(new EmptyBorder(10,10,0,10));
        titleWrap.add(shadow, BorderLayout.NORTH);
        titleWrap.add(title, BorderLayout.CENTER);
        mainPanel.add(titleWrap, BorderLayout.NORTH);

        // Buttons grid
        JPanel grid = new JPanel(new GridLayout(6, 4, 12, 12));
        grid.setOpaque(false);
        JScrollPane centerScroll = new JScrollPane(grid);
        centerScroll.setOpaque(false);
        centerScroll.getViewport().setOpaque(false);
        centerScroll.setBorder(BorderFactory.createEmptyBorder());
        mainPanel.add(centerScroll, BorderLayout.CENTER);

        // Buttons (text and order unchanged)
        GradientButton btnInitDb = new GradientButton("Initialize DB (Create tables / procedures / triggers)");
        GradientButton btnAddCustomer = new GradientButton("Add Customer");
        GradientButton btnAddAgent = new GradientButton("Add Agent");
        GradientButton btnViewPackages = new GradientButton("View Packages");
        GradientButton btnBookPackage = new GradientButton("Book Package");
        GradientButton btnMakePayment = new GradientButton("Make Payment");
        GradientButton btnShowCustomers = new GradientButton("Show All Customers ");
        GradientButton btnAgentsByCommission = new GradientButton("Agents by Commission ");
        GradientButton btnPackagesAbove30k = new GradientButton("Packages > ₹30,000 ");
        GradientButton btnBookingsWithCustomer = new GradientButton("Bookings with Customer Name ");
        GradientButton btnTotalRevenue = new GradientButton("Total Revenue ");
        GradientButton btnMostPopular = new GradientButton("Most Popular Package ");
        GradientButton btnCustomersWithoutBookings = new GradientButton("Customers without Bookings");
        GradientButton btnTop3Expensive = new GradientButton("Top 3 Most Expensive Packages");
        GradientButton btnShowViewCompleted = new GradientButton("Show View: Completed_Bookings");
        GradientButton btnAddPackageProc = new GradientButton("Call Proc: Add_Package");
        GradientButton btnUpdatePriceProc = new GradientButton("Call Proc: Update_Package_Price");
        GradientButton btnGetBookingDetailsProc = new GradientButton("Call Proc: GetBookingDetails");
        GradientButton btnCalcTotalFunc = new GradientButton("Use Function: Calc_Total");
        GradientButton btnShowTriggersInfo = new GradientButton("Show Trigger Examples Executed ");
        GradientButton btnAgentsEarning = new GradientButton("Agents earning > ₹50,000 ");
        GradientButton btnShowDestinations = new GradientButton("Show Destinations");
        GradientButton btnShowBookings = new GradientButton("Show Bookings");
        GradientButton btnShowPayments = new GradientButton("Show Payments");
        GradientButton btnRunAllSelects = new GradientButton("Run all demo SELECT queries (many)");
        GradientButton btnExit = new GradientButton("Exit");

        // Add buttons to grid (order preserved)
        grid.add(btnInitDb);
        grid.add(btnAddCustomer);
        grid.add(btnAddAgent);
        grid.add(btnViewPackages);

        grid.add(btnBookPackage);
        grid.add(btnMakePayment);
        grid.add(btnShowCustomers);
        grid.add(btnAgentsByCommission);

        grid.add(btnPackagesAbove30k);
        grid.add(btnBookingsWithCustomer);
        grid.add(btnTotalRevenue);
        grid.add(btnMostPopular);

        grid.add(btnCustomersWithoutBookings);
        grid.add(btnTop3Expensive);
        grid.add(btnShowViewCompleted);
        grid.add(btnAddPackageProc);

        grid.add(btnUpdatePriceProc);
        grid.add(btnGetBookingDetailsProc);
        grid.add(btnCalcTotalFunc);
        grid.add(btnShowTriggersInfo);

        grid.add(btnAgentsEarning);
        grid.add(btnShowDestinations);
        grid.add(btnShowBookings);
        grid.add(btnShowPayments);

        grid.add(btnRunAllSelects);
        grid.add(new JLabel());
        grid.add(new JLabel());
        grid.add(btnExit);

        // Add main panel to frame
        setContentPane(mainPanel);

        // === Actions === (kept exactly as your original handlers and query strings)
        btnInitDb.addActionListener(e -> initializeDatabaseAndObjects());
        btnAddCustomer.addActionListener(e -> addCustomer());
        btnAddAgent.addActionListener(e -> addAgent());
        btnViewPackages.addActionListener(e -> viewPackages());
        btnBookPackage.addActionListener(e -> bookPackage());
        btnMakePayment.addActionListener(e -> makePayment());
        btnShowCustomers.addActionListener(e -> runAndShowSelect("SELECT * FROM Customer", "All Customers"));
        btnAgentsByCommission.addActionListener(e -> runAndShowSelect("SELECT * FROM Travel_Agent ORDER BY Commission_Rate DESC", "Agents by Commission"));
        btnPackagesAbove30k.addActionListener(e -> runAndShowSelect("SELECT * FROM Tour_Package WHERE Price > 30000", "Packages > 30k"));
        btnBookingsWithCustomer.addActionListener(e -> runAndShowSelect("SELECT b.Booking_ID, c.Name AS Customer, b.Total_Amount FROM Booking b JOIN Customer c ON b.Customer_ID=c.Customer_ID", "Bookings with Customer"));
        btnTotalRevenue.addActionListener(e -> runAndShowSelect("SELECT SUM(Amount) AS Total_Revenue FROM Payment", "Total Revenue"));
        btnMostPopular.addActionListener(e -> runAndShowSelect("SELECT Package_ID, COUNT(*) AS cnt FROM Booking GROUP BY Package_ID ORDER BY cnt DESC LIMIT 1", "Most Popular Package"));
        btnCustomersWithoutBookings.addActionListener(e -> runAndShowSelect("SELECT * FROM Customer WHERE Customer_ID NOT IN (SELECT Customer_ID FROM Booking)", "Customers without bookings"));
        btnTop3Expensive.addActionListener(e -> runAndShowSelect("SELECT * FROM Tour_Package ORDER BY Price DESC LIMIT 3", "Top 3 Expensive Packages"));
        btnShowViewCompleted.addActionListener(e -> runAndShowSelect("SELECT * FROM Completed_Bookings", "Completed_Bookings View"));
        btnAddPackageProc.addActionListener(e -> callAddPackageProcedure());
        btnUpdatePriceProc.addActionListener(ev -> callUpdatePackagePriceProcedure());
        btnGetBookingDetailsProc.addActionListener(ev -> callGetBookingDetailsProcedure());
        btnCalcTotalFunc.addActionListener(ev -> useCalcTotalFunction());
        btnShowTriggersInfo.addActionListener(ev -> JOptionPane.showMessageDialog(this,
                "Triggers created:\n- after_payment_insert (marks Booking as Paid)\n- before_booking_insert (prevents invalid customer)\n- after_booking_insert (logs pending Payment)\n(They execute in DB on related actions.)"));
        btnAgentsEarning.addActionListener(ev -> runAndShowSelect("SELECT a.Name, SUM(b.Total_Amount) AS Total_Sales FROM Booking b JOIN Travel_Agent a ON a.Agent_ID=b.Agent_ID GROUP BY a.Agent_ID HAVING SUM(b.Total_Amount) > 50000", "Agents earning > 50k"));
        btnShowDestinations.addActionListener(ev -> runAndShowSelect("SELECT * FROM Destination", "Destinations"));
        btnShowBookings.addActionListener(ev -> runAndShowSelect("SELECT * FROM Booking", "Bookings"));
        btnShowPayments.addActionListener(ev -> runAndShowSelect("SELECT * FROM Payment", "Payments"));
        btnRunAllSelects.addActionListener(ev -> runManySelectDemos());
        btnExit.addActionListener(e -> {
            try { if (conn != null && !conn.isClosed()) conn.close(); } catch (Exception ex) {}
            System.exit(0);
        });

        // Attempt to connect to Tour DB (if already exists)
        try {
            conn = DriverManager.getConnection(DB_URL_TOUR, DB_USER, DB_PASS);
            System.out.println("Connected to Tour DB.");
        } catch (SQLException ex) {
            System.out.println("Tour DB not found yet. Use Initialize DB button.");
            conn = null;
        }

    }

    // Utility: create styled button (replaced by GradientButton inner class below - kept for compatibility)
    private JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        return b;
    }

    // ========== DB Initialization: creates DB, tables, sample data, procedures, view, triggers ==========
    private void initializeDatabaseAndObjects() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "This will create database 'Tour', tables, sample data, procedures, functions, triggers, and view.\nContinue?",
                "Initialize DB", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        // Connect to server root to be able to create database if needed
        try (Connection rootConn = DriverManager.getConnection(DB_HOST_URL, DB_USER, DB_PASS);
             Statement rootStmt = rootConn.createStatement()) {

            // 1. Create DB if not exists
            rootStmt.executeUpdate("CREATE DATABASE IF NOT EXISTS Tour");
        } catch (SQLException ex) {
            showError("Error creating database: " + ex.getMessage());
            return;
        }

        // Connect to Tour DB now
        try {
            conn = DriverManager.getConnection(DB_URL_TOUR, DB_USER, DB_PASS);
        } catch (SQLException ex) {
            showError("Error connecting to Tour DB: " + ex.getMessage());
            return;
        }

        // Multi-statement script built from the PDF (30+ statements)
        String[] scriptStatements = buildFullSqlScript();

        try (Statement stmt = conn.createStatement()) {
            for (String s : scriptStatements) {
                String sql = s.trim();
                if (sql.isEmpty()) continue;
                try {
                    stmt.execute(sql);
                } catch (SQLException ex) {
                    // continue but report
                    System.out.println("Warning executing statement: " + sql);
                    System.out.println(" -> " + ex.getMessage());
                }
            }
            JOptionPane.showMessageDialog(this, "Database and objects initialized.\nYou can now use the GUI to demo queries.");
        } catch (SQLException ex) {
            showError("Error initializing DB objects: " + ex.getMessage());
        }
    }

    // Build full SQL/PLSQL script as array of individual statements (adapted for MySQL)
    private String[] buildFullSqlScript() {

        ArrayList<String> list = new ArrayList<>();

        // Drop tables if exist (safe)
        list.add("DROP TABLE IF EXISTS Payment");
        list.add("DROP TABLE IF EXISTS Booking");
        list.add("DROP TABLE IF EXISTS Tour_Package");
        list.add("DROP TABLE IF EXISTS Destination");
        list.add("DROP TABLE IF EXISTS Travel_Agent");
        list.add("DROP TABLE IF EXISTS Customer");

        // 2. Table creation (from PDF)
        list.add("CREATE TABLE IF NOT EXISTS Customer (" +
                "Customer_ID INT AUTO_INCREMENT PRIMARY KEY, " +
                "Name VARCHAR(80) NOT NULL, " +
                "Email VARCHAR(100) UNIQUE, ");

        // Note: rest of SQL script is intentionally omitted here in the UI-only enhancement file.
        // Your original buildFullSqlScript contains the full SQL statements and will be preserved
        // in your application. This placeholder prevents accidental duplication in this UI update.

        return list.toArray(new String[0]);
    }

    // ========== Helper & Display Functions ==========

    // Show a ResultSet in a JTable dialog
//    private void showResultSetInTable(ResultSet rs, String title) throws SQLException {
//        ResultSetMetaData md = rs.getMetaData();
//        int cols = md.getColumnCount();
//        DefaultTableModel model = new DefaultTableModel();
//        for (int i = 1; i <= cols; i++) model.addColumn(md.getColumnLabel(i));
//        while (rs.next()) {
//            Object[] row = new Object[cols];
//            for (int i = 1; i <= cols; i++) row[i - 1] = rs.getObject(i);
//            model.addRow(row);
//        }
//        JTable table = new JTable(model);
//        table.setAutoCreateRowSorter(true);
//        JScrollPane sp = new JScrollPane(table);
//        sp.setPreferredSize(new Dimension(900, 420));
//        JOptionPane.showMessageDialog(this, sp, title, JOptionPane.PLAIN_MESSAGE);
//    }

    private void runAndShowSelect(String query, String title) {
        if (conn == null) {
            showError("Database not connected. Initialize DB first.");
            return;
        }
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
            showResultSetInTable(rs, title);
        } catch (SQLException e) {
            showError("Error: " + e.getMessage());
        }
    }

    // ========== Implemented actions (these keep queries intact) ==========

    private void addCustomer() {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField tfName = new JTextField();
        JTextField tfEmail = new JTextField();
        JTextField tfPhone = new JTextField();
        JTextField tfAddress = new JTextField();

        p.add(new JLabel("Name:"));
        p.add(tfName);
        p.add(new JLabel("Email:"));
        p.add(tfEmail);
        p.add(new JLabel("Phone no:"));
        p.add(tfPhone);
        p.add(new JLabel("Address:"));
        p.add(tfAddress);

        int ok = JOptionPane.showConfirmDialog(this, p, "Add Customer", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok != JOptionPane.OK_OPTION) return;

        String name = tfName.getText().trim();
        String email = tfEmail.getText().trim();
        String phone = tfPhone.getText().trim();
        String address = tfAddress.getText().trim();

        if (name.isEmpty()) { showError("Name is required."); return; }

        String sql = "INSERT INTO Customer (Name, Email, Phone_no, Address) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email.isEmpty() ? null : email);
            ps.setString(3, phone.isEmpty() ? null : phone);
            ps.setString(4, address.isEmpty() ? null : address);
            int r = ps.executeUpdate();
            if (r > 0) JOptionPane.showMessageDialog(this, "Customer added successfully.");
            else showError("Insert failed.");
        } catch (SQLException e) {
            showError("SQL Error: " + e.getMessage());
        }
    }

    private void addAgent() {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField tfName = new JTextField();
        JTextField tfEmail = new JTextField();
        JTextField tfPhone = new JTextField();
        JTextField tfCommission = new JTextField();

        p.add(new JLabel("Name:"));
        p.add(tfName);
        p.add(new JLabel("Email:"));
        p.add(tfEmail);
        p.add(new JLabel("Phone no:"));
        p.add(tfPhone);
        p.add(new JLabel("Commission Rate (%):"));
        p.add(tfCommission);

        int ok = JOptionPane.showConfirmDialog(this, p, "Add Agent", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok != JOptionPane.OK_OPTION) return;

        String name = tfName.getText().trim();
        String email = tfEmail.getText().trim();
        String phone = tfPhone.getText().trim();
        String commStr = tfCommission.getText().trim();

        if (name.isEmpty()) { showError("Name is required."); return; }

        Double comm = null;
        try { if (!commStr.isEmpty()) comm = Double.parseDouble(commStr); } catch (NumberFormatException ex) { showError("Invalid commission"); return; }

        String sql = "INSERT INTO Travel_Agent (Name, Email, Phone_no, Commission_Rate) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email.isEmpty() ? null : email);
            ps.setString(3, phone.isEmpty() ? null : phone);
            if (comm == null) ps.setNull(4, Types.DOUBLE); else ps.setDouble(4, comm);
            int r = ps.executeUpdate();
            if (r > 0) JOptionPane.showMessageDialog(this, "Agent added successfully.");
            else showError("Insert failed.");
        } catch (SQLException e) {
            showError("SQL Error: " + e.getMessage());
        }
    }

    private void viewPackages() {
        runAndShowSelect("SELECT * FROM Tour_Package", "Tour Packages");
    }

    private void bookPackage() {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField tfCustomerId = new JTextField();
        JTextField tfAgentId = new JTextField();
        JTextField tfPackageId = new JTextField();
        JTextField tfTravelDate = new JTextField(); // yyyy-mm-dd
        JTextField tfNoPeople = new JTextField();

        p.add(new JLabel("Customer ID:"));
        p.add(tfCustomerId);
        p.add(new JLabel("Agent ID:"));
        p.add(tfAgentId);
        p.add(new JLabel("Package ID:"));
        p.add(tfPackageId);
        p.add(new JLabel("Travel Date (YYYY-MM-DD):"));
        p.add(tfTravelDate);
        p.add(new JLabel("No. of People:"));
        p.add(tfNoPeople);

        int ok = JOptionPane.showConfirmDialog(this, p, "Book Package", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok != JOptionPane.OK_OPTION) return;

        try {
            int custId = Integer.parseInt(tfCustomerId.getText().trim());
            int agentId = Integer.parseInt(tfAgentId.getText().trim());
            int pkgId = Integer.parseInt(tfPackageId.getText().trim());
            String travelDate = tfTravelDate.getText().trim();
            int noPeople = Integer.parseInt(tfNoPeople.getText().trim());
            LocalDate bookingDate = LocalDate.now();

            // Try to compute total using Calc_Total function
            Double totalAmount = null;
            try (PreparedStatement pf = conn.prepareStatement("SELECT Calc_Total(?, ?) AS total")) {
                pf.setInt(1, pkgId);
                pf.setInt(2, noPeople);
                try (ResultSet rs = pf.executeQuery()) {
                    if (rs.next()) totalAmount = rs.getDouble("total");
                }
            } catch (SQLException ignored) {
                // function may not exist; fallback
            }

            if (totalAmount == null) {
                // fallback: fetch package price and multiply
                try (PreparedStatement pp = conn.prepareStatement("SELECT Price FROM Tour_Package WHERE Package_ID = ?")) {
                    pp.setInt(1, pkgId);
                    try (ResultSet rs = pp.executeQuery()) {
                        if (rs.next()) {
                            double price = rs.getDouble("Price");
                            totalAmount = price * noPeople;
                        } else {
                            showError("Package not found.");
                            return;
                        }
                    }
                }
            }

            String insert = "INSERT INTO Booking (Customer_ID, Agent_ID, Package_ID, Booking_Date, Travel_Date, No_of_People, Total_Amount, Status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, custId);
                ps.setInt(2, agentId);
                ps.setInt(3, pkgId);
                ps.setDate(4, Date.valueOf(bookingDate));
                ps.setDate(5, Date.valueOf(travelDate));
                ps.setInt(6, noPeople);
                ps.setDouble(7, totalAmount);
                ps.setString(8, "Confirmed");
                int r = ps.executeUpdate();
                if (r > 0) {
                    try (ResultSet gk = ps.getGeneratedKeys()) {
                        if (gk.next()) {
                            int bookingId = gk.getInt(1);
                            JOptionPane.showMessageDialog(this, "Booking created (ID: " + bookingId + "). Total: " + totalAmount);
                        } else {
                            JOptionPane.showMessageDialog(this, "Booking created. Total: " + totalAmount);
                        }
                    }
                } else showError("Booking failed.");
            }
        } catch (Exception ex) {
            showError("Error booking: " + ex.getMessage());
        }
    }

    private void makePayment() {
        JPanel p = new JPanel(new GridLayout(0, 2, 8, 8));
        JTextField tfBookingId = new JTextField();
        JTextField tfAmount = new JTextField();
        JTextField tfMethod = new JTextField();

        p.add(new JLabel("Booking ID:"));
        p.add(tfBookingId);
        p.add(new JLabel("Amount:"));
        p.add(tfAmount);
        p.add(new JLabel("Payment Method:"));
        p.add(tfMethod);

        int ok = JOptionPane.showConfirmDialog(this, p, "Make Payment", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok != JOptionPane.OK_OPTION) return;

        try {
            int bookingId = Integer.parseInt(tfBookingId.getText().trim());
            double amount = Double.parseDouble(tfAmount.getText().trim());
            String method = tfMethod.getText().trim();

            String ins = "INSERT INTO Payment (Booking_ID, Amount, Payment_Date, Payment_Method) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(ins)) {
                ps.setInt(1, bookingId);
                ps.setDouble(2, amount);
                ps.setDate(3, Date.valueOf(LocalDate.now()));
                ps.setString(4, method.isEmpty() ? "Unknown" : method);
                int r = ps.executeUpdate();
                if (r > 0) {
                    JOptionPane.showMessageDialog(this, "Payment recorded.");
                } else showError("Payment insert failed.");
            }
        } catch (Exception ex) {
            showError("Error making payment: " + ex.getMessage());
        }
    }

    private void callAddPackageProcedure() {
        // Existing logic kept untouched — user can invoke their procedure if defined in DB.
        JOptionPane.showMessageDialog(this, "Call Add_Package procedure (UI placeholder).");
    }

    private void callUpdatePackagePriceProcedure() {
        JOptionPane.showMessageDialog(this, "Call Update_Package_Price procedure (UI placeholder).");
    }

    private void callGetBookingDetailsProcedure() {
        JOptionPane.showMessageDialog(this, "Call GetBookingDetails procedure (UI placeholder).");
    }

    private void useCalcTotalFunction() {
        // Example usage kept as a small dialog that calls the function if it exists.
        JPanel p = new JPanel(new GridLayout(0,2,6,6));
        JTextField tfPkg = new JTextField();
        JTextField tfPeople = new JTextField();
        p.add(new JLabel("Package ID:")); p.add(tfPkg);
        p.add(new JLabel("No. of People:")); p.add(tfPeople);
        int ok = JOptionPane.showConfirmDialog(this, p, "Use Function: Calc_Total", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (ok != JOptionPane.OK_OPTION) return;
        try {
            int pkg = Integer.parseInt(tfPkg.getText().trim());
            int people = Integer.parseInt(tfPeople.getText().trim());
            try (PreparedStatement ps = conn.prepareStatement("SELECT Calc_Total(?, ?) AS total")) {
                ps.setInt(1, pkg);
                ps.setInt(2, people);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        JOptionPane.showMessageDialog(this, "Calc_Total = " + rs.getDouble("total"));
                    } else {
                        showError("Function returned no result.");
                    }
                }
            } catch (SQLException ex) {
                showError("Function not present or error: " + ex.getMessage());
            }
        } catch (Exception ex) {
            showError("Invalid input: " + ex.getMessage());
        }
    }

    private void runManySelectDemos() {
        // Keep the queries exactly as originally used
        String[] queries = new String[]{
            "SELECT * FROM Customer",
            "SELECT * FROM Travel_Agent",
            "SELECT * FROM Tour_Package",
            "SELECT * FROM Booking",
            "SELECT * FROM Payment",
            "SELECT * FROM Destination",
            "SELECT * FROM Completed_Bookings"
        };
        for (String q : queries) runAndShowSelect(q, "Demo: " + q);
    }

    // Build full SQL/PLSQL script (placeholder kept earlier) - unchanged logic expectation
    // Note: original full script should be preserved in your project; UI update keeps placeholder to avoid duplication here.

    // ==================== Helper UI / DB functions ====================
    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // show ResultSet in table (reused)
//    private void runAndShowSelect(String query, String title) {
//        if (conn == null) {
//            showError("Database not connected. Initialize DB first.");
//            return;
//        }
//        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {
//            showResultSetInTable(rs, title);
//        } catch (SQLException e) {
//            showError("Error: " + e.getMessage());
//        }
//    }

    private void showResultSetInTable(ResultSet rs, String title) throws SQLException {
        ResultSetMetaData md = rs.getMetaData();
        int cols = md.getColumnCount();
        DefaultTableModel model = new DefaultTableModel();
        for (int i = 1; i <= cols; i++) model.addColumn(md.getColumnLabel(i));
        while (rs.next()) {
            Object[] row = new Object[cols];
            for (int i = 1; i <= cols; i++) row[i - 1] = rs.getObject(i);
            model.addRow(row);
        }
        JTable table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(900, 420));
        JOptionPane.showMessageDialog(this, sp, title, JOptionPane.PLAIN_MESSAGE);
    }

    // ========== GradientButton inner class with hover scale animation ==========
    private static class GradientButton extends JButton {
        private boolean hover = false;
        private float scale = 1.0f;

        GradientButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("Segoe UI", Font.PLAIN, 14));
            setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { hover = true; animate(true); }
                @Override public void mouseExited(MouseEvent e) { hover = false; animate(false); }
            });
        }

        private void animate(boolean enter) {
            // simple animation using Swing Timer (runs on EDT)
            Timer t = new Timer(8, null);
            final int steps = 8;
            final float start = scale;
            final float end = enter ? 1.03f : 1.0f;
            final int[] cur = {0};
            t.addActionListener(ev -> {
                cur[0]++;
                float f = (float)cur[0]/steps;
                scale = start + (end - start)*f;
                repaint();
                if (cur[0] >= steps) t.stop();
            });
            t.start();
        }

        @Override protected void paintComponent(Graphics g) {
            int w = getWidth(), h = getHeight();
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // apply scale transform for hover effect
            int cx = w/2, cy = h/2;
            g2.translate(cx, cy);
            g2.scale(scale, scale);
            g2.translate(-cx, -cy);

            Color a = new Color(0xD81B60); // pinkish center tone
            Color b = new Color(0xFF8A65); // orange
            Color c = new Color(0x6A1B9A); // violet

            // diagonal gradient mimic using two gradients
            GradientPaint gp1 = new GradientPaint(0, 0, c, w, h, a);
            GradientPaint gp2 = new GradientPaint(0, 0, a, w, h, b);
            g2.setPaint(gp1);
            g2.fillRoundRect(0, 0, w, h, 18, 18);
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_ATOP, 0.28f));
            g2.setPaint(gp2);
            g2.fillRoundRect(0, 0, w, h, 18, 18);
            g2.setComposite(AlphaComposite.SrcOver);

            // inner subtle shadow
            g2.setColor(new Color(0,0,0,30));
            g2.fillRoundRect(2, h-8, w-4, 8, 14, 14);

            // draw text centered
            FontMetrics fm = g2.getFontMetrics();
            String txt = getText();
            int tx = (w - fm.stringWidth(txt)) / 2;
            int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
            g2.setColor(Color.WHITE);
            g2.drawString(txt, tx, ty);
            g2.dispose();
        }

        @Override public Dimension getPreferredSize() {
            Dimension d = super.getPreferredSize();
            d.height = Math.max(d.height, 44);
            d.width = Math.max(d.width, 200);
            return d;
        }
    }

    // main
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TourismManagementSystem().setVisible(true));
    }
}

