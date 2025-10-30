package traingate.utils;

import traingate.models.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Date;

/**
 * FileHandler class manages file I/O operations.
 * Demonstrates file handling using streams and exception handling.
 */
public class FileHandler {
    private static final String MEMBERS_FILE = "data/members.txt";
    private static final String TRANSACTIONS_FILE = "data/transactions.txt";
    
    // Save members to file
    public static void saveMembers(ArrayList<Member> members) throws IOException {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(MEMBERS_FILE));
            for (Member member : members) {
                writer.write(member.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw e;
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    // Load members from file
    public static ArrayList<Member> loadMembers() throws IOException {
        ArrayList<Member> members = new ArrayList<>();
        BufferedReader reader = null;
        
        try {
            File file = new File(MEMBERS_FILE);
            if (!file.exists()) {
                return members;
            }
            
            reader = new BufferedReader(new FileReader(MEMBERS_FILE));
            String line;
            
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length >= 9) {
                        Member member = new Member(
                            parts[1],  // username
                            parts[2],  // password
                            parts[3],  // fullName
                            parts[0],  // memberId
                            parts[4],  // contactNumber
                            parts[5]   // membershipType
                        );
                        
                        // Set dates
                        member.setMembershipStart(new Date(Long.parseLong(parts[6])));
                        member.setMembershipExpiry(new Date(Long.parseLong(parts[7])));
                        member.setActive(Boolean.parseBoolean(parts[8]));
                        
                        members.add(member);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing member: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw e;
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        
        return members;
    }
    
    // Save transactions to file
    public static void saveTransactions(ArrayList<Transaction> transactions) throws IOException {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(TRANSACTIONS_FILE));
            for (Transaction transaction : transactions) {
                writer.write(transaction.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw e;
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    // Load transactions from file
    public static ArrayList<Transaction> loadTransactions() throws IOException {
        ArrayList<Transaction> transactions = new ArrayList<>();
        BufferedReader reader = null;
        
        try {
            File file = new File(TRANSACTIONS_FILE);
            if (!file.exists()) {
                return transactions;
            }
            
            reader = new BufferedReader(new FileReader(TRANSACTIONS_FILE));
            String line;
            
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length >= 6) {
                        Transaction transaction = new Transaction(
                            parts[0],  // transactionId
                            parts[1],  // memberId
                            parts[2],  // transactionType
                            Double.parseDouble(parts[3]),  // amount
                            parts[5]   // description
                        );
                        
                        // Set date
                        transaction.setTransactionDate(new Date(Long.parseLong(parts[4])));
                        
                        transactions.add(transaction);
                    }
                } catch (Exception e) {
                    System.err.println("Error parsing transaction: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw e;
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        
        return transactions;
    }
}
