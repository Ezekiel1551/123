package traingate.gui;

import traingate.models.*;
import traingate.utils.DataManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * RegisterMemberFrame - Window for registering new members.
 * Demonstrates form validation and exception handling.
 */
public class RegisterMemberFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private JTextField fullNameField;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    private JTextField contactField;
    private JComboBox<String> membershipTypeCombo;
    private JButton registerButton;
    private JButton cancelButton;
    private DataManager dataManager;
    private LoginFrame parentFrame;
    
    public RegisterMemberFrame(LoginFrame parent) {
        this.parentFrame = parent;
        dataManager = DataManager.getInstance();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Register New Member");
        setSize(500, 550);
        setLocationRelativeTo(parentFrame);
        setResizable(false);
        
        // Main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 240, 240));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(46, 204, 113));
        JLabel titleLabel = new JLabel("New Member Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Full Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Full Name:"), gbc);
        
        gbc.gridx = 1;
        fullNameField = new JTextField(20);
        fullNameField.setForeground(Color.BLACK);
        formPanel.add(fullNameField, gbc);
        
        // Username
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Username:"), gbc);
        
        gbc.gridx = 1;
        usernameField = new JTextField(20);
        usernameField.setForeground(Color.BLACK);
        formPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Password:"), gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField(20);
        passwordField.setForeground(Color.BLACK);
        formPanel.add(passwordField, gbc);
        
        // Confirm Password
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Confirm Password:"), gbc);
        
        gbc.gridx = 1;
        confirmPasswordField = new JPasswordField(20);
        confirmPasswordField.setForeground(Color.BLACK);
        formPanel.add(confirmPasswordField, gbc);
        
        // Contact Number
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Contact Number:"), gbc);
        
        gbc.gridx = 1;
        contactField = new JTextField(20);
        contactField.setForeground(Color.BLACK);
        formPanel.add(contactField, gbc);
        
        // Membership Type
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Membership Type:"), gbc);
        
        gbc.gridx = 1;
        membershipTypeCombo = new JComboBox<>(MembershipType.getAllTypes());
        formPanel.add(membershipTypeCombo, gbc);
        
        // Price label
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        JLabel priceLabel = new JLabel("Monthly: ₱1,500 | Quarterly: ₱4,000 | Yearly: ₱15,000");
        priceLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        priceLabel.setForeground(Color.GRAY);
        formPanel.add(priceLabel, gbc);
        
        // Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        registerButton = new JButton("Register & Pay");
        registerButton.setBackground(new Color(46, 204, 113));
        registerButton.setForeground(Color.BLACK);
        registerButton.setFont(new Font("Arial", Font.BOLD, 14));
        registerButton.setFocusPainted(false);
        registerButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                handleRegister();
            }
        });
        
        cancelButton = new JButton("Cancel");
        cancelButton.setBackground(new Color(231, 76, 60));
        cancelButton.setForeground(Color.BLACK);
        cancelButton.setFont(new Font("Arial", Font.BOLD, 14));
        cancelButton.setFocusPainted(false);
        cancelButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        
        buttonPanel.add(registerButton);
        buttonPanel.add(cancelButton);
        
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        // Add to main panel
        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private void handleRegister() {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        String contact = contactField.getText().trim();
        String membershipType = (String) membershipTypeCombo.getSelectedItem();
        
        // Validation
        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please fill in all fields", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, 
                "Passwords do not match", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this, 
                "Password must be at least 6 characters", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (dataManager.getMemberByUsername(username) != null) {
            JOptionPane.showMessageDialog(this, 
                "Username already exists", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            // Generate member ID
            String memberId = dataManager.generateMemberId();
            
            // Create member
            Member newMember = new Member(username, password, fullName, memberId, contact, membershipType);
            
            // Add member to system
            if (dataManager.addMember(newMember)) {
                // Create transaction for payment
                String transactionId = dataManager.generateTransactionId();
                double amount = MembershipType.getPrice(membershipType);
                Transaction transaction = new Transaction(
                    transactionId,
                    memberId,
                    "Payment",
                    amount,
                    "Initial membership payment - " + membershipType
                );
                dataManager.addTransaction(transaction);
                
                JOptionPane.showMessageDialog(this, 
                    "Registration successful!\nMember ID: " + memberId + 
                    "\nAmount Paid: ₱" + String.format("%.2f", amount), 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Registration failed. Please try again.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "An error occurred: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
