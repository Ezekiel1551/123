package traingate.gui;

import traingate.models.*;
import traingate.utils.DataManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 * AdminDashboard - Main dashboard for administrators.
 * Demonstrates JTable usage and event handling.
 */
public class AdminDashboard extends JFrame {
    private static final long serialVersionUID = 1L;
    private DataManager dataManager;
    private JTable membersTable;
    private JTable transactionsTable;
    private DefaultTableModel membersModel;
    private DefaultTableModel transactionsModel;
    private JLabel totalMembersLabel;
    private JLabel totalRevenueLabel;
    private JTabbedPane tabbedPane;
    
    public AdminDashboard() {
        dataManager = DataManager.getInstance();
        initComponents();
        loadData();
    }
    
    private void initComponents() {
        setTitle("TrainGate - Admin Dashboard");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(41, 128, 185));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel("Admin Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JButton logoutButton = new JButton("Logout");
        logoutButton.setBackground(new Color(231, 76, 60));
        logoutButton.setForeground(Color.BLACK);
        logoutButton.setFont(new Font("Arial", Font.BOLD, 12));
        logoutButton.setFocusPainted(false);
        logoutButton.addActionListener(e -> logout());
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(logoutButton, BorderLayout.EAST);
        
        // Stats panel
        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 30, 10));
        statsPanel.setBackground(Color.WHITE);
        statsPanel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        
        totalMembersLabel = new JLabel("Total Members: 0");
        totalMembersLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        totalRevenueLabel = new JLabel("Total Revenue: ₱0.00");
        totalRevenueLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        statsPanel.add(totalMembersLabel);
        statsPanel.add(totalRevenueLabel);
        
        // Tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Members tab
        JPanel membersPanel = createMembersPanel();
        tabbedPane.addTab("Members", membersPanel);
        
        // Transactions tab
        JPanel transactionsPanel = createTransactionsPanel();
        tabbedPane.addTab("Transactions", transactionsPanel);
        
        // Add to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(statsPanel, BorderLayout.CENTER);
        
        // Bottom panel with tabbed pane
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(tabbedPane, BorderLayout.CENTER);
        
        JPanel containerPanel = new JPanel(new BorderLayout());
        containerPanel.add(statsPanel, BorderLayout.NORTH);
        containerPanel.add(bottomPanel, BorderLayout.CENTER);
        
        mainPanel.add(containerPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createMembersPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        JButton addMemberButton = new JButton("Add New Member");
        addMemberButton.setBackground(new Color(46, 204, 113));
        addMemberButton.setForeground(Color.BLACK);
        addMemberButton.setFont(new Font("Arial", Font.BOLD, 12));
        addMemberButton.setFocusPainted(false);
        addMemberButton.addActionListener(e -> openRegisterFrame());
        
        JButton renewButton = new JButton("Renew Membership");
        renewButton.setBackground(new Color(52, 152, 219));
        renewButton.setForeground(Color.BLACK);
        renewButton.setFont(new Font("Arial", Font.BOLD, 12));
        renewButton.setFocusPainted(false);
        renewButton.addActionListener(e -> renewMembership());
        
        JButton deleteMemberButton = new JButton("Delete Member");
        deleteMemberButton.setBackground(new Color(231, 76, 60));
        deleteMemberButton.setForeground(Color.BLACK);
        deleteMemberButton.setFont(new Font("Arial", Font.BOLD, 12));
        deleteMemberButton.setFocusPainted(false);
        deleteMemberButton.addActionListener(e -> deleteMember());
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(149, 165, 166));
        refreshButton.setForeground(Color.BLACK);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(e -> loadData());
        
        buttonPanel.add(addMemberButton);
        buttonPanel.add(renewButton);
        buttonPanel.add(deleteMemberButton);
        buttonPanel.add(refreshButton);
        
        // Table
        String[] columns = {"Member ID", "Name", "Username", "Contact", "Type", "Status", "Expiry"};
        membersModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        membersTable = new JTable(membersModel);
        membersTable.setRowHeight(25);
        membersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        membersTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(membersTable);
        
        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createTransactionsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        JButton refreshButton = new JButton("Refresh");
        refreshButton.setBackground(new Color(149, 165, 166));
        refreshButton.setForeground(Color.BLACK);
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.setFocusPainted(false);
        refreshButton.addActionListener(e -> loadData());
        
        buttonPanel.add(refreshButton);
        
        // Table
        String[] columns = {"Transaction ID", "Member ID", "Type", "Amount", "Date", "Description"};
        transactionsModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        transactionsTable = new JTable(transactionsModel);
        transactionsTable.setRowHeight(25);
        transactionsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        transactionsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        JScrollPane scrollPane = new JScrollPane(transactionsTable);
        
        panel.add(buttonPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void loadData() {
        // Clear tables
        membersModel.setRowCount(0);
        transactionsModel.setRowCount(0);
        
        // Load members
        ArrayList<Member> members = dataManager.getAllMembers();
        for (Member m : members) {
            String status = m.isActive() ? "Active" : "Expired";
            String expiry = new java.text.SimpleDateFormat("yyyy-MM-dd").format(m.getMembershipExpiry());
            membersModel.addRow(new Object[]{
                m.getMemberId(),
                m.getFullName(),
                m.getUsername(),
                m.getContactNumber(),
                m.getMembershipType(),
                status,
                expiry
            });
        }
        
        // Load transactions
        ArrayList<Transaction> transactions = dataManager.getAllTransactions();
        for (Transaction t : transactions) {
            transactionsModel.addRow(new Object[]{
                t.getTransactionId(),
                t.getMemberId(),
                t.getTransactionType(),
                "₱" + String.format("%.2f", t.getAmount()),
                t.getFormattedDate(),
                t.getDescription()
            });
        }
        
        // Update stats
        totalMembersLabel.setText("Total Members: " + members.size());
        totalRevenueLabel.setText("Total Revenue: ₱" + String.format("%.2f", dataManager.calculateTotalRevenue()));
    }
    
    private void openRegisterFrame() {
        LoginFrame tempFrame = new LoginFrame();
        RegisterMemberFrame registerFrame = new RegisterMemberFrame(tempFrame);
        registerFrame.setVisible(true);
        registerFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                loadData();
            }
        });
    }
    
    private void renewMembership() {
        int selectedRow = membersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a member to renew",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String memberId = (String) membersModel.getValueAt(selectedRow, 0);
        Member member = dataManager.getMember(memberId);
        
        String[] types = MembershipType.getAllTypes();
        String selectedType = (String) JOptionPane.showInputDialog(this,
            "Select new membership type for " + member.getFullName(),
            "Renew Membership",
            JOptionPane.QUESTION_MESSAGE,
            null,
            types,
            member.getMembershipType());
        
        if (selectedType != null) {
            member.setMembershipType(selectedType);
            member.setActive(true);
            
            double amount = MembershipType.getPrice(selectedType);
            String transactionId = dataManager.generateTransactionId();
            Transaction transaction = new Transaction(
                transactionId,
                memberId,
                "Renewal",
                amount,
                "Membership renewal - " + selectedType
            );
            dataManager.addTransaction(transaction);
            
            JOptionPane.showMessageDialog(this,
                "Membership renewed successfully!\nAmount: ₱" + String.format("%.2f", amount),
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
            
            loadData();
        }
    }
    
    private void deleteMember() {
        int selectedRow = membersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a member to delete",
                "No Selection",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String memberId = (String) membersModel.getValueAt(selectedRow, 0);
        String memberName = (String) membersModel.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete member:\n" + 
            memberName + " (ID: " + memberId + ")?\n\n" +
            "This action cannot be undone!",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = dataManager.deleteMember(memberId);
            
            if (success) {
                JOptionPane.showMessageDialog(this,
                    "Member deleted successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } else {
                JOptionPane.showMessageDialog(this,
                    "Failed to delete member. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to logout?",
            "Confirm Logout",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
            this.dispose();
        }
    }
}
