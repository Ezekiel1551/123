package traingate.utils;

import traingate.models.*;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * DataManager class manages all data using HashMap and ArrayList.
 * Demonstrates use of data structures for efficient data management.
 */
public class DataManager {
    // HashMap for O(1) member lookup by ID
    private HashMap<String, Member> members;
    
    // ArrayList for storing transactions
    private ArrayList<Transaction> transactions;
    
    // Admin user (single admin for simplicity)
    private Admin admin;
    
    // Singleton instance
    private static DataManager instance;
    
    private DataManager() {
        members = new HashMap<>();
        transactions = new ArrayList<>();
        
        // Create default admin
        admin = new Admin("admin", "admin123", "System Administrator", "ADM001");
        
        // Load data from files
        loadData();
    }
    
    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }
    
    // Member operations
    public boolean addMember(Member member) {
        try {
            if (members.containsKey(member.getMemberId())) {
                return false;
            }
            members.put(member.getMemberId(), member);
            FileHandler.saveMembers(new ArrayList<>(members.values()));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Member getMember(String memberId) {
        return members.get(memberId);
    }
    
    public Member getMemberByUsername(String username) {
        for (Member member : members.values()) {
            if (member.getUsername().equals(username)) {
                return member;
            }
        }
        return null;
    }
    
    public ArrayList<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }
    
    public boolean deleteMember(String memberId) {
        try {
            if (!members.containsKey(memberId)) {
                return false;
            }
            members.remove(memberId);
            FileHandler.saveMembers(new ArrayList<>(members.values()));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Transaction operations
    public boolean addTransaction(Transaction transaction) {
        try {
            transactions.add(transaction);
            FileHandler.saveTransactions(transactions);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public ArrayList<Transaction> getAllTransactions() {
        return new ArrayList<>(transactions);
    }
    
    public ArrayList<Transaction> getTransactionsByMember(String memberId) {
        ArrayList<Transaction> memberTransactions = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getMemberId().equals(memberId)) {
                memberTransactions.add(t);
            }
        }
        return memberTransactions;
    }
    
    // Admin operations
    public Admin getAdmin() {
        return admin;
    }
    
    public boolean validateAdminLogin(String username, String password) {
        return admin.getUsername().equals(username) && 
               admin.getPassword().equals(password);
    }
    
    public boolean validateMemberLogin(String username, String password) {
        Member member = getMemberByUsername(username);
        return member != null && member.getPassword().equals(password);
    }
    
    // Generate unique IDs
    public String generateMemberId() {
        int maxId = 1000;
        for (String id : members.keySet()) {
            if (id.startsWith("MEM")) {
                try {
                    int num = Integer.parseInt(id.substring(3));
                    if (num > maxId) {
                        maxId = num;
                    }
                } catch (NumberFormatException e) {
                    // Skip invalid IDs
                }
            }
        }
        return String.format("MEM%04d", maxId + 1);
    }
    
    public String generateTransactionId() {
        return String.format("TXN%08d", transactions.size() + 1);
    }
    
    // Calculate total revenue
    public double calculateTotalRevenue() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getTransactionType().equals("Payment") || 
                t.getTransactionType().equals("Renewal")) {
                total += t.getAmount();
            }
        }
        return total;
    }
    
    // Load data from files
    private void loadData() {
        try {
            ArrayList<Member> loadedMembers = FileHandler.loadMembers();
            for (Member m : loadedMembers) {
                members.put(m.getMemberId(), m);
            }
            
            transactions = FileHandler.loadTransactions();
        } catch (Exception e) {
            System.out.println("No existing data found. Starting fresh.");
        }
    }
}
